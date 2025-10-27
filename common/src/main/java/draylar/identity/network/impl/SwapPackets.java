package draylar.identity.network.impl;

import org.jetbrains.annotations.Nullable;

import dev.architectury.networking.NetworkManager;
import draylar.identity.Identity;
import draylar.identity.api.PlayerIdentity;
import draylar.identity.api.platform.IdentityConfig;
import draylar.identity.api.variant.IdentityType;
import draylar.identity.dmc.power.type.ChangeIdentityPower;
import draylar.identity.dmc.registry.ModSounds;
import draylar.identity.dmc.util.PacketHelper;
import draylar.identity.dmc.util.PehkuiHelper;
import draylar.identity.network.ClientNetworking;
import draylar.identity.network.NetworkHandler;
import draylar.identity.util.IdentityCompatUtils;
import io.github.apace100.apoli.component.PowerHolderComponent;
import io.github.apace100.apoli.power.Power;
import io.netty.buffer.Unpooled;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.registry.Registries;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;

public class SwapPackets {

    public static void registerIdentityRequestPacketHandler() {
        NetworkManager.registerReceiver(NetworkManager.Side.C2S, NetworkHandler.IDENTITY_REQUEST, (buf, context) -> {
            boolean validType = buf.readBoolean();
            if(validType) {
                EntityType<?> entityType = Registries.ENTITY_TYPE.get(buf.readIdentifier());
                int variant = buf.readInt();

                context.getPlayer().getServer().execute(() -> {
                    // Ensure player has permission to switch identities
                    if((IdentityConfig.getInstance().enableSwaps() ||
                        context.getPlayer().hasPermissionLevel(3) ||
                        IdentityConfig.getInstance().allowedSwappers().stream()
                            .anyMatch(p -> p.equalsIgnoreCase(context.getPlayer().getGameProfile().getName())))
                    		&& PowerHolderComponent.getPowers(context.getPlayer(), ChangeIdentityPower.class).stream().anyMatch(Power::isActive)) {
                        if(IdentityCompatUtils.isBlacklistedEntityType(entityType)) {
                            PlayerIdentity.updateIdentity((ServerPlayerEntity) context.getPlayer(), null, null);
                        } else if(entityType.equals(EntityType.PLAYER)) {
                            PlayerIdentity.updateIdentity((ServerPlayerEntity) context.getPlayer(), null, null);
                        } else {
                            @Nullable IdentityType<LivingEntity> type = IdentityType.from(entityType, variant);
                            if(type != null) {
                                try {
                                    LivingEntity created;
                                    if (entityType.equals(EntityType.VILLAGER) && variant >= 1_000_000) {
                                        int index = variant - 1_000_000;
                                        draylar.identity.impl.PlayerDataProvider data = (draylar.identity.impl.PlayerDataProvider) context.getPlayer();
                                        java.util.List<String> keys = new java.util.ArrayList<>(data.getVillagerIdentities().keySet());
                                        java.util.Collections.sort(keys);
                                        if (index >= 0 && index < keys.size()) {
                                            net.minecraft.nbt.NbtCompound tag = data.getVillagerIdentities().get(keys.get(index));
                                            net.minecraft.nbt.NbtCompound copy = tag.copy();
                                            copy.putString("id", net.minecraft.registry.Registries.ENTITY_TYPE.getId(EntityType.VILLAGER).toString());
                                            created = (LivingEntity) EntityType.loadEntityWithPassengers(copy, context.getPlayer().getWorld(), it -> it);
                                        } else {
                                            created = type.create(context.getPlayer().getWorld());
                                        }
                                    } else {
                                        created = type.create(context.getPlayer().getWorld());
                                    }
                                    PlayerIdentity.updateIdentity((ServerPlayerEntity) context.getPlayer(), type, created);
                                } catch (Exception e) {
                                    IdentityCompatUtils.markIncompatibleEntityType(entityType);
                                    Identity.LOGGER.warn("Failed to create identity " + entityType.getTranslationKey(), e);
                                }
                            }
                        }

                        // Refresh player dimensions
                        context.getPlayer().calculateDimensions();
                        ModSounds.playSoundForPlayerAndNearbyPlayers(context.getPlayer().getWorld(), context.getPlayer().getBlockPos(), ModSounds.CHANGE_IDENTITY, SoundCategory.PLAYERS, 1f, 1f, IdentityConfig.getInstance().soundDistance());
                        
                        PacketHelper.sendPerspectiveChangePacket(context.getPlayer(), true);
                        PehkuiHelper.changeScale(context.getPlayer(), 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f);
                    }
                });
            } else {
                // Swap back to player if server allows it
                context.getPlayer().getServer().execute(() -> {
                    if(IdentityConfig.getInstance().enableSwaps() ||
                        context.getPlayer().hasPermissionLevel(3) ||
                        IdentityConfig.getInstance().allowedSwappers().stream()
                            .anyMatch(p -> p.equalsIgnoreCase(context.getPlayer().getGameProfile().getName()))) {
                        PlayerIdentity.updateIdentity((ServerPlayerEntity) context.getPlayer(), null, null);
                    }

                    context.getPlayer().calculateDimensions();
                    ModSounds.playSoundForPlayerAndNearbyPlayers(context.getPlayer().getWorld(), context.getPlayer().getBlockPos(), ModSounds.CHANGE_IDENTITY, SoundCategory.PLAYERS, 1f, 1f, IdentityConfig.getInstance().soundDistance());

                    PacketHelper.sendPerspectiveChangePacket(context.getPlayer(), false);
                    PehkuiHelper.changeScale(context.getPlayer(), 0.8f, 1.5f, 1.0f, 1.0f, 1.0f, 1.0f);
                });
            }
        });
    }

    public static void sendSwapRequest(@Nullable IdentityType<?> type) {
        PacketByteBuf packet = new PacketByteBuf(Unpooled.buffer());

        packet.writeBoolean(type != null);
        if(type != null) {
            packet.writeIdentifier(Registries.ENTITY_TYPE.getId(type.getEntityType()));
            packet.writeInt(type.getVariantData());
        }

        NetworkManager.sendToServer(ClientNetworking.IDENTITY_REQUEST, packet);
    }
}

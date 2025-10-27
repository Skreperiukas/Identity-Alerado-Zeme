package draylar.identity.dmc.networking.packet;

import draylar.identity.api.platform.IdentityConfig;
import draylar.identity.dmc.registry.ModComponents;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;

public class IdentityCooldownC2SPacket {

	public static void receive(MinecraftServer server, ServerPlayerEntity player, ServerPlayNetworkHandler handler, PacketByteBuf buf, PacketSender responseSender) {
		
		if(ModComponents.getIdentityCooldown(player) <= 0) ModComponents.setIdentityCooldown(player, IdentityConfig.getInstance().identityCooldown());
		
	}
	
}
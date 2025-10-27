package draylar.identity.dmc.networking.packet;

import draylar.identity.api.platform.IdentityConfig;
import draylar.identity.dmc.registry.ModComponents;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;

public class IdentityDurationC2SPacket {

	public static void receive(MinecraftServer server, ServerPlayerEntity player, ServerPlayNetworkHandler handler, PacketByteBuf buf, PacketSender responseSender) {
		
		if(ModComponents.getIdentityDuration(player) <= 0) ModComponents.setIdentityDuration(player, IdentityConfig.getInstance().identityDuration());
		
		
	}
	
}
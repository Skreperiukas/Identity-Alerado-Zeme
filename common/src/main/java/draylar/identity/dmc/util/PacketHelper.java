package draylar.identity.dmc.util;

import draylar.identity.dmc.networking.DmcNetworkHandler;
import io.netty.buffer.Unpooled;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;

public class PacketHelper {

	public static void sendPerspectiveChangePacket(PlayerEntity player, boolean thirdPerson) {
		PacketByteBuf buf = new PacketByteBuf(Unpooled.buffer());
		buf.writeBoolean(thirdPerson);
		ServerPlayNetworking.send((ServerPlayerEntity) player, DmcNetworkHandler.CHANGE_PERSPECTIVE, buf);
	}
	
}

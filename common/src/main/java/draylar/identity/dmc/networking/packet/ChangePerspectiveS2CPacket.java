package draylar.identity.dmc.networking.packet;

import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.option.Perspective;
import net.minecraft.network.PacketByteBuf;

public class ChangePerspectiveS2CPacket {

	public static void receive(MinecraftClient client, ClientPlayNetworkHandler handler, PacketByteBuf buf, PacketSender responseSender) {
		boolean thirdPerson = buf.readBoolean();
		
		client.execute(() -> {
			if(thirdPerson) {
				client.options.setPerspective(Perspective.THIRD_PERSON_BACK);
				client.setScreen(null);
			}
			else client.options.setPerspective(Perspective.FIRST_PERSON);
		});
	}
	
}

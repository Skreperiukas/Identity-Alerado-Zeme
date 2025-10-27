package draylar.identity.dmc.networking;

import draylar.identity.Identity;
import draylar.identity.dmc.networking.packet.ChangePerspectiveS2CPacket;
import draylar.identity.dmc.networking.packet.IdentityCooldownC2SPacket;
import draylar.identity.dmc.networking.packet.IdentityDurationC2SPacket;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.util.Identifier;

public class DmcNetworkHandler {

	public static Identifier IDENTITY_COOLDOWN = new Identifier(Identity.MODID, "identity_cooldown");
	public static Identifier IDENTITY_DURATION = new Identifier(Identity.MODID, "identity_duration");
	
	public static Identifier CHANGE_PERSPECTIVE = new Identifier(Identity.MODID, "identity_change_perspective");
	
	public static void registerC2SPackets() {
		
		ServerPlayNetworking.registerGlobalReceiver(IDENTITY_COOLDOWN, IdentityCooldownC2SPacket::receive);
		ServerPlayNetworking.registerGlobalReceiver(IDENTITY_DURATION, IdentityDurationC2SPacket::receive);
		
	}
	
	public static void registerS2CPackets() {
		ClientPlayNetworking.registerGlobalReceiver(CHANGE_PERSPECTIVE, ChangePerspectiveS2CPacket::receive);
	}
	
}
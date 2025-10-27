package draylar.identity.impl.tick;

import dev.architectury.event.events.client.ClientTickEvent;
import draylar.identity.api.platform.IdentityConfig;
import draylar.identity.dmc.power.type.ChangeIdentityPower;
import draylar.identity.dmc.registry.ModComponents;
import draylar.identity.screen.IdentityScreen;
import io.github.apace100.apoli.component.PowerHolderComponent;
import io.github.apace100.apoli.power.Power;
import io.github.apace100.origins.OriginsClient;
import net.minecraft.client.MinecraftClient;

public class MenuKeyPressHandler implements ClientTickEvent.Client {

    @Override
    public void tick(MinecraftClient client) {
        assert client.player != null;

        if(!PowerHolderComponent.getPowers(client.player, ChangeIdentityPower.class).stream().anyMatch(Power::isActive)) return;
        if(OriginsClient.usePrimaryActivePowerKeybind.isPressed()) {
        	if(ModComponents.getIdentityCooldown(client.player) >= 0) return;
            if(IdentityConfig.getInstance().enableClientSwapMenu() ||
                client.player.hasPermissionLevel(3) ||
                IdentityConfig.getInstance().allowedSwappers().stream()
                    .anyMatch(p -> p.equalsIgnoreCase(client.player.getGameProfile().getName()))) {
                MinecraftClient.getInstance().setScreen(new IdentityScreen());
            }
        }
    }
}

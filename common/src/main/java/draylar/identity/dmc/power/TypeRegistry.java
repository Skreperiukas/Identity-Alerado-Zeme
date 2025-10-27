package draylar.identity.dmc.power;

import draylar.identity.dmc.power.type.ChangeIdentityPower;
import draylar.identity.dmc.util.ApoliRegistryHelper;

public class TypeRegistry {

	public static void registerTypes() {
		ApoliRegistryHelper.registerPowerFactory(ChangeIdentityPower.getFactory());
	}
	
}
package draylar.identity.dmc.util;

import net.minecraft.entity.Entity;
import virtuoel.pehkui.api.ScaleData;
import virtuoel.pehkui.api.ScaleTypes;

public class PehkuiHelper {

	public static void changeScale(Entity player, float baseScale, float motionScale, float fallingScale, float eyeHeightScale, float stepHeightScale, float jumpHeightScale) {
		
		ScaleData baseData = ScaleTypes.BASE.getScaleData(player);
		baseData.setBaseScale(baseScale);
		baseData.setTargetScale(baseScale);
		baseData.markForSync(true);
		baseData.setPersistence(true);
		
		ScaleData motionData = ScaleTypes.MOTION.getScaleData(player);
		motionData.setBaseScale(motionScale);
		motionData.setTargetScale(motionScale);
		motionData.markForSync(true);
		motionData.setPersistence(true);
		
		ScaleData fallingData = ScaleTypes.FALLING.getScaleData(player);
		fallingData.setBaseScale(fallingScale);
		fallingData.setTargetScale(fallingScale);
		fallingData.markForSync(true);
		fallingData.setPersistence(true);
		
		ScaleData eyeHeightData = ScaleTypes.EYE_HEIGHT.getScaleData(player);
		eyeHeightData.setBaseScale(eyeHeightScale);
		eyeHeightData.setTargetScale(eyeHeightScale);
		eyeHeightData.markForSync(true);
		eyeHeightData.setPersistence(true);
		
		ScaleData stepHeightData = ScaleTypes.STEP_HEIGHT.getScaleData(player);
		stepHeightData.setBaseScale(stepHeightScale);
		stepHeightData.setTargetScale(stepHeightScale);
		stepHeightData.markForSync(true);
		stepHeightData.setPersistence(true);
		
		ScaleData jumpHeightData = ScaleTypes.JUMP_HEIGHT.getScaleData(player);
		jumpHeightData.setBaseScale(jumpHeightScale);
		jumpHeightData.setTargetScale(jumpHeightScale);
		jumpHeightData.markForSync(true);
		jumpHeightData.setPersistence(true);
		
	}
	
}

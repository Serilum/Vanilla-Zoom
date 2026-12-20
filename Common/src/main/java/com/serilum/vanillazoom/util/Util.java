package com.serilum.vanillazoom.util;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;

public class Util {
	public static void setUseKeyDown(Minecraft mc, boolean down) {
		KeyMapping useKeyMapping = mc.options.keyUse;
		if (useKeyMapping.isDown() == down) {
			return;
		}

		boolean pressFlipsUseKey = mc.options.toggleUse().get();
		if (pressFlipsUseKey) {
			useKeyMapping.setDown(true);
		}
		else {
			useKeyMapping.setDown(down);
		}
	}
}

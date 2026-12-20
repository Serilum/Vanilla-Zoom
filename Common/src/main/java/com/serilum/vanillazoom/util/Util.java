package com.serilum.vanillazoom.util;

import net.minecraft.client.Minecraft;

public class Util {
	public static void setUseKeyDown(Minecraft mc, boolean down) {
		mc.options.keyUse.setDown(down);
	}
}

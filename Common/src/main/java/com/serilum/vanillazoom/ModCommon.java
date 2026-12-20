package com.serilum.vanillazoom;


import com.serilum.collective.services.Services;
import com.serilum.vanillazoom.util.Variables;
import com.mojang.blaze3d.platform.InputConstants;

public class ModCommon {

	public static void init() {
		load();
	}

	private static void load() {
		
	}

	public static void loadHotkeys() {
		Variables.hotkey = Services.REGISTERKEYMAPPING.registerKeyMapping("collective.vanillazoom.key.togglezoom.desc", InputConstants.KEY_LALT,"key.categories.misc");
	}
}
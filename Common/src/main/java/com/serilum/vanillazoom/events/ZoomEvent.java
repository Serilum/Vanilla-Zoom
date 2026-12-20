package com.serilum.vanillazoom.events;

import com.serilum.vanillazoom.util.Util;
import com.serilum.vanillazoom.util.Variables;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpyglassItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

public class ZoomEvent {
	private static final Minecraft mc = Minecraft.getInstance();

	public static boolean showZoom = false;
	private static ItemStack previousStack = null;

	public static void onClientTick() {
		if (Variables.hotkey == null) {
			return;
		}

		Player player = mc.player;
		if (player == null) {
			return;
		}

		if (!player.level().isClientSide) {
			return;
		}

		boolean forceRelease = false;
		if (showZoom) {
			ItemStack offhandStack = player.getItemInHand(InteractionHand.OFF_HAND);
			if (offhandStack.getItem() instanceof SpyglassItem) {
				Util.setUseKeyDown(mc, true);

				if (!player.isUsingItem()) {
					offhandStack.use(player.level(), player, InteractionHand.OFF_HAND);
				}
			}
			else {
				forceRelease = true;
			}
		}

		if (Variables.hotkey.isDown() && !forceRelease) {
			if (!showZoom) {
				showZoom = true;

				previousStack = player.getItemInHand(InteractionHand.OFF_HAND).copy();

				ItemStack spyglassStack = new ItemStack(Items.SPYGLASS);
				spyglassStack.set(DataComponents.CUSTOM_NAME, Component.literal(""));
				player.setItemInHand(InteractionHand.OFF_HAND, spyglassStack);
			}
		}
		else {
			if (showZoom) {
				showZoom = false;

				if (player.isUsingItem() && player.getUseItem().getItem() instanceof SpyglassItem) {
					player.releaseUsingItem();
				}
				Util.setUseKeyDown(mc, false);

				if (previousStack != null) {
					player.setItemInHand(InteractionHand.OFF_HAND, previousStack.copy());
					previousStack = null;
				}
			}
		}
	}

	public static InteractionResultHolder<ItemStack> onItemUse(Player player, Level level, InteractionHand hand) {
		ItemStack itemStack = player.getItemInHand(hand);
		if (showZoom) {
			if (!(itemStack.getItem() instanceof SpyglassItem)) {
				return InteractionResultHolder.fail(itemStack);
			}
		}
		return InteractionResultHolder.pass(itemStack);
	}

	public static InteractionResult onEntityInteract(Player player, Level level, InteractionHand hand, Entity entity, EntityHitResult hitResult) {
		if (showZoom) {
			return InteractionResult.FAIL;
		}
		return InteractionResult.PASS;
	}
}

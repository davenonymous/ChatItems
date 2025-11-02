package com.davenonymous.chatitems.events;

import com.davenonymous.chatitems.ChatItems;
import com.davenonymous.chatitems.networking.SendItemMessagePayload;
import com.davenonymous.chatitems.util.ChatItemJEIPlugin;
import com.davenonymous.chatitems.util.OpenJEIClickEvent;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = ChatItems.MODID, value = Dist.CLIENT)
public class ClientEventListener {
	public static int lastButton = -1;
	public static boolean isCtrlDown = false;

	@SubscribeEvent
	public static void onScreenEventMouseClicked(ScreenEvent.MouseButtonPressed.Pre event) {
		lastButton = event.getButton();
	}

	@SubscribeEvent
	public static void onScreenEventKeyPressed(ScreenEvent.KeyPressed.Pre event) {
		if(event.getKeyCode() == 341 || event.getKeyCode() == 345) {
			isCtrlDown = true;
		}
	}

	@SubscribeEvent
	public static void onScreenEventKeyReleased(ScreenEvent.KeyReleased.Pre event) {
		if(event.getKeyCode() == 341 || event.getKeyCode() == 345) {
			isCtrlDown = false;
			return;
		}

		if(isCtrlDown && Minecraft.getInstance().options.keyChat.matches(event.getKeyCode(), event.getScanCode())) {
			if(event.getScreen() instanceof AbstractContainerScreen<?> container) {
				var hoveredSlot = container.getSlotUnderMouse();
				if(hoveredSlot == null) {
					return;
				}
				var itemStack = hoveredSlot.getItem();
				if(itemStack.isEmpty()) {
					return;
				}

				var newMessage = MutableComponent.create(itemStack.getDisplayName().getContents()).withStyle(
					style -> {
						return style
							.withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_ITEM, new HoverEvent.ItemStackInfo(itemStack)))
							.withClickEvent(new OpenJEIClickEvent())
							.withUnderlined(true);
					}
				);

				PacketDistributor.sendToServer(new SendItemMessagePayload(newMessage));
				event.setCanceled(true);
			}
		}
	}


	public static boolean chatItems$handleJEIClickEvent(Style style) {
		var clickEvent = style.getClickEvent();
		if(clickEvent != null && !clickEvent.getValue().equals("[item]")) {
			return false;
		}

		var hoverEvent = style.getHoverEvent();
		if(hoverEvent == null) {
			return false;
		}

		HoverEvent.ItemStackInfo itemstackinfo = hoverEvent.getValue(HoverEvent.Action.SHOW_ITEM);
		if(itemstackinfo == null) {
			return false;
		}

		ChatItemJEIPlugin.openRecipesForItem(itemstackinfo.getItemStack(), lastButton == 1 ? RecipeIngredientRole.INPUT : RecipeIngredientRole.OUTPUT);
		return true;
	}
}

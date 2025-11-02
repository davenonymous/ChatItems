package com.davenonymous.chatitems.util;

import com.davenonymous.chatitems.ChatItems;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.runtime.IJeiRuntime;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.ClientHooks;

@JeiPlugin
public class ChatItemJEIPlugin implements IModPlugin {
	public static final ResourceLocation PLUGIN_ID = ChatItems.resource("jei");
	public static IJeiRuntime JEI_RUNTIME;

	@Override
	public ResourceLocation getPluginUid() {
		return PLUGIN_ID;
	}

	@Override
	public void onRuntimeAvailable(IJeiRuntime jeiRuntime) {
		JEI_RUNTIME = jeiRuntime;
	}

	@Override
	public void onRuntimeUnavailable() {
		JEI_RUNTIME = null;
	}

	public static void openRecipesForItem(ItemStack itemStack, RecipeIngredientRole role) {
		if(JEI_RUNTIME == null || !(Minecraft.getInstance().screen instanceof ChatScreen chatScreen)) {
			return;
		}

		var focus = JEI_RUNTIME.getJeiHelpers().getFocusFactory().createFocus(role, VanillaTypes.ITEM_STACK, itemStack);
		var mc = Minecraft.getInstance();
		ClientHooks.clearGuiLayers(mc);
		ClientHooks.popGuiLayer(mc);
		JEI_RUNTIME.getRecipesGui().show(focus);
	}
}

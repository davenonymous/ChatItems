package com.davenonymous.chatitems;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(ChatItems.MODID)
public class ChatItems {
	public static final String MODID = "chatitems";

	public ChatItems(IEventBus modEventBus, ModContainer modContainer)
	{
	}

	public static ResourceLocation resource(String path) {
		return ResourceLocation.fromNamespaceAndPath(MODID, path);
	}
}

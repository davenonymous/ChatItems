package com.davenonymous.chatitems.networking;

import com.davenonymous.chatitems.ChatItems;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = ChatItems.MODID)
public class Register {
	@SubscribeEvent
	public static void register(final RegisterPayloadHandlersEvent event) {
		final PayloadRegistrar registrar = event.registrar("1");

		registrar.playToServer(SendItemMessagePayload.TYPE, SendItemMessagePayload.STREAM_CODEC, SendItemMessagePayload::handleOnServer);
	}
}

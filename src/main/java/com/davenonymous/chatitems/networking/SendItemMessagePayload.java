package com.davenonymous.chatitems.networking;

import com.davenonymous.chatitems.ChatItems;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record SendItemMessagePayload(Component message) implements CustomPacketPayload {
	public static final Type<SendItemMessagePayload> TYPE = new Type<>(ChatItems.resource("send_item_message"));

	public static final StreamCodec<RegistryFriendlyByteBuf, SendItemMessagePayload> STREAM_CODEC = StreamCodec.composite(
		ComponentSerialization.STREAM_CODEC, SendItemMessagePayload::message,
		SendItemMessagePayload::new
	);

	public static void handleOnServer(SendItemMessagePayload packet, IPayloadContext context) {
		context.enqueueWork(() -> {
			var message = packet.message();
			var player = context.player();
			var server = player.getServer();
			if(server == null) {
				return;
			}

			var fullMessage = Component.translatable("chatitems.chatitem.message_prefix", player.getDisplayName()).append(message);
			var playerList = server.getPlayerList();
			if(player.getTeam() != null) {
				playerList.broadcastSystemToTeam(player, fullMessage);
			} else {
				playerList.broadcastSystemMessage(fullMessage, false);
			}
		});
	}

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}

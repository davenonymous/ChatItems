package com.davenonymous.chatitems.mixin;

import com.davenonymous.chatitems.events.ClientEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Style;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import javax.annotation.Nullable;

@OnlyIn(Dist.CLIENT)
@Mixin(Screen.class)
public class HandleJeiClickEvents {

	@Inject(at = @At("HEAD"), method = "handleComponentClicked(Lnet/minecraft/network/chat/Style;)Z", cancellable = true, order = 2000)
	private void handleJeiClickEvents(@Nullable Style style, CallbackInfoReturnable<Boolean> cir) {
		if(style != null && style.getClickEvent() != null) {
			if(ClientEventListener.chatItems$handleJEIClickEvent(style)) {
				cir.setReturnValue(true);
				cir.cancel();
			}
		}
	}
}

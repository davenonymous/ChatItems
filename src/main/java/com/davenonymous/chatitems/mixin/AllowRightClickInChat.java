package com.davenonymous.chatitems.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.network.chat.Style;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@OnlyIn(Dist.CLIENT)
@Mixin(ChatScreen.class)
public abstract class AllowRightClickInChat {
	@Shadow
	private Style getComponentStyleAt(double mouseX, double mouseY) {
		throw new AssertionError();
	}

	@Shadow
	protected EditBox input;

	@Shadow
	private String initial;

	@Inject(
		method = "mouseClicked(DDI)Z",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/EditBox;mouseClicked(DDI)Z"),
		cancellable = true
	)
	private void onMouseClicked(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> cir) {
		ChatScreen that = (ChatScreen) (Object) this;
		if(button != 1) {
			return;
		}
		ChatComponent chatcomponent = Minecraft.getInstance().gui.getChat();
		if(chatcomponent.handleChatQueueClicked(mouseX, mouseY)) {
			cir.setReturnValue(true);
			return;
		}

		Style style = this.getComponentStyleAt(mouseX, mouseY);
		if(style != null && that.handleComponentClicked(style)) {
			this.initial = this.input.getValue();
			cir.setReturnValue(true);
		}
	}
}

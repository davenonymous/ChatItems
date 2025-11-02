package com.davenonymous.chatitems.util;

import net.minecraft.network.chat.ClickEvent;

public class OpenJEIClickEvent extends ClickEvent {
	public OpenJEIClickEvent() {
		super(Action.CHANGE_PAGE, "[item]");
	}
}

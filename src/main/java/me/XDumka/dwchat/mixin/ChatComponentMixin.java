package me.XDumka.dwchat.mixin;

import me.XDumka.dwchat.chat.ChatTabManager;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatComponent.class)
public abstract class ChatComponentMixin {
	@Inject(method = "addMessageToDisplayQueue", at = @At("HEAD"), cancellable = true)
	private void dwchat$filterDisplayedMessage(GuiMessage message, CallbackInfo ci) {
		if (!ChatTabManager.getInstance().shouldDisplayMessage(message.content())) {
			ci.cancel();
		}
	}
}

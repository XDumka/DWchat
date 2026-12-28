package me.XDumka.dwchat.mixin;

import me.XDumka.dwchat.chat.ChatPrefix;
import me.XDumka.dwchat.chat.ChatTab;
import me.XDumka.dwchat.chat.ChatTabManager;
import me.XDumka.dwchat.config.ConfigChat;
import me.XDumka.dwchat.ui.PrefixButton;
import me.XDumka.dwchat.ui.TabButton;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

@Mixin(ChatScreen.class)
public abstract class ChatScreenMixin extends Screen {
	@Shadow
	protected EditBox input;

	@Unique
	private final List<TabButton> tabButtons = new ArrayList<>();
	@Unique
	private final List<PrefixButton> prefixButtons = new ArrayList<>();

	protected ChatScreenMixin(Component title) {
		super(title);
	}

	@Inject(method = "init", at = @At("RETURN"))
	private void onInit(CallbackInfo ci) {
		if (!ConfigChat.chatTabsToggle) return;
		tabButtons.clear();
		prefixButtons.clear();
		ChatTabManager manager = ChatTabManager.getInstance();
		int x = 2 + ConfigChat.chatTabsXOffset;
		int y = this.height - 26;

		// вкладки
		for (ChatTab tab : manager.getTabs()) {
			TabButton btn = new TabButton(x, y, tab, event -> {
				if (event.hasShiftDown()) {
					manager.setBannedTab(tab);
				} else {
					manager.setActiveTab(tab);
				}
				updateTabs();
			});
			this.addRenderableWidget(btn);
			tabButtons.add(btn);
			x += btn.getWidth() + 2;
		}

		// префиксы
		x += 15;
		ChatPrefix prefix = manager.getCurrentPrefix();
		for (ChatPrefix iprefix : ChatPrefix.getAll()) {
			PrefixButton btn = new PrefixButton(x, y, iprefix, () -> {
				manager.setPrefix(iprefix);
				this.input.setValue(iprefix.get());
				updatePrefixes();
			});
			this.addRenderableWidget(btn);
			prefixButtons.add(btn);
			x += btn.getWidth() + 2;
		}

		updateTabs();
		updatePrefixes();

		if (this.input.getValue().isEmpty() && prefix != ChatPrefix.NONE) {
			this.input.setValue(prefix.get());
		}
	}

	@Inject(method = "handleChatInput", at = @At("HEAD"), cancellable = true)
	private void onSendMessage(String chatText, boolean addToRecent, CallbackInfo ci) {
		if (!ConfigChat.chatTabsToggle) return;
		ChatPrefix prefix = ChatTabManager.getInstance().getCurrentPrefix();
		if (prefix != ChatPrefix.NONE) {
			String prefixStr = prefix.get();
			if (chatText.equals(prefixStr)) {
				ci.cancel(); // ниче не отправлять если чел ничего не ввел после префикса
			}
		}
	}

	@Unique
	private void updateTabs() {
		ChatTabManager manager = ChatTabManager.getInstance();
		ChatTab active = manager.getActiveTab();
		for (TabButton btn : tabButtons) {
			btn.setActive(btn.getTab() == active);
			btn.setBanned(manager.isBanned(btn.getTab()));
		}
	}

	@Unique
	private void updatePrefixes() {
		ChatPrefix prefix = ChatTabManager.getInstance().getCurrentPrefix();
		for (PrefixButton btn : prefixButtons) {
			btn.setActive(btn.getPrefix() == prefix);
		}
	}
}

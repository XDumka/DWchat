package me.XDumka.dwchat.chat;

import me.XDumka.dwchat.mixin.ChatComponentAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ChatTabManager {
	private static ChatTabManager instance;
	private ChatPrefix currentPrefix = ChatPrefix.NONE;
	private final List<ChatTab> bannedTabs = new ArrayList<>();

	private final List<ChatTab> tabs = new ArrayList<>();
	private ChatTab activeTab;

	private ChatTabManager() {
		createTabs();
		activeTab = tabs.getFirst();
	}

	public static ChatTabManager getInstance() {
		if (instance == null) instance = new ChatTabManager();
		return instance;
	}

	private void createTabs() {
		// цвета в формате ARGB (0xAARRGGBB): рендерер 26.2 не рисует текст с нулевой альфой
		tabs.add(new ChatTab("ВСЁ", Collections.emptyList(),
				0xFFFFFFFF, 0xFFFFFF55, 0xFFAAAAAA, 0xFFFF5555));

		tabs.add(new ChatTab("КЛАН", Arrays.asList("[Клан]"),
				0xFFFFFFFF, 0xFFFFFF55, 0xFFAAAAAA, 0xFFFF5555));

		tabs.add(new ChatTab("ЛС", Arrays.asList("ЛС | "),
				0xFFFFFFFF, 0xFFFFFF55, 0xFFAAAAAA, 0xFFFF5555));

		tabs.add(new ChatTab("L", Arrays.asList("Ⓛ "),
				0xFFFFFFFF, 0xFFFFFF55, 0xFFAAAAAA, 0xFFFF5555));
		tabs.add(new ChatTab("G", Arrays.asList("Ⓖ "),
				0xFFFFFFFF, 0xFFFFFF55, 0xFFAAAAAA, 0xFFFF5555));

		tabs.add(new ChatTab("M", Arrays.asList("Ⓜ "),
				0xFFFFFFFF, 0xFFFFFF55, 0xFFAAAAAA, 0xFFFF5555));
	}

	public boolean shouldDisplayMessage(Component message) {
		for (ChatTab banned : bannedTabs) {
			if (banned != activeTab && banned.matches(message)) {
				return false;
			}
		}
		return activeTab != null && activeTab.matches(message);
	}

	public void setActiveTab(ChatTab tab) {
		if (tab != null && tab != this.activeTab) {
			this.activeTab = tab;
			refreshChat();
		}
	}

	public ChatTab getActiveTab() {
		return activeTab;
	}

	public boolean isBanned(ChatTab tab) {
		if (tab != null) {
			return this.bannedTabs.contains(tab);
		}
		return false;
	}

	public void setBannedTab(ChatTab tab) {
		if (tab != null) {
			if (this.bannedTabs.contains(tab)) {
				this.bannedTabs.remove(tab);
			} else {
				this.bannedTabs.add(tab);
			}
			refreshChat();
		}
	}

	public int getBannedSize() {
		return this.bannedTabs.size();
	}

	public List<ChatTab> getTabs() {
		return this.tabs;
	}

	public ChatPrefix getCurrentPrefix() {
		return this.currentPrefix;
	}

	public void setPrefix(ChatPrefix prefix) {
		this.currentPrefix = prefix;
	}

	/**
	 * Rebuilds the visible chat lines from the full message history of the current tab.
	 */
	public void refreshChat() {
		Minecraft minecraft = Minecraft.getInstance();
		if (minecraft == null || minecraft.gui == null || minecraft.gui.hud == null) {
			return;
		}
		ChatComponent chat = minecraft.gui.hud.getChat();
		if (chat != null) {
			((ChatComponentAccessor) chat).dwchat$refreshTrimmedMessages();
		}
	}
}

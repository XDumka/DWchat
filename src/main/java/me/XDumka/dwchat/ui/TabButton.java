package me.XDumka.dwchat.ui;

import me.XDumka.dwchat.chat.ChatTab;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

import java.util.function.Consumer;

public class TabButton extends Button {
	private final ChatTab tab;
	private boolean activeTab;
	private boolean banned = false;
	private final Consumer<MouseButtonEvent> leftClick;

	public TabButton(int x, int y, ChatTab tab, Consumer<MouseButtonEvent> leftClick) {
		super(x, y, Minecraft.getInstance().font.width(tab.name()) + 6, 12, Component.literal(tab.name()), button -> {}, DEFAULT_NARRATION);
		this.tab = tab;
		this.leftClick = leftClick;
	}

	public ChatTab getTab() {
		return tab;
	}

	public void setActive(boolean active) {
		this.activeTab = active;
	}

	public void setBanned(boolean banned) {
		this.banned = banned;
	}

	@Override
	public void onClick(MouseButtonEvent event, boolean doubleClick) {
		if (event.button() == 0) {
			this.leftClick.accept(event);
		}
	}

	@Override
	protected void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
		int textColor = activeTab
				? tab.selectedColor()
				: (banned ? tab.bannedColor() : (isHovered() ? tab.hoveredColor() : tab.color()));

		graphics.fill(getX(), getY(), getX() + this.width, getY() + this.height, 0x80000000);
		graphics.centeredText(Minecraft.getInstance().font, getMessage(),
				getX() + this.width / 2, getY() + (this.height - 8) / 2, textColor);
	}
}

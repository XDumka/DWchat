package me.XDumka.dwchat.ui;

import me.XDumka.dwchat.chat.ChatPrefix;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

public class PrefixButton extends Button {
	private final ChatPrefix prefix;
	private boolean activePrefix;

	public PrefixButton(int x, int y, ChatPrefix prefix, Runnable onPress) {
		super(x, y, Minecraft.getInstance().font.width(prefix.getText()) + 6, 12, Component.literal(prefix.getText()), button -> onPress.run(), DEFAULT_NARRATION);
		this.prefix = prefix;
	}

	public ChatPrefix getPrefix() {
		return prefix;
	}

	public void setActive(boolean active) {
		this.activePrefix = active;
	}

	@Override
	protected void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
		int color = activePrefix ? 0xFFAAAAAA : (isHovered() ? 0xFFFFFF55 : 0xFFFFFFFF);
		graphics.fill(getX(), getY(), getX() + this.width, getY() + this.height, 0x80000000);
		graphics.centeredText(Minecraft.getInstance().font, getMessage(),
				getX() + this.width / 2, getY() + (this.height - 8) / 2, color);
	}
}

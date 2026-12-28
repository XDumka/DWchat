package me.XDumka.dwchat;

import com.teamresourceful.resourcefulconfig.api.client.ResourcefulConfigScreen;
import com.teamresourceful.resourcefulconfig.api.loader.Configurator;
import me.XDumka.dwchat.chat.ChatTabManager;
import me.XDumka.dwchat.config.Config;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.minecraft.client.Minecraft;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DwChatClient implements ClientModInitializer {
	public static final String MODID = "dwchat";
	public static final Logger LOGGER = LoggerFactory.getLogger("DW Chat");
	public static final Configurator CONFIGURATOR = new Configurator(MODID);

	@Override
	public void onInitializeClient() {
		LOGGER.info("DW Chat initialized");
		CONFIGURATOR.register(Config.class);
		ChatTabManager.getInstance();

		ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
			dispatcher.register(ClientCommands.literal("dwchat").executes(context -> openConfig()));
			dispatcher.register(ClientCommands.literal("dwc").executes(context -> openConfig()));
		});
	}

	private static int openConfig() {
		Minecraft minecraft = Minecraft.getInstance();
		minecraft.execute(() -> minecraft.gui.setScreen(ResourcefulConfigScreen.getFactory(MODID).apply(null)));
		return 1;
	}
}

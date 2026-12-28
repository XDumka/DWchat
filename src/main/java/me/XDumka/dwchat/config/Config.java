package me.XDumka.dwchat.config;

import com.teamresourceful.resourcefulconfig.api.annotations.ConfigInfo;
import me.XDumka.dwchat.DwChatClient;

@com.teamresourceful.resourcefulconfig.api.annotations.Config(
		value = DwChatClient.MODID,
		categories = {
				ConfigChat.class
		}
)
@ConfigInfo(
		icon = "code",
		title = "§b§lDW Chat",
		description = "Chat tabs, prefixes and focus tweaks for Diamond World",
		descriptionTranslation = "dwchat.config.info"
)
public class Config {
}

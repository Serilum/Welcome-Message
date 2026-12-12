package com.serilum.welcomemessage.util;

import com.natamus.collective.functions.MessageFunctions;
import com.serilum.welcomemessage.config.ConfigHandler;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.player.Player;

import java.net.URI;
import java.net.URISyntaxException;

public class Util {
	public static void sendWelcomeMessage(Player player, String text, ChatFormatting colour, boolean emptyLine, String url) {
		if (!ConfigHandler.parseMessageTranslationKeys || containsLink(text)) {
			MessageFunctions.sendMessage(player, text, colour, emptyLine, url);
			return;
		}

		MutableComponent message = Component.translatable(text).withStyle(colour);
		MessageFunctions.sendMessage(player, withLink(message, url), emptyLine);
	}

	public static boolean containsLink(String text) {
		return text.contains("http") || text.contains("www.");
	}

	public static MutableComponent withLink(MutableComponent message, String url) {
		String fullUrl = url;
		if (url.startsWith("www.")) {
			fullUrl = "https://" + url;
		}

		if (!fullUrl.startsWith("http://") && !fullUrl.startsWith("https://")) {
			return message;
		}

		try {
			return message.withStyle(message.getStyle().withClickEvent(new ClickEvent.OpenUrl(new URI(fullUrl))));
		}
		catch (URISyntaxException ignored) { }

		return message;
	}
}

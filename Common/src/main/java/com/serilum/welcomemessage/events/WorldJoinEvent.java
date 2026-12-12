package com.serilum.welcomemessage.events;

import com.natamus.collective.functions.ColourFunctions;
import com.serilum.welcomemessage.config.ConfigHandler;
import com.serilum.welcomemessage.data.Constants;
import com.serilum.welcomemessage.util.Reference;
import com.serilum.welcomemessage.util.Util;
import net.minecraft.ChatFormatting;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class WorldJoinEvent {
	public static void onSpawn(Level level, Player player) {
		if (level.isClientSide()) {
			return;
		}

		if (ConfigHandler.onlyRunOnDedicatedServers) {
			MinecraftServer minecraftServer = level.getServer();
			if (minecraftServer != null) {
				if (!minecraftServer.isDedicatedServer()) {
					return;
				}
			}
		}
		
		boolean emptyline = ConfigHandler.sendEmptyLineBeforeFirstMessage;
		
		if (!ConfigHandler.messageOneText.isEmpty()) {
			ChatFormatting oneColour = ColourFunctions.getById(ConfigHandler.messageOneColourIndex);
			if (oneColour == null) {
				Constants.logger.warn("[" + Reference.NAME + "]Unable to find text formatting colour for message one with '" + ConfigHandler.messageOneColourIndex + "'.");
				return;
			}
			
			Util.sendWelcomeMessage(player, ConfigHandler.messageOneText, oneColour, emptyline, ConfigHandler.messageOneOptionalURL.trim());
			emptyline = false;
		}
		
		if (!ConfigHandler.messageTwoText.isEmpty()) {
			ChatFormatting twoColour = ColourFunctions.getById(ConfigHandler.messageTwoColourIndex);
			if (twoColour == null) {
				Constants.logger.warn("[" + Reference.NAME + "]Unable to find text formatting colour for message two with '" + ConfigHandler.messageTwoColourIndex + "'.");
				return;
			}
			
			Util.sendWelcomeMessage(player, ConfigHandler.messageTwoText, twoColour, emptyline, ConfigHandler.messageTwoOptionalURL.trim());
			emptyline = false;
		}
		
		if (!ConfigHandler.messageThreeText.isEmpty()) {
			ChatFormatting threeColour = ColourFunctions.getById(ConfigHandler.messageThreeColourIndex);
			if (threeColour == null) {
				Constants.logger.warn("[" + Reference.NAME + "]Unable to find text formatting colour for message three with '" + ConfigHandler.messageThreeColourIndex + "'.");
				return;
			}
			
			Util.sendWelcomeMessage(player, ConfigHandler.messageThreeText, threeColour, emptyline, ConfigHandler.messageThreeOptionalURL.trim());
		}
	}
}

package com.serilum.welcomemessage;

import com.serilum.collective.check.RegisterMod;
import com.serilum.collective.check.ShouldLoadCheck;
import com.serilum.collective.fabric.callbacks.CollectivePlayerEvents;
import com.serilum.welcomemessage.events.WorldJoinEvent;
import com.serilum.welcomemessage.util.Reference;
import net.fabricmc.api.ModInitializer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class ModFabric implements ModInitializer {
	
	@Override
	public void onInitialize() {
		if (!ShouldLoadCheck.shouldLoad(Reference.MOD_ID)) {
			return;
		}

		setGlobalConstants();
		ModCommon.init();

		loadEvents();

		RegisterMod.register(Reference.NAME, Reference.MOD_ID, Reference.VERSION, Reference.ACCEPTED_VERSIONS);
	}

	private void loadEvents() {
		CollectivePlayerEvents.PLAYER_LOGGED_IN.register((Level world, Player player) -> {
			WorldJoinEvent.onSpawn(world, player);
		});
	}

	private static void setGlobalConstants() {

	}
}

package com.serilum.customcredits.fabric.cmds;

import com.mojang.brigadier.CommandDispatcher;
import com.serilum.customcredits.cmds.CommandCredits;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

public class FabricCommandCredits {
	public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
		dispatcher.register(ClientCommandManager.literal("credits")
			.then(ClientCommandManager.literal("show")
			.executes((command) -> {
				return CommandCredits.show(false, true, false);
			})
			.then(ClientCommandManager.literal("all")
			.executes((command) -> {
				return CommandCredits.show(true, true, true);
			}))
			.then(ClientCommandManager.literal("poem")
			.executes((command) -> {
				return CommandCredits.show(true, false, false);
			}))
			.then(ClientCommandManager.literal("credits")
			.executes((command) -> {
				return CommandCredits.show(false, true, false);
			}))
			.then(ClientCommandManager.literal("postcredits")
			.executes((command) -> {
				return CommandCredits.show(false, false, true);
			})))
		);
	}
}

package com.serilum.customcredits.fabric.cmds;

import com.mojang.brigadier.CommandDispatcher;
import com.serilum.customcredits.cmds.CommandCredits;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;

public class FabricCommandCredits {
	public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
		dispatcher.register(ClientCommands.literal("credits")
			.then(ClientCommands.literal("show")
			.executes((command) -> {
				return CommandCredits.show(false, true, false);
			})
			.then(ClientCommands.literal("all")
			.executes((command) -> {
				return CommandCredits.show(true, true, true);
			}))
			.then(ClientCommands.literal("poem")
			.executes((command) -> {
				return CommandCredits.show(true, false, false);
			}))
			.then(ClientCommands.literal("credits")
			.executes((command) -> {
				return CommandCredits.show(false, true, false);
			}))
			.then(ClientCommands.literal("postcredits")
			.executes((command) -> {
				return CommandCredits.show(false, false, true);
			})))
		);
	}
}

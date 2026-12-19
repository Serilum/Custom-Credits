package com.serilum.customcredits.cmds;

import com.mojang.brigadier.CommandDispatcher;
import com.serilum.customcredits.data.Constants;
import com.serilum.customcredits.util.Util;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

public class CommandCredits {
	public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register(Commands.literal("credits")
			.then(Commands.literal("show")
			.executes((command) -> {
				return show(false, true, false);
			})
			.then(Commands.literal("all")
			.executes((command) -> {
				return show(true, true, true);
			}))
			.then(Commands.literal("poem")
			.executes((command) -> {
				return show(true, false, false);
			}))
			.then(Commands.literal("credits")
			.executes((command) -> {
				return show(false, true, false);
			}))
			.then(Commands.literal("postcredits")
			.executes((command) -> {
				return show(false, false, true);
			})))
		);
	}

	public static int show(boolean showPoem, boolean showCredits, boolean showPostCredits) {
		Player player = Constants.mc.player;
		if (player == null) {
			return 0;
		}

		player.displayClientMessage(Component.translatable("collective.customcredits.message.showingcredits"), true);

		Util.showCredits(showPoem, showCredits, showPostCredits);
		return 1;
	}
}

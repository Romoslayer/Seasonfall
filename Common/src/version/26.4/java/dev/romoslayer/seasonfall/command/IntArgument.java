package dev.romoslayer.seasonfall.command;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.arguments.IntegerArgument;

/**
 * Whole-number command arguments. From 26.4 commands only accept the game's own argument types (a plain Brigadier
 * IntegerArgumentType fails command registration with "Invalid argument type").
 */
final class IntArgument {
	private IntArgument() {
	}

	static ArgumentType<Integer> atLeast(int min) {
		return IntegerArgument.integer(min);
	}

	static ArgumentType<Integer> between(int min, int max) {
		return IntegerArgument.integer(min, max);
	}

	static int get(CommandContext<?> context, String name) {
		return IntegerArgument.getInteger(context, name);
	}
}

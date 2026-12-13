package dev.romoslayer.seasonfall.command;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.context.CommandContext;

/** Whole-number command arguments. Up to 26.3 commands take Brigadier's own argument types. */
final class IntArgument {
	private IntArgument() {
	}

	static ArgumentType<Integer> atLeast(int min) {
		return IntegerArgumentType.integer(min);
	}

	static ArgumentType<Integer> between(int min, int max) {
		return IntegerArgumentType.integer(min, max);
	}

	static int get(CommandContext<?> context, String name) {
		return IntegerArgumentType.getInteger(context, name);
	}
}

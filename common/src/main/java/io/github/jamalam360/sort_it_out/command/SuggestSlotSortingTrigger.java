package io.github.jamalam360.sort_it_out.command;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import io.github.jamalam360.sort_it_out.preference.UserPreferences;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.suggestions.SerializableCustomSuggestion;
import net.minecraft.commands.suggestions.SuggestionContext;

import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

public class SuggestSlotSortingTrigger implements SerializableCustomSuggestion {
    private static final SuggestSlotSortingTrigger INSTANCE = new SuggestSlotSortingTrigger();
    public static final Type<SuggestSlotSortingTrigger> TYPE = SerializableCustomSuggestion.singletonType(INSTANCE);

    @Override
    public Type<SuggestSlotSortingTrigger> type() {
        return TYPE;
    }

    public static SuggestionProvider<CommandSourceStack> suggestSlotSortingTrigger() {
        return INSTANCE.toBrigadier();
    }

    @Override
    public CompletableFuture<Suggestions> generate(CommandContext<? extends SuggestionContext> context, SuggestionsBuilder builder) throws CommandSyntaxException {
        return SuggestionContext.suggest(Stream.of(UserPreferences.SlotSortingTrigger.values()).map(Enum::name), builder);
    }
}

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

public class SuggestSortingComparator implements SerializableCustomSuggestion {
    private static final SuggestSortingComparator INSTANCE = new SuggestSortingComparator();
    public static final SerializableCustomSuggestion.Type<SuggestSortingComparator> TYPE = SerializableCustomSuggestion.singletonType(INSTANCE);

    @Override
    public SerializableCustomSuggestion.Type<SuggestSortingComparator> type() {
        return TYPE;
    }

    public static SuggestionProvider<CommandSourceStack> suggestSortingComparator() {
        return INSTANCE.toBrigadier();
    }

    @Override
    public CompletableFuture<Suggestions> generate(CommandContext<? extends SuggestionContext> context, SuggestionsBuilder builder) throws CommandSyntaxException {
        return SuggestionContext.suggest(Stream.of(UserPreferences.SortingComparator.values()).map(Enum::name), builder);
    }
}

package dev.hytalemodding.command;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.AbstractCommand;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;
import dev.hytalemodding.config.PluginConfig;
import dev.hytalemodding.players.OnlinePlayerDirectory;
import dev.hytalemodding.search.PlayerNameMatcher;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

/** Runs an online-player name query and reports matching usernames to the caller. */
public final class FindNamesCommand extends AbstractCommand {

    private final RequiredArg<String> queryArgument;
    private final OnlinePlayerDirectory onlinePlayers;
    private final PlayerNameMatcher matcher;
    private final PluginConfig config;

    public FindNamesCommand(OnlinePlayerDirectory onlinePlayers, PlayerNameMatcher matcher, PluginConfig config) {
        super("findnames", "Find online players matching a username query.");
        this.onlinePlayers = onlinePlayers;
        this.matcher = matcher;
        this.config = config;
        queryArgument = withRequiredArg("query", "Username prefix or partial text", ArgTypes.STRING);
    }

    @Nullable
    @Override
    protected CompletableFuture<Void> execute(@Nonnull CommandContext context) {
        if (!config.isEnabled()) {
            context.sendMessage(Message.raw("Online player name search is disabled."));
            return CompletableFuture.completedFuture(null);
        }

        var matches = matcher.findMatches(context.get(queryArgument), onlinePlayers.getOnlineUsernames());
        if (matches.isEmpty()) {
            context.sendMessage(Message.raw("No online players match that query."));
        } else {
            context.sendMessage(Message.raw("Matching online players: " + String.join(", ", matches)));
        }
        return CompletableFuture.completedFuture(null);
    }
}

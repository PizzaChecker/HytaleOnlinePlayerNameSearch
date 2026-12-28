package dev.hytalemodding;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.event.events.player.PlayerDisconnectEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import dev.hytalemodding.command.FindNamesCommand;
import dev.hytalemodding.config.PluginConfig;
import dev.hytalemodding.players.OnlinePlayerDirectory;
import dev.hytalemodding.search.PlayerNameMatcher;

import javax.annotation.Nonnull;

/** Registers the online-player directory, lifecycle events, and name-search command. */
public class OnlinePlayerNameSearchPlugin extends JavaPlugin {

    private final OnlinePlayerDirectory onlinePlayers = new OnlinePlayerDirectory();
    private final com.hypixel.hytale.server.core.util.Config<PluginConfig> config;

    public OnlinePlayerNameSearchPlugin(@Nonnull JavaPluginInit init) {
        super(init);
        config = withConfig("online_player_name_search", PluginConfig.CODEC);
    }

    @Override
    protected void setup() {
        config.save();
        for (PlayerRef player : Universe.get().getPlayers()) {
            onlinePlayers.addPlayer(player.getUuid(), player.getUsername());
        }

        getEventRegistry().registerGlobal(PlayerReadyEvent.class, this::onPlayerReady);
        getEventRegistry().registerGlobal(PlayerDisconnectEvent.class, event ->
                onlinePlayers.removePlayer(event.getPlayerRef().getUuid()));
        getCommandRegistry().registerCommand(new FindNamesCommand(
                onlinePlayers,
                new PlayerNameMatcher(
                        config.get().isCaseSensitive(),
                        config.get().isPartialMatchingEnabled(),
                        config.get().getMaximumResults()),
                config.get()));
    }

    private void onPlayerReady(PlayerReadyEvent event) {
        Ref<EntityStore> ref = event.getPlayerRef();
        if (!ref.isValid()) {
            return;
        }

        Store<EntityStore> store = ref.getStore();
        PlayerRef player = store.getComponent(ref, PlayerRef.getComponentType());
        if (player != null) {
            onlinePlayers.addPlayer(player.getUuid(), player.getUsername());
        }
    }
}

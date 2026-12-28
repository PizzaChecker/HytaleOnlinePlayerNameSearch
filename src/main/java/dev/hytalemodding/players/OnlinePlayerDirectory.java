package dev.hytalemodding.players;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/** Maintains a sorted, immutable snapshot of the currently connected usernames. */
public final class OnlinePlayerDirectory {

    private final Map<UUID, String> usernamesByPlayerId = new HashMap<>();
    private volatile List<String> onlineUsernames = List.of();

    public synchronized void addPlayer(UUID playerId, String username) {
        if (playerId == null || username == null || username.isBlank()) {
            return;
        }

        String previousUsername = usernamesByPlayerId.put(playerId, username);
        if (!username.equals(previousUsername)) {
            refreshSnapshot();
        }
    }

    public synchronized void removePlayer(UUID playerId) {
        if (playerId != null && usernamesByPlayerId.remove(playerId) != null) {
            refreshSnapshot();
        }
    }

    public List<String> getOnlineUsernames() {
        return onlineUsernames;
    }

    private void refreshSnapshot() {
        List<String> updated = new ArrayList<>(usernamesByPlayerId.values());
        updated.sort(String.CASE_INSENSITIVE_ORDER.thenComparing(Comparator.naturalOrder()));
        onlineUsernames = List.copyOf(updated);
    }
}

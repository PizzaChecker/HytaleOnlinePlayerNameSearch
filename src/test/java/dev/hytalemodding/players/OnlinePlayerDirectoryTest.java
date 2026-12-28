package dev.hytalemodding.players;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Verifies that online-player names are kept current and invalid entries are ignored. */
class OnlinePlayerDirectoryTest {

    @Test
    void tracksPlayersJoiningAndDisconnecting() {
        OnlinePlayerDirectory directory = new OnlinePlayerDirectory();
        UUID firstPlayer = UUID.randomUUID();
        UUID secondPlayer = UUID.randomUUID();

        directory.addPlayer(firstPlayer, "Samantha");
        directory.addPlayer(secondPlayer, "Samuel");
        assertEquals(java.util.List.of("Samantha", "Samuel"), directory.getOnlineUsernames());

        directory.removePlayer(firstPlayer);
        assertEquals(java.util.List.of("Samuel"), directory.getOnlineUsernames());
    }

    @Test
    void ignoresInvalidPlayerDataAndHandlesAnEmptyDirectory() {
        OnlinePlayerDirectory directory = new OnlinePlayerDirectory();
        directory.addPlayer(null, "Samantha");
        directory.addPlayer(UUID.randomUUID(), " ");
        directory.removePlayer(UUID.randomUUID());

        assertEquals(java.util.List.of(), directory.getOnlineUsernames());
    }

    @Test
    void replacesUpdatedNameForAnExistingPlayer() {
        OnlinePlayerDirectory directory = new OnlinePlayerDirectory();
        UUID playerId = UUID.randomUUID();
        directory.addPlayer(playerId, "Sam");
        directory.addPlayer(playerId, "Samuel");

        assertEquals(java.util.List.of("Samuel"), directory.getOnlineUsernames());
    }
}

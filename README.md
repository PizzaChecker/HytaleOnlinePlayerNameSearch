# Online Player Name Search

A server-side Hytale plugin for finding currently online players by username.

## Command

Use `/findnames <text>` in chat. The command displays matching online usernames, or reports when no players match. Username matching is case-insensitive by default. Prefix matches are listed before partial matches, and results are sorted alphabetically within each group.

## Configuration

The plugin creates `online_player_name_search` configuration with these defaults:

| Setting | Default | Description |
| --- | --- | --- |
| `Enabled` | `true` | Enables or disables the command. |
| `MaximumResults` | `5` | Maximum number of matching players to display (1–20). |
| `CaseSensitive` | `false` | Requires matching letter case when enabled. |
| `IncludePartialMatches` | `true` | Includes names containing the search text, after prefix matches. |

The online-player list is updated as players join and disconnect.

## Requirements

- Hytale Server `0.8.3`
- Java 25

## Build

On Windows, run:

```powershell
.\gradlew.bat test
.\gradlew.bat build
```

The plugin JAR is generated at `build\libs\OnlinePlayerNameSearch-1.0.0.jar`.

## Install

Copy the JAR into the Hytale server's `mods` directory and restart the server. Players do not need to install anything on their own clients.

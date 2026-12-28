package dev.hytalemodding.search;

import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Filters and ranks online usernames for a text query. */
public final class PlayerNameMatcher {

    private final boolean caseSensitive;
    private final boolean includePartialMatches;
    private final int maximumResults;

    public PlayerNameMatcher(boolean caseSensitive, boolean includePartialMatches, int maximumResults) {
        this.caseSensitive = caseSensitive;
        this.includePartialMatches = includePartialMatches;
        this.maximumResults = Math.max(1, Math.min(maximumResults, 20));
    }

    public List<String> findMatches(String query, Collection<String> usernames) {
        if (query == null || query.isBlank() || usernames == null) {
            return List.of();
        }

        String search = query.strip();
        String comparableSearch = normalize(search);
        Map<String, String> matchesByNormalizedName = new LinkedHashMap<>();

        for (String username : usernames) {
            if (username == null || username.isBlank()) {
                continue;
            }

            String candidate = normalize(username);
            if (candidate.startsWith(comparableSearch)
                    || (includePartialMatches && candidate.contains(comparableSearch))) {
                matchesByNormalizedName.putIfAbsent(normalizeKey(username), username);
            }
        }

        Comparator<String> order = Comparator
                .comparing((String username) -> !normalize(username).startsWith(comparableSearch))
                .thenComparing(String.CASE_INSENSITIVE_ORDER)
                .thenComparing(Comparator.naturalOrder());

        return matchesByNormalizedName.values().stream()
                .sorted(order)
                .limit(maximumResults)
                .toList();
    }

    private String normalize(String value) {
        return caseSensitive ? value : value.toLowerCase(Locale.ROOT);
    }

    private String normalizeKey(String value) {
        return value.toLowerCase(Locale.ROOT);
    }
}

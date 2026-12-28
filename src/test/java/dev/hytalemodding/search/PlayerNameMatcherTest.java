package dev.hytalemodding.search;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Verifies name-query matching, ranking, filtering, and result limits. */
class PlayerNameMatcherTest {

    private final PlayerNameMatcher matcher = new PlayerNameMatcher(false, true, 5);

    @Test
    void matchesCaseInsensitivelyAndPrioritizesPrefixes() {
        assertEquals(
                List.of("Samantha", "SamTheBuilder", "Samuel1234", "ItsSam"),
                matcher.findMatches("sam", List.of("ItsSam", "Samuel1234", "Samantha", "SamTheBuilder")));
    }

    @Test
    void sortsMatchesAndHonorsResultLimit() {
        assertEquals(
                List.of("Alex", "alexander"),
                new PlayerNameMatcher(false, true, 2).findMatches("al", List.of("alexander", "Alex", "Alfred")));
    }

    @Test
    void canDisablePartialMatchesAndEnableCaseSensitivity() {
        assertEquals(List.of(), new PlayerNameMatcher(false, false, 5).findMatches("sam", List.of("ItsSam")));
        assertEquals(List.of(), new PlayerNameMatcher(true, true, 5).findMatches("sam", List.of("Samuel")));
    }

    @Test
    void emptyQueryAndNoMatchesReturnNoSuggestions() {
        assertEquals(List.of(), matcher.findMatches("  ", List.of("Samantha")));
        assertEquals(List.of(), matcher.findMatches("xyz", List.of("Samantha")));
        assertEquals(List.of(), matcher.findMatches("sam", List.of()));
    }

    @Test
    void ignoresInvalidAndDuplicateNames() {
        assertEquals(
                List.of("Samantha"),
                matcher.findMatches("sam", java.util.Arrays.asList(null, "", "Samantha", "samantha")));
    }
}

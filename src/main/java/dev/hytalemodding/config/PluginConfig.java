package dev.hytalemodding.config;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;

/** Configurable options for online-player name searches. */
public final class PluginConfig {

    public static final BuilderCodec<PluginConfig> CODEC = BuilderCodec.builder(PluginConfig.class, PluginConfig::new)
            .append(
                    new KeyedCodec<>("Enabled", Codec.BOOLEAN),
                    (config, value, extraInfo) -> config.enabled = value,
                    (config, extraInfo) -> config.enabled)
            .add()
            .append(
                    new KeyedCodec<>("MaximumResults", Codec.INTEGER),
                    (config, value, extraInfo) -> config.maximumResults = value,
                    (config, extraInfo) -> config.maximumResults)
            .add()
            .append(
                    new KeyedCodec<>("CaseSensitive", Codec.BOOLEAN),
                    (config, value, extraInfo) -> config.caseSensitive = value,
                    (config, extraInfo) -> config.caseSensitive)
            .add()
            .append(
                    new KeyedCodec<>("IncludePartialMatches", Codec.BOOLEAN),
                    (config, value, extraInfo) -> config.includePartialMatches = value,
                    (config, extraInfo) -> config.includePartialMatches)
            .add()
            .build();

    private boolean enabled = true;
    private int maximumResults = 5;
    private boolean caseSensitive;
    private boolean includePartialMatches = true;

    private PluginConfig() {
    }

    public boolean isEnabled() {
        return enabled;
    }

    public int getMaximumResults() {
        return maximumResults;
    }

    public boolean isCaseSensitive() {
        return caseSensitive;
    }

    public boolean isPartialMatchingEnabled() {
        return includePartialMatches;
    }
}

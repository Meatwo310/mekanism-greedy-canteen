package net.meatwo310.greedycanteen.config;

import net.meatwo310.greedycanteen.mdk.config.ConfigEntries;
import net.meatwo310.greedycanteen.mdk.config.ConfigEntry;
import net.meatwo310.greedycanteen.mdk.config.ConfigEntryBuilder;

public final class ServerConfig {
    private static final ConfigEntryBuilder BUILDER = new ConfigEntryBuilder();

    public static final ConfigEntry.DoubleEntry TARGET_SATURATION = BUILDER
            .comment("The target saturation level for extra drinking/injection")
            .defineInRange("targetSaturation", 18.4, 0.0, 20.0);

    public static final ConfigEntries CANTEEN = BUILDER
            .category("canteen", Canteen.ENTRIES);

    public static final ConfigEntries INJECTION_UNIT = BUILDER
            .category("injectionUnit", InjectionUnit.ENTRIES);

    public static final ConfigEntries ENTRIES = BUILDER.build();

    private ServerConfig() {}

    public static final class Canteen {
        private static final ConfigEntryBuilder BUILDER = new ConfigEntryBuilder();

        public static final ConfigEntry.BooleanEntry ENABLE_EXTRA_DRINKING = BUILDER
                .comment("Set to true to allow extra drinking with the canteen")
                .define("enableExtraDrinking", true);

        public static final ConfigEntries ENTRIES = BUILDER.build();

        private Canteen() {}
    }

    public static final class InjectionUnit {
        private static final ConfigEntryBuilder BUILDER = new ConfigEntryBuilder();

        public static final ConfigEntry.BooleanEntry ENABLE_EXTRA_INJECTION = BUILDER
                .comment("Set to true to allow extra injection with the nutritional injection unit")
                .define("enableExtraInjection", true);

        public static final ConfigEntry.BooleanEntry PAUSE_WHEN_FULL_HEALTH = BUILDER
                .comment("Set to true to pause extra injection when the player's health is full")
                .define("pauseWhenFullHealth", true);

        public static final ConfigEntries ENTRIES = BUILDER.build();

        private InjectionUnit() {}
    }
}

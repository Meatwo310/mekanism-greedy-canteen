package net.meatwo310.greedycanteen.config;

import net.meatwo310.greedycanteen.mdk.config.ConfigEntries;
import net.meatwo310.greedycanteen.mdk.config.ConfigEntryBuilder;

public class ServerConfig {
    private static final ConfigEntryBuilder BUILDER = new ConfigEntryBuilder();

    public static final ConfigEntries ENTRIES = BUILDER.build();
}

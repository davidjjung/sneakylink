package com.davigj.sneaky_link.core;

import net.minecraftforge.common.ForgeConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class SLConfig {
    public static class Common {
        public final ForgeConfigSpec.ConfigValue<Double> collectionRadius;
        public final ForgeConfigSpec.ConfigValue<Double> collectionDepth;
        public final ForgeConfigSpec.ConfigValue<Double> collectionHeight;
        public final ForgeConfigSpec.ConfigValue<Boolean> instantPickup;

        Common (ForgeConfigSpec.Builder builder) {
            builder.push("changes");
            collectionRadius = builder.comment("Horizontal radius within which the player picks up item entities").defineInRange("Collection radius", 3.0D, 0.0D, 8.0D);
            collectionDepth = builder.comment("Amount of blocks below the player where sneaking picks up item entities").defineInRange("Collection depth", 2.0D, 0.0D, 8.0D);
            collectionHeight = builder.comment("Amount of blocks above the player where sneaking picks up item entities").defineInRange("Collection height", 0.0D, 0.0D, 8.0D);
            instantPickup = builder.comment("Pick up item entities regardless of their cooldown after being dropped from a player's inventory").define("Ignore pickup delay", false);
            builder.pop();
        }
    }

    static final ForgeConfigSpec COMMON_SPEC;
    public static final SLConfig.Common COMMON;


    static {
        final Pair<Common, ForgeConfigSpec> specPair = new ForgeConfigSpec.Builder().configure(SLConfig.Common::new);
        COMMON_SPEC = specPair.getRight();
        COMMON = specPair.getLeft();
    }
}

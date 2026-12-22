package com.davigj.sneaky_link.core;

import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class SLConfig {
    public static class Common {
        public final ModConfigSpec.ConfigValue<Double> collectionRadius;
        public final ModConfigSpec.ConfigValue<Double> collectionDepth;
        public final ModConfigSpec.ConfigValue<Double> collectionHeight;
        public final ModConfigSpec.ConfigValue<Boolean> instantPickup;
        public final ModConfigSpec.ConfigValue<Boolean> scalesWithAttribute;
        public final ModConfigSpec.ConfigValue<Double> attributeBonusMultiplier;

        Common (ModConfigSpec.Builder builder) {
            builder.push("changes");
            collectionRadius = builder.comment("Horizontal radius within which the player picks up item entities").defineInRange("Collection radius", 3.0D, 0.0D, 8.0D);
            collectionDepth = builder.comment("Amount of blocks below the player where sneaking picks up item entities").defineInRange("Collection depth", 2.0D, 0.0D, 8.0D);
            collectionHeight = builder.comment("Amount of blocks above the player where sneaking picks up item entities").defineInRange("Collection height", 0.0D, 0.0D, 8.0D);
            instantPickup = builder.comment("Pick up item entities regardless of their cooldown after being dropped from a player's inventory").define("Ignore pickup delay", false);
            scalesWithAttribute = builder.comment("Scale pickup radii with the player's block reach attribute").define("Scale with attribute", true);
            attributeBonusMultiplier = builder.comment("Attribute bonus multiplier in case you want to scale it exactly with block reach").define("Attribute bonus multiplier", 1.0);
            builder.pop();
        }
    }

    static final ModConfigSpec COMMON_SPEC;
    public static final SLConfig.Common COMMON;


    static {
        final Pair<Common, ModConfigSpec> specPair = new ModConfigSpec.Builder().configure(SLConfig.Common::new);
        COMMON_SPEC = specPair.getRight();
        COMMON = specPair.getLeft();
    }
}


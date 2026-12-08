package com.drehverschluss.apothic_accessories_fix;

import net.neoforged.neoforge.common.ModConfigSpec;

/** Common config (config/apothic_accessories_fix-common.toml), only used where the game logic runs (server or singleplayer). */
public final class Config {
    public static final ModConfigSpec.BooleanValue DAMAGE_REDUCTION;
    public static final ModConfigSpec.BooleanValue HIT_EFFECTS;
    public static final ModConfigSpec.BooleanValue DAMAGE_PROTECTION;
    public static final ModConfigSpec.BooleanValue STACK_EQUAL_BONUSES;
    public static final ModConfigSpec.BooleanValue FIX_SIMULTANEOUS_CHANGES;
    static final ModConfigSpec SPEC;

    private Config() {
    }

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        builder.comment("Which effects of Apotheosis gems and affixes work on items in accessory slots.",
                "Attribute bonuses always work there, they come from Apothic Attributes. See the section attributes for the bugs this mod fixes there.")
                .translation(key("effects")).push("effects");
        DAMAGE_REDUCTION = builder.comment("Damage reduction, e.g. less fire damage from a Molten Breach gem in a ring.")
                .translation(key("damageReduction")).define("damageReduction", true);
        HIT_EFFECTS = builder.comment("Effects that trigger when the wearer hits something or gets hit, e.g. a gem that slows the target.",
                "Cooldowns work exactly like on armor.")
                .translation(key("hitEffects")).define("hitEffects", true);
        DAMAGE_PROTECTION = builder.comment("Protection points, the same points the Protection enchantment gives.",
                "No gem or affix of Apotheosis itself uses them, but add-ons can.")
                .translation(key("damageProtection")).define("damageProtection", true);
        builder.pop();
        builder.comment("Fixes for attribute bonuses on accessories that get lost or stay behind. They add no bonuses of their own and change no values.",
                "Both need a restart of the game or server.")
                .translation(key("attributes")).push("attributes");
        STACK_EQUAL_BONUSES = builder.comment("The same gem or affix bonus on two accessories of the same type (e.g. two rings) counts twice, like on two pieces of armor.",
                "Without this it counts once, and it is gone as soon as you take off one of the two.")
                .translation(key("stackEqualBonuses")).gameRestart().define("stackEqualBonuses", true);
        FIX_SIMULTANEOUS_CHANGES = builder.comment("Only with the mod Accessories: when several accessories change in the same tick (joining, respawning, emptying several slots at once),",
                "no bonus is missing and none stays behind.")
                .translation(key("fixSimultaneousChanges")).gameRestart().define("fixSimultaneousChanges", true);
        builder.pop();
        SPEC = builder.build();
    }

    private static String key(String name) {
        return ApothicAccessoriesFix.MODID + ".configuration." + name;
    }
}

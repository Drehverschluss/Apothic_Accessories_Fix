package com.drehverschluss.apothic_accessories_fix;

import dev.shadowsoffire.apotheosis.loot.LootCategory;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModList;

/**
 * Keeps the attribute bonuses of accessories from getting lost. Adds no bonuses and changes no values, only the ids of
 * bonuses that would replace each other, and how Accessories collects the bonuses of several slots.
 */
public final class AttributeFixes {
    private static final String CURIOS_COMPAT = "dev.shadowsoffire.apothic_attributes.compat.CuriosCompat";
    private static final String ATTRIBUTE_BUILDER = "io.wispforest.accessories.api.attributes.AccessoryAttributeBuilder";

    // Read once at startup: ids that change while an accessory is worn would leave its bonuses behind.
    private static volatile boolean stackEqualBonuses;
    private static volatile boolean fixSimultaneousChanges;

    private AttributeFixes() {
    }

    static void init() {
        stackEqualBonuses = Config.STACK_EQUAL_BONUSES.get();
        fixSimultaneousChanges = Config.FIX_SIMULTANEOUS_CHANGES.get();
        if (stackEqualBonuses && ModList.get().isLoaded("curios")) {
            check(CURIOS_COMPAT, "Apothic Attributes", "stackEqualBonuses");
        }
        if (fixSimultaneousChanges && ModList.get().isLoaded("accessories")) {
            check(ATTRIBUTE_BUILDER, "Accessories", "fixSimultaneousChanges");
        }
    }

    private static void check(String target, String mod, String option) {
        try {
            Class.forName(target, false, AttributeFixes.class.getClassLoader()); // applies the mixin if nothing has loaded the class yet
        } catch (ClassNotFoundException | LinkageError e) {
            ApothicAccessoriesFix.LOGGER.debug("Could not load {}", target, e);
        }
        if (!OptionalMixinPlugin.isApplied(target)) {
            ApothicAccessoriesFix.LOGGER.warn("'{}' has no effect: this version of {} is different from the one it was made for. Everything else works.", option, mod);
        }
    }

    /**
     * Apotheosis builds the id of a bonus from the slot group, so two rings get the same id and only one of them counts.
     * The first slot of a type keeps the id, because tooltips always ask for that slot and Apotheosis hides its own lines
     * there by id. Every further slot gets its own one. Bonuses that don't come from Apotheosis stay as they are.
     */
    public static AttributeModifier withSlotId(AttributeModifier modifier, String slotType, int index, ItemStack stack) {
        if (!stackEqualBonuses || index <= 0 || !modifier.id().getPath().contains("_modifier_")) {
            return modifier;
        }
        String group = LootCategory.forItem(stack).getSlots().id().toShortLanguageKey();
        if (!modifier.id().getPath().contains("_modifier_" + group + "_")) {
            return modifier;
        }
        return new AttributeModifier(modifier.id().withSuffix("/" + slotType.replace(':', '_') + "/" + index), modifier.amount(), modifier.operation());
    }

    public static boolean fixSimultaneousChanges() {
        return fixSimultaneousChanges;
    }

    /** Adds the bonuses (by id) of one attribute to the ones that are already there, instead of dropping all of them. */
    public static void merge(Map<Object, Map<Object, Object>> all, Object attribute, Map<?, ?> bonuses) {
        // always a map of our own: the one passed in belongs to another builder
        Map<Object, Object> merged = all.computeIfAbsent(attribute, key -> new HashMap<>());
        bonuses.forEach(merged::putIfAbsent);
    }
}

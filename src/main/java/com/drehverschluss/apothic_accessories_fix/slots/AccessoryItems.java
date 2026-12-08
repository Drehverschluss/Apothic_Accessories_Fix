package com.drehverschluss.apothic_accessories_fix.slots;

import com.drehverschluss.apothic_accessories_fix.ApothicAccessoriesFix;
import com.drehverschluss.apothic_accessories_fix.compat.curios.CuriosSource;
import dev.shadowsoffire.apotheosis.Apoth;
import dev.shadowsoffire.apotheosis.loot.LootCategory;
import dev.shadowsoffire.apothic_attributes.api.ALObjects;
import dev.shadowsoffire.apothic_attributes.modifiers.EntityEquipmentSlot;
import dev.shadowsoffire.apothic_attributes.modifiers.EquipmentSlotCompat;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModList;

/**
 * Finds the accessories whose gems and affixes count. The slots come from the equipment slot registry of Apothic
 * Attributes, where mods like Apothic Compats add the accessory slots.
 */
public final class AccessoryItems {
    private record Entry(String name, AccessorySource source) {
    }

    private static final List<Entry> SOURCES = new ArrayList<>();

    private AccessoryItems() {
    }

    /** Called once after all registries are filled. */
    public static void init() {
        boolean curios = ModList.get().isLoaded("curios");
        if (curios) {
            // Curios slots are read through the Curios API: CurioEquipmentSlot.getStacks (Apothic Attributes 2.11.0) reads
            // one slot too many and throws when Accessories is not installed.
            SOURCES.add(new Entry("curios", CuriosSource.create()));
        }
        for (EntityEquipmentSlot slot : ALObjects.BuiltInRegs.ENTITY_EQUIPMENT_SLOT) {
            Holder<EntityEquipmentSlot> holder = ALObjects.BuiltInRegs.ENTITY_EQUIPMENT_SLOT.wrapAsHolder(slot);
            // Apotheosis handles the vanilla slots itself
            if (EquipmentSlotCompat.toVanilla(holder) == null && !(curios && CuriosSource.isCurioSlot(slot))) {
                SOURCES.add(new Entry(holder.getRegisteredName(), (entity, out) -> {
                    for (ItemStack stack : slot.getStacks(entity)) {
                        if (counts(stack, holder)) {
                            out.accept(stack);
                        }
                    }
                }));
            }
        }
    }

    /** The accessories of the entity that count, each one once. The list is a copy, so effects may change the equipment. */
    public static List<ItemStack> get(LivingEntity entity) {
        List<ItemStack> items = null;
        for (int i = 0; i < SOURCES.size(); i++) {
            Entry entry = SOURCES.get(i);
            List<ItemStack> found = new ArrayList<>(0);
            try {
                entry.source.collect(entity, found::add);
            } catch (RuntimeException | LinkageError e) {
                SOURCES.remove(i--);
                ApothicAccessoriesFix.LOGGER.error("Could not read the accessory slots of {}. They are ignored until the next restart.", entry.name, e);
                continue;
            }
            for (ItemStack stack : found) {
                if (items == null) {
                    items = new ArrayList<>(4);
                }
                if (!contains(items, stack) && !contains(entity.getAllSlots(), stack)) {
                    items.add(stack);
                }
            }
        }
        return items == null ? List.of() : items;
    }

    /**
     * Whether gems and affixes of the stack count in the slot. Same rule as for attributes in Apothic Attributes
     * (CuriosCompat.stackAttrModifierCompat): the slot group of the loot category has to contain the slot.
     */
    public static boolean counts(ItemStack stack, Holder<EntityEquipmentSlot> slot) {
        return !stack.isEmpty() && (stack.has(Apoth.Components.SOCKETED_GEMS) || stack.has(Apoth.Components.AFFIXES))
                && LootCategory.forItem(stack).getSlots().test(slot);
    }

    private static boolean contains(Iterable<ItemStack> stacks, ItemStack stack) {
        for (ItemStack other : stacks) {
            if (other == stack) {
                return true;
            }
        }
        return false;
    }
}

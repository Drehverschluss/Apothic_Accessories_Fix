package com.drehverschluss.apothic_accessories_fix.compat.curios;

import com.drehverschluss.apothic_accessories_fix.slots.AccessoryItems;
import com.drehverschluss.apothic_accessories_fix.slots.AccessorySource;
import dev.shadowsoffire.apothic_attributes.api.ALObjects;
import dev.shadowsoffire.apothic_attributes.compat.CurioEquipmentSlot;
import dev.shadowsoffire.apothic_attributes.compat.CuriosCompat;
import dev.shadowsoffire.apothic_attributes.modifiers.EntityEquipmentSlot;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.type.capability.ICuriosItemHandler;
import top.theillusivec4.curios.api.type.inventory.ICurioStacksHandler;
import top.theillusivec4.curios.api.type.inventory.IDynamicStackHandler;

/**
 * Curios slots, and the slots of Accessories through its compatibility layer. Reads the functional slots only, never
 * the cosmetic ones. Only loaded when Curios is installed.
 */
public final class CuriosSource implements AccessorySource {
    private final Map<String, Holder<EntityEquipmentSlot>> slots = new LinkedHashMap<>();

    private CuriosSource() {
    }

    /** Covers every Curios type some mod has registered as an equipment slot of Apothic Attributes. */
    public static AccessorySource create() {
        CuriosSource source = new CuriosSource();
        for (EntityEquipmentSlot slot : ALObjects.BuiltInRegs.ENTITY_EQUIPMENT_SLOT) {
            if (slot instanceof CurioEquipmentSlot curio) {
                source.slots.computeIfAbsent(curio.curioType(), CuriosCompat::getSlotForCurio);
            }
        }
        return source;
    }

    public static boolean isCurioSlot(EntityEquipmentSlot slot) {
        return slot instanceof CurioEquipmentSlot;
    }

    @Override
    public void collect(LivingEntity entity, Consumer<ItemStack> out) {
        ICuriosItemHandler inventory = slots.isEmpty() ? null : CuriosApi.getCuriosInventory(entity).orElse(null);
        if (inventory == null) {
            return; // nearly every mob
        }
        Map<String, ICurioStacksHandler> curios = inventory.getCurios();
        for (Map.Entry<String, Holder<EntityEquipmentSlot>> slot : slots.entrySet()) {
            ICurioStacksHandler handler = curios.get(slot.getKey());
            if (handler == null) {
                continue;
            }
            IDynamicStackHandler stacks = handler.getStacks();
            for (int i = 0; i < stacks.getSlots(); i++) {
                ItemStack stack = stacks.getStackInSlot(i);
                if (AccessoryItems.counts(stack, slot.getValue())) {
                    out.accept(stack);
                }
            }
        }
    }
}

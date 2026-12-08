package com.drehverschluss.apothic_accessories_fix.slots;

import java.util.function.Consumer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

/** Passes on the accessories an entity wears, only in slots where Apothic Attributes would also apply their attributes. */
@FunctionalInterface
public interface AccessorySource {
    void collect(LivingEntity entity, Consumer<ItemStack> out);
}

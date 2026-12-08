package com.drehverschluss.apothic_accessories_fix.mixin.optional;

import com.drehverschluss.apothic_accessories_fix.AttributeFixes;
import com.llamalad7.mixinextras.sugar.Local;
import dev.shadowsoffire.apothic_attributes.compat.CuriosCompat;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.event.CurioAttributeModifierEvent;

/**
 * Equal bonuses in two slots of the same type. A listener on the event can't do this: with the compatibility layer of
 * Accessories, bonuses that were added by another listener are not visible in the event.
 */
@Mixin(value = CuriosCompat.class, remap = false)
public abstract class CuriosCompatMixin {
    @ModifyArg(method = "stackAttrModifierCompat", require = 0, at = @At(value = "INVOKE",
            target = "Ltop/theillusivec4/curios/api/event/CurioAttributeModifierEvent;addModifier(Lnet/minecraft/core/Holder;Lnet/minecraft/world/entity/ai/attributes/AttributeModifier;)Z"))
    private static AttributeModifier apothic_accessories_fix$slotId(AttributeModifier modifier, @Local(argsOnly = true) CurioAttributeModifierEvent event) {
        SlotContext slot = event.getSlotContext();
        return AttributeFixes.withSlotId(modifier, slot.identifier(), slot.index(), event.getItemStack());
    }
}

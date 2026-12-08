package com.drehverschluss.apothic_accessories_fix.mixin.optional;

import com.drehverschluss.apothic_accessories_fix.AttributeFixes;
import java.util.Map;
import java.util.function.BiConsumer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * When several slots change in the same tick, Accessories (1.1.0-beta.54) only keeps the bonuses of the first slot for each
 * attribute, both when adding and when removing them. Targets the class by name, so Accessories is not needed to compile,
 * and the mixin is skipped without it.
 */
@Pseudo
@Mixin(targets = "io.wispforest.accessories.api.attributes.AccessoryAttributeBuilder", remap = false)
public abstract class AccessoryAttributeBuilderMixin {
    /** Attribute, then id of the bonus. */
    @Shadow
    @Final
    private Map<Object, Map<Object, Object>> exclusiveAttributes;

    @ModifyArg(method = "addFrom", require = 0, at = @At(value = "INVOKE", target = "Ljava/util/Map;forEach(Ljava/util/function/BiConsumer;)V"))
    private BiConsumer<Object, Map<?, ?>> apothic_accessories_fix$merge(BiConsumer<Object, Map<?, ?>> original) {
        return AttributeFixes.fixSimultaneousChanges() ? (attribute, bonuses) -> AttributeFixes.merge(exclusiveAttributes, attribute, bonuses) : original;
    }
}

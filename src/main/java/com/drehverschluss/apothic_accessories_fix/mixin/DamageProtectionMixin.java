package com.drehverschluss.apothic_accessories_fix.mixin;

import com.drehverschluss.apothic_accessories_fix.AccessoryEffects;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Protection points. Has to run before the mixin of Apotheosis (default priority 1000): that one always sets the return
 * value, which ends the method, so nothing after it would run. It adds its points to the value returned here.
 */
@Mixin(value = EnchantmentHelper.class, priority = 900)
public abstract class DamageProtectionMixin {
    @ModifyReturnValue(method = "getDamageProtection(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/damagesource/DamageSource;)F",
            at = @At("RETURN"))
    private static float apothic_accessories_fix$addProtection(float points, ServerLevel level, LivingEntity entity, DamageSource source) {
        return points + AccessoryEffects.protection(entity, source);
    }
}

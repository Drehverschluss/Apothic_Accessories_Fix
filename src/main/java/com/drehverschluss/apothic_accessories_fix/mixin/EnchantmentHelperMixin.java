package com.drehverschluss.apothic_accessories_fix.mixin;

import com.drehverschluss.apothic_accessories_fix.AccessoryEffects;
import javax.annotation.Nullable;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Hit effects, at the same place as Apotheosis. The priority makes this run after its mixin (default priority 1000). */
@Mixin(value = EnchantmentHelper.class, priority = 1100)
public abstract class EnchantmentHelperMixin {
    @Inject(method = "doPostAttackEffectsWithItemSource(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/damagesource/DamageSource;Lnet/minecraft/world/item/ItemStack;)V",
            at = @At("TAIL"))
    private static void apothic_accessories_fix$doPostAttackEffects(ServerLevel level, Entity target, DamageSource source, @Nullable ItemStack itemSource,
            CallbackInfo ci) {
        AccessoryEffects.postAttack(target, source);
    }
}

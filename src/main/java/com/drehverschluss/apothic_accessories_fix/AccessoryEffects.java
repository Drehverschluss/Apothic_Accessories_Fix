package com.drehverschluss.apothic_accessories_fix;

import com.drehverschluss.apothic_accessories_fix.slots.AccessoryItems;
import dev.shadowsoffire.apotheosis.affix.AffixHelper;
import dev.shadowsoffire.apotheosis.affix.AffixInstance;
import dev.shadowsoffire.apotheosis.socket.SocketHelper;
import java.util.List;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

/** Makes the same gem and affix calls for accessories that Apotheosis makes for hands and armor. */
public final class AccessoryEffects {
    private AccessoryEffects() {
    }

    /** Like AdventureEvents.onDamage in Apotheosis. */
    static void onIncomingDamage(LivingIncomingDamageEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide() || !Config.DAMAGE_REDUCTION.get()) {
            return;
        }
        List<ItemStack> items = AccessoryItems.get(entity);
        if (items.isEmpty()) {
            return;
        }
        DamageSource source = event.getSource();
        float amount = event.getAmount();
        for (ItemStack stack : items) {
            amount = SocketHelper.getGems(stack).onHurt(source, entity, amount);
            for (AffixInstance affix : AffixHelper.getAffixes(stack).values()) {
                amount = affix.onHurt(source, entity, amount);
            }
        }
        event.setAmount(amount);
    }

    /** Like apoth_doPostAttackEffectsWithItemSource in Apotheosis' EnchantmentHelperMixin. */
    public static void postAttack(Entity target, DamageSource source) {
        if (!Config.HIT_EFFECTS.get()) {
            return;
        }
        if (source.getEntity() instanceof LivingEntity attacker) {
            for (ItemStack stack : AccessoryItems.get(attacker)) {
                SocketHelper.getGems(stack).doPostAttack(attacker, target); // resets invulnerableTime itself
                for (AffixInstance affix : AffixHelper.getAffixes(stack).values()) {
                    int old = target.invulnerableTime;
                    target.invulnerableTime = 0;
                    affix.doPostAttack(attacker, target);
                    target.invulnerableTime = old;
                }
            }
        }
        if (target instanceof LivingEntity victim) {
            for (ItemStack stack : AccessoryItems.get(victim)) {
                SocketHelper.getGems(stack).doPostHurt(victim, source);
                for (AffixInstance affix : AffixHelper.getAffixes(stack).values()) {
                    affix.doPostHurt(victim, source);
                }
            }
        }
    }

    /** Like apoth_getDamageProtection in Apotheosis' EnchantmentHelperMixin; returns the points to add. */
    public static float protection(LivingEntity entity, DamageSource source) {
        float points = 0;
        if (Config.DAMAGE_PROTECTION.get()) {
            for (ItemStack stack : AccessoryItems.get(entity)) {
                points += SocketHelper.getGems(stack).getDamageProtection(source);
                for (AffixInstance affix : AffixHelper.getAffixes(stack).values()) {
                    points += affix.getDamageProtection(source);
                }
            }
        }
        return points;
    }
}

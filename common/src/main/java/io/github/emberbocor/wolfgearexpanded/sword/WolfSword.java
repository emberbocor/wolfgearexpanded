package io.github.emberbocor.wolfgearexpanded.sword;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

/**
 * The sword a tame wolf holds in its main hand. Vanilla 1.21.11 Mob#doHurtTarget already adds its attack damage,
 * enchantment damage, knockback and post attack effects (Fire Aspect) and calls ItemStack#hurtEnemy; this adds the
 * Sweeping Edge sweep and the durability cost (ItemStack#postHurtEnemy) of Player#attack.
 */
public final class WolfSword {
    private WolfSword() {
    }

    public static boolean isSword(ItemStack stack) {
        return stack.is(ItemTags.SWORDS);
    }

    /** Called after a successful Mob#doHurtTarget of a wolf. */
    public static void afterHit(ServerLevel level, Wolf wolf, Entity target) {
        ItemStack weapon = wolf.getMainHandItem();
        if (!isSword(weapon)) {
            return;
        }
        sweep(level, wolf, target, weapon);
        // As Player#itemAttackInteraction: ItemStack#hurtEnemy (already called by Mob#doHurtTarget) is true for a weapon.
        if (target instanceof LivingEntity living && weapon.has(DataComponents.WEAPON)) {
            weapon.postHurtEnemy(living, wolf);
            if (weapon.isEmpty()) {
                wolf.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
            }
        }
    }

    /** As Player#doSweepAttack, at full attack strength, only with a sweeping damage ratio from the sword. */
    private static void sweep(ServerLevel level, Wolf wolf, Entity target, ItemStack weapon) {
        float ratio = sweepingDamageRatio(weapon);
        if (ratio <= 0.0F) {
            return;
        }
        level.playSound(null, wolf.getX(), wolf.getY(), wolf.getZ(), SoundEvents.PLAYER_ATTACK_SWEEP, wolf.getSoundSource(), 1.0F, 1.0F);
        float sweepDamage = 1.0F + ratio * (float) wolf.getAttributeValue(Attributes.ATTACK_DAMAGE);
        DamageSource source = weapon.getDamageSource(wolf, () -> wolf.damageSources().mobAttack(wolf));
        float yaw = wolf.getYRot() * Mth.DEG_TO_RAD;
        for (LivingEntity other : level.getEntitiesOfClass(LivingEntity.class, target.getBoundingBox().inflate(1.0, 0.25, 1.0))) {
            if (other != wolf && other != target && !wolf.isAlliedTo(other) && wolf.distanceToSqr(other) < 9.0 && canBeSwept(other)) {
                float damage = EnchantmentHelper.modifyDamage(level, weapon, other, source, sweepDamage);
                if (other.hurtServer(level, source, damage)) {
                    other.knockback(0.4F, Mth.sin(yaw), -Mth.cos(yaw));
                    EnchantmentHelper.doPostAttackEffects(level, other, source);
                }
            }
        }
        double dx = -Mth.sin(yaw);
        double dz = Mth.cos(yaw);
        level.sendParticles(ParticleTypes.SWEEP_ATTACK, wolf.getX() + dx, wolf.getY(0.5), wolf.getZ() + dz, 0, dx, 0.0, dz, 0.0);
    }

    /** Never swept: players, tamed animals of anyone, villagers and armor stands. */
    private static boolean canBeSwept(LivingEntity entity) {
        return !(entity instanceof Player) && !(entity instanceof OwnableEntity ownable && ownable.getOwnerReference() != null)
                && !(entity instanceof AbstractVillager) && !(entity instanceof ArmorStand);
    }

    /**
     * The value the player attribute sweeping_damage_ratio (base 0) would have from the sword's enchantments, e.g.
     * Sweeping Edge level / (level + 1). Read from the enchantment data, so wolves get no new attribute.
     */
    private static float sweepingDamageRatio(ItemStack weapon) {
        // As AttributeInstance#calculateValue: added values, then base multipliers, then total multipliers.
        double[] parts = {0.0, 0.0, 1.0};
        EnchantmentHelper.forEachModifier(weapon, EquipmentSlot.MAINHAND, (attribute, modifier) -> {
            if (attribute.value() == Attributes.SWEEPING_DAMAGE_RATIO.value()) {
                switch (modifier.operation()) {
                    case ADD_VALUE -> parts[0] += modifier.amount();
                    case ADD_MULTIPLIED_BASE -> parts[1] += modifier.amount();
                    case ADD_MULTIPLIED_TOTAL -> parts[2] *= 1.0 + modifier.amount();
                }
            }
        });
        double value = (parts[0] + parts[0] * parts[1]) * parts[2];
        return (float) Attributes.SWEEPING_DAMAGE_RATIO.value().sanitizeValue(value);
    }
}

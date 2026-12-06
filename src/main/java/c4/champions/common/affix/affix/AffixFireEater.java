package c4.champions.common.affix.affix;

import c4.champions.common.affix.Affix;
import c4.champions.common.affix.AffixCategory;
import c4.champions.common.champion.Champion;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

public class AffixFireEater extends Affix {

    private static final float HEAL_RATIO = 0.02F;

    private static final int IGNITE_SECONDS = 3;

    public AffixFireEater() {
        super("fire_eater", AffixCategory.DEFENSE);
    }

    @Override
    public float onHurt(EntityLiving entity, Champion cap, DamageSource source, float amount, float newAmount,
                        LivingHurtEvent evt) {
        if (source.isFireDamage() ) {
            entity.heal(entity.getMaxHealth() * HEAL_RATIO);
        }
        return newAmount;
    }

    @Override
    public void onAttack(EntityLiving entity, Champion cap, EntityLivingBase target,
                         DamageSource source, float amount, LivingAttackEvent evt) {
        target.setFire(IGNITE_SECONDS);
    }
}
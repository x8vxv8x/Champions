package c4.champions.common.affix.affix;

import c4.champions.common.affix.Affix;
import c4.champions.common.affix.AffixCategory;
import c4.champions.common.champion.Champion;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.DamageSource;
import net.minecraftforge.event.entity.living.LivingDamageEvent;

public class AffixComposure extends Affix {

    public AffixComposure() {
        super("composure", AffixCategory.DEFENSE);
    }

    @Override
    public float onDamaged(EntityLiving entity, Champion cap, DamageSource source, float amount, float current, LivingDamageEvent event) {
        return entity.getActivePotionEffects().stream().anyMatch(effect -> effect.getPotion().isBadEffect())
                ? current * 0.7F : current;
    }
}

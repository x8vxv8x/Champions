package c4.champions.common.affix.affix;

import c4.champions.common.affix.Affix;
import c4.champions.common.affix.AffixCategory;
import c4.champions.common.affix.AffixGroup;
import c4.champions.common.champion.Champion;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraftforge.event.entity.living.LivingDamageEvent;

public class AffixWhiteShield extends Affix {

    public AffixWhiteShield() {
        super("white_shield", AffixCategory.DEFENSE);
    }

    @Override
    public AffixGroup getExclusiveGroup() {
        return AffixGroup.SHIELD;
    }

    @Override
    public float onDamaged(EntityLiving entity, Champion cap, DamageSource source, float amount, float current, LivingDamageEvent event) {
        return !(source.getTrueSource() instanceof EntityPlayer)
                ? current * 0.1F : current;
    }
}

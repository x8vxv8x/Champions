package c4.champions.common.affix.affix;

import c4.champions.common.affix.Affix;
import c4.champions.common.affix.AffixCategory;
import c4.champions.common.affix.AffixGroup;
import c4.champions.common.champion.Champion;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraftforge.event.entity.living.LivingAttackEvent;

public class AffixAverse extends Affix {

    public AffixAverse() {
        super("averse", AffixCategory.DEFENSE);
    }

    @Override
    public AffixGroup getExclusiveGroup() {
        return AffixGroup.PLAYER_DISTANCE;
    }

    @Override
    public void onAttacked(EntityLiving entity, Champion cap, DamageSource source, float amount, LivingAttackEvent event) {
        Entity attacker = source.getTrueSource();
        if (attacker instanceof EntityPlayer && entity.getDistanceSq(attacker) <= 16) {
            event.setCanceled(true);
        }
    }
}

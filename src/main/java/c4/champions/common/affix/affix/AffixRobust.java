package c4.champions.common.affix.affix;

import c4.champions.common.affix.Affix;
import c4.champions.common.affix.AffixCategory;
import c4.champions.common.champion.Champion;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.SharedMonsterAttributes;

public class AffixRobust extends Affix {

    public AffixRobust() {
        super("robust", AffixCategory.DEFENSE);
    }

    @Override
    public void onInitialSpawn(EntityLiving entity, Champion cap) {
        AffixAttributes.add(entity, getIdentifier(), SharedMonsterAttributes.MAX_HEALTH, 1);
    }

    @Override
    public void onRemoved(EntityLiving entity, Champion cap) {
        AffixAttributes.remove(entity, getIdentifier(), SharedMonsterAttributes.MAX_HEALTH);
    }
}

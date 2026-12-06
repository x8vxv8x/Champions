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
        AffixAttributes.boost(entity, getIdentifier(), SharedMonsterAttributes.MAX_HEALTH, 1);
    }
}

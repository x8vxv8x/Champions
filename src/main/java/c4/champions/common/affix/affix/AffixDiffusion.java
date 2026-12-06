package c4.champions.common.affix.affix;

import c4.champions.common.affix.Affix;
import c4.champions.common.affix.AffixCategory;
import c4.champions.common.champion.Champion;
import c4.champions.common.champion.ChampionCapability;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.IMob;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;

public class AffixDiffusion extends Affix {

    public AffixDiffusion() {
        super("diffusion", AffixCategory.CC);
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void diffuse(LivingDeathEvent event) {
        if (event.getEntity().world.isRemote) return;
        Champion champion = ChampionCapability.get(event.getEntity());
        if (champion == null || !champion.hasAffix(getIdentifier())) return;
        EntityLiving entity = (EntityLiving)event.getEntity();
        for (EntityLiving target : entity.world.getEntitiesWithinAABB(EntityLiving.class, entity.getEntityBoundingBox().grow(8),
                mob -> mob instanceof IMob && mob != entity && mob.isEntityAlive() && entity.getDistanceSq(mob) <= 64)) {
            AffixAttributes.boost(target, getIdentifier(), SharedMonsterAttributes.MOVEMENT_SPEED, 0.05);
            AffixAttributes.boost(target, getIdentifier(), SharedMonsterAttributes.ATTACK_DAMAGE, 0.05);
            AffixAttributes.boost(target, getIdentifier(), SharedMonsterAttributes.MAX_HEALTH, 0.05);
        }
    }
}

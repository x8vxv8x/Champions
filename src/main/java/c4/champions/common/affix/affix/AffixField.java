package c4.champions.common.affix.affix;

import c4.champions.common.affix.Affix;
import c4.champions.common.affix.AffixCategory;
import c4.champions.common.affix.AffixGroup;
import c4.champions.common.champion.Champion;
import c4.champions.common.champion.ChampionCapability;
import java.util.ArrayList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.living.PotionEvent;

public class AffixField extends Affix {

    public AffixField() {
        super("field", AffixCategory.DEFENSE);
        MinecraftForge.EVENT_BUS.register(this);
    }

    @Override
    public AffixGroup getExclusiveGroup() {
        return AffixGroup.SHIELD;
    }

    @Override
    public void onInitialSpawn(EntityLiving entity, Champion cap) { onSpawn(entity, cap); }

    @Override
    public void onSpawn(EntityLiving entity, Champion cap) {
        if (!entity.world.isRemote) {
            for (PotionEffect effect : new ArrayList<>(entity.getActivePotionEffects())) {
                if (effect.getPotion().isBadEffect()) entity.removePotionEffect(effect.getPotion());
            }
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onPotionApplicable(PotionEvent.PotionApplicableEvent event) {
        if (!event.getPotionEffect().getPotion().isBadEffect()) return;
        Champion champion = ChampionCapability.get(event.getEntity());
        if (champion != null && champion.hasAffix(getIdentifier())) event.setResult(Event.Result.DENY);
    }
}

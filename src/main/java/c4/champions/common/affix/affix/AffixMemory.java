package c4.champions.common.affix.affix;

import c4.champions.common.affix.Affix;
import c4.champions.common.affix.AffixCategory;
import c4.champions.common.affix.AffixState;
import c4.champions.common.champion.Champion;
import c4.champions.common.champion.ChampionCapability;
import net.minecraft.entity.EntityLiving;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;

public class AffixMemory extends Affix {

    public AffixMemory() {
        super("memory", AffixCategory.DEFENSE);
        MinecraftForge.EVENT_BUS.register(this);
    }

    @Override
    public AffixState createState() { return new Memory(); }
    @Override
    public void onAttacked(EntityLiving entity, Champion cap, DamageSource source, float amount, LivingAttackEvent event) {
        if (source.getDamageType().equals(cap.<Memory>getState(this).type)) event.setCanceled(true);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void afterDamage(LivingDamageEvent event) {
        if (event.getEntity().world.isRemote || event.getAmount() <= 0) return;
        Champion champion = ChampionCapability.get(event.getEntity());
        if (champion == null) return;
        Memory memory = champion.getState(this);
        if (memory != null && memory.type.isEmpty()) {
            memory.type = event.getSource().getDamageType();
            champion.markDirty(this);
        }
    }

    static final class Memory implements AffixState {
        String type = "";
        public void read(NBTTagCompound tag) { type = tag.getString("type"); }
        public void write(NBTTagCompound tag) { tag.setString("type", type); }
    }
}

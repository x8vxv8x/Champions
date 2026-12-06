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
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;

public class AffixFrequency extends Affix {

    public AffixFrequency() {
        super("frequency", AffixCategory.DEFENSE);
        MinecraftForge.EVENT_BUS.register(this);
    }

    @Override
    public AffixState createState() { return new Frequency(); }
    @Override
    public float onDamaged(EntityLiving entity, Champion cap, DamageSource source, float amount, float current, LivingDamageEvent event) {
        return current * (100 - 9 * cap.<Frequency>getState(this).layers(entity.world.getTotalWorldTime())) / 100;
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void afterDamage(LivingDamageEvent event) {
        if (event.getEntity().world.isRemote || event.getAmount() <= 0) return;
        Champion champion = ChampionCapability.get(event.getEntity());
        if (champion == null) return;
        Frequency frequency = champion.getState(this);
        if (frequency != null) frequency.hit(event.getEntity().world.getTotalWorldTime());
    }

    static final class Frequency implements AffixState {
        int count;
        long start;
        int layers(long now) { return (int)Math.max(0L, count - Math.max(0L, now - start) / 20); }
        void hit(long now) {
            int remaining = layers(now);
            start = remaining == 0 ? now : now - Math.max(0L, now - start) % 20;
            count = Math.min(11, remaining + 1);
        }
        public void read(NBTTagCompound tag) { count = tag.getInteger("count"); start = tag.getLong("start"); }
        public void write(NBTTagCompound tag) { tag.setInteger("count", count); tag.setLong("start", start); }
    }
}

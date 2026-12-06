package c4.champions.common.affix.affix;

import c4.champions.common.affix.Affix;
import c4.champions.common.affix.AffixCategory;
import c4.champions.common.affix.AffixState;
import c4.champions.common.champion.Champion;
import net.minecraft.entity.EntityLiving;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraftforge.event.entity.living.LivingDamageEvent;

public class AffixFrequency extends Affix {

    public AffixFrequency() {
        super("frequency", AffixCategory.DEFENSE);
    }

    @Override
    public AffixState createState() { return new Frequency(); }
    @Override
    public float onDamaged(EntityLiving entity, Champion cap, DamageSource source, float amount, float current, LivingDamageEvent event) {
        return current * (100 - 9 * cap.<Frequency>getState(this).layers(entity.world.getTotalWorldTime())) / 100;
    }

    @Override
    public void afterDamageCalculated(EntityLiving entity, Champion champion, DamageSource source, float amount) {
        Frequency frequency = champion.getState(this);
        if (frequency != null) frequency.hit(entity.world.getTotalWorldTime());
    }

    static final class Frequency implements AffixState {
        int count;
        long start;
        int layers(long now) { return (int)Math.max(0L, count - (Math.max(0L, now - start) / 20) * 2); }
        void hit(long now) {
            int remaining = layers(now);
            start = remaining == 0 ? now : now - Math.max(0L, now - start) % 20;
            count = Math.min(11, remaining + 1);
        }
        public void read(NBTTagCompound tag) { count = tag.getInteger("count"); start = tag.getLong("start"); }
        public void write(NBTTagCompound tag) { tag.setInteger("count", count); tag.setLong("start", start); }
    }
}

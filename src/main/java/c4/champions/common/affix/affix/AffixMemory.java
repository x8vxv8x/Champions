package c4.champions.common.affix.affix;

import c4.champions.common.affix.Affix;
import c4.champions.common.affix.AffixCategory;
import c4.champions.common.affix.AffixState;
import c4.champions.common.champion.Champion;
import net.minecraft.entity.EntityLiving;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraftforge.event.entity.living.LivingAttackEvent;

public class AffixMemory extends Affix {

    public AffixMemory() {
        super("memory", AffixCategory.DEFENSE);
    }

    @Override
    public AffixState createState() { return new Memory(); }
    @Override
    public void onAttacked(EntityLiving entity, Champion cap, DamageSource source, float amount, LivingAttackEvent event) {
        if (source.getDamageType().equals(cap.<Memory>getState(this).type)) event.setCanceled(true);
    }

    @Override
    public void afterDamageCalculated(EntityLiving entity, Champion champion, DamageSource source, float amount) {
        Memory memory = champion.getState(this);
        if (memory != null && memory.type.isEmpty()) {
            memory.type = source.getDamageType();
            champion.markDirty(this);
        }
    }

    static final class Memory implements AffixState {
        String type = "";
        public void read(NBTTagCompound tag) { type = tag.getString("type"); }
        public void write(NBTTagCompound tag) { tag.setString("type", type); }
    }
}

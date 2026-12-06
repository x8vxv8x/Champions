package c4.champions.common.affix.affix;

import java.nio.charset.StandardCharsets;
import java.util.UUID;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.IAttributeInstance;

final class AffixAttributes {
    static void boost(EntityLiving entity, String id, IAttribute attribute, double amount) {
        IAttributeInstance instance = entity.getEntityAttribute(attribute);
        UUID uuid = UUID.nameUUIDFromBytes(("champions:" + id + ":" + attribute.getName()).getBytes(StandardCharsets.UTF_8));
        if (entity.world.isRemote || instance == null || instance.getModifier(uuid) != null) return;
        float ratio = entity.getHealth() / entity.getMaxHealth();
        instance.applyModifier(new AttributeModifier(uuid, id, amount, 2));
        if (attribute == SharedMonsterAttributes.MAX_HEALTH) entity.setHealth(entity.getMaxHealth() * ratio);
    }
}

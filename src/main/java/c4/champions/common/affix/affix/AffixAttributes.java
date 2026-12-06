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
        float ratio = entity.getHealth() / entity.getMaxHealth();
        if (add(entity, id, attribute, amount) && attribute == SharedMonsterAttributes.MAX_HEALTH) {
            entity.setHealth(entity.getMaxHealth() * ratio);
        }
    }

    private static UUID modifierId(String id, IAttribute attribute) {
        return UUID.nameUUIDFromBytes(("champions:" + id + ":" + attribute.getName()).getBytes(StandardCharsets.UTF_8));
    }

    static boolean add(EntityLiving entity, String id, IAttribute attribute, double amount) {
        IAttributeInstance instance = entity.getEntityAttribute(attribute);
        UUID uuid = modifierId(id, attribute);
        if (entity.world.isRemote || instance == null || instance.getModifier(uuid) != null) return false;
        instance.applyModifier(new AttributeModifier(uuid, id, amount, 2));
        return true;
    }

    static void remove(EntityLiving entity, String id, IAttribute attribute) {
        IAttributeInstance instance = entity.getEntityAttribute(attribute);
        if (entity.world.isRemote || instance == null) return;
        AttributeModifier modifier = instance.getModifier(modifierId(id, attribute));
        if (modifier != null) instance.removeModifier(modifier);
    }
}

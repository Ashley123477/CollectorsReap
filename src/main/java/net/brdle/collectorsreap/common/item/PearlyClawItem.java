package net.brdle.collectorsreap.common.item;
import net.brdle.collectorsreap.Util;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
public class PearlyClawItem extends Item {
 public PearlyClawItem(Properties properties) {
  super(properties.attributes(ItemAttributeModifiers.builder().add(Attributes.BLOCK_INTERACTION_RANGE,
   new AttributeModifier(Util.cr("pearly_claw_reach"), 2D, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.HAND).build()));
 }
 @Override public boolean isFoil(ItemStack stack) { return true; }
}

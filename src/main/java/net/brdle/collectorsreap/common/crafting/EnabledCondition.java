package net.brdle.collectorsreap.common.crafting;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.brdle.collectorsreap.common.config.CRConfig;
import net.neoforged.neoforge.common.conditions.ICondition;
public record EnabledCondition(String value) implements ICondition {
 public static final MapCodec<EnabledCondition> CODEC = Codec.STRING.fieldOf("value").xmap(EnabledCondition::new, EnabledCondition::value);
 @Override public boolean test(IContext context) { return CRConfig.verify(value); }
 @Override public MapCodec<? extends ICondition> codec() { return CODEC; }
}

package io.github.emberbocor.wolfgearexpanded.enchant;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.Holder;
import net.minecraft.world.item.enchantment.Enchantment;

/** Added to {@link Enchantment} by a mixin: the registry holder the enchantment is bound to, for its tags. */
public interface BoundEnchantment {
    @Nullable
    Holder<Enchantment> wolfgearexpanded$holder();

    void wolfgearexpanded$setHolder(Holder<Enchantment> holder);
}

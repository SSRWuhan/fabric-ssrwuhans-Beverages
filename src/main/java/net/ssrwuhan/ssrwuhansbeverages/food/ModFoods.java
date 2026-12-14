package net.ssrwuhan.ssrwuhansbeverages.food;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class ModFoods {

    public static final FoodProperties MANGO_SMOOTHIE = new FoodProperties.Builder().nutrition(1).saturationModifier(0.5f).build();

    public static final Consumable MANGO_SMOOTHIE_CONSUMABLE = Consumables.defaultDrink().consumeSeconds(1.5f)
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 500), 0.25f)).sound(SoundEvents.HONEY_DRINK).build();
}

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
import net.minecraft.world.item.consume_effects.ClearAllStatusEffectsConsumeEffect;

public class ModFoods {

    public static final FoodProperties MANGO_SMOOTHIE = new FoodProperties.Builder().nutrition(1).saturationModifier(0.5f).build();
    public static final FoodProperties APPLE_SMOOTHIE = new FoodProperties.Builder().nutrition(1).saturationModifier(0.5f).build();
    public static final FoodProperties APPLE_JUICE = new FoodProperties.Builder().nutrition(1).saturationModifier(0.5f).build();
    public static final FoodProperties WATERMELON_JUICE = new FoodProperties.Builder().nutrition(1).saturationModifier(0.5f).build();
    public static final FoodProperties WATERMELON_SMOOTHIE = new FoodProperties.Builder().nutrition(1).saturationModifier(0.5f).build();
    public static final FoodProperties PUMPKIN_SMOOTHIE = new FoodProperties.Builder().nutrition(1).saturationModifier(0.5f).build();
    public static final FoodProperties CHOCOLATE_MILK = new FoodProperties.Builder().nutrition(1).saturationModifier(0.5f).build();
    public static final FoodProperties COFFEE = new FoodProperties.Builder().nutrition(1).saturationModifier(0.5f).build();



    public static final Consumable MANGO_SMOOTHIE_CONSUMABLE = Consumables.defaultDrink().consumeSeconds(1.5f)
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SPEED, 500), 0.25f))
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.STRENGTH, 500), 0.25f))
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 500), 0.25f)).sound(SoundEvents.HONEY_DRINK).build();

    public static final Consumable APPLE_SMOOTHIE_CONSUMABLE = Consumables.defaultDrink().consumeSeconds(1.4f)
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.STRENGTH, 500), 0.25f))
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 500), 0.25f))
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 500), 0.25f)).sound(SoundEvents.HONEY_DRINK).build();

    public static final Consumable APPLE_JUICE_CONSUMABLE = Consumables.defaultDrink().consumeSeconds(1.5f)
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 500), 0.25f))
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.STRENGTH, 500), 0.25f))
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SPEED, 500), 0.25f)).sound(SoundEvents.HONEY_DRINK).build();

    public static final Consumable WATERMELON_JUICE_CONSUMABLE = Consumables.defaultDrink().consumeSeconds(1.4f)
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SPEED, 500), 0.25f))
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 500), 0.25f)).sound(SoundEvents.HONEY_DRINK).build();

    public static final Consumable WATERMELON_SMOOTHIE_CONSUMABLE = Consumables.defaultDrink().consumeSeconds(1.5f)
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SPEED, 500), 0.25f))
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HASTE, 500), 0.25f))
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 500), 0.25f)).sound(SoundEvents.HONEY_DRINK).build();

    public static final Consumable PUMPKIN_SMOOTHIE_CONSUMABLE = Consumables.defaultDrink().consumeSeconds(1.5f)
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 500), 0.25f))
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.RESISTANCE, 500), 0.25f)).sound(SoundEvents.HONEY_DRINK).build();

    public static final Consumable CHOCOLATE_MILK_CONSUMABLE = Consumables.defaultDrink().consumeSeconds(1.5f)
        .onConsume(ClearAllStatusEffectsConsumeEffect.INSTANCE)
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 500), 0.25f)).sound(SoundEvents.HONEY_DRINK).build();

    public static final Consumable COFFEE_CONSUMABLE = Consumables.defaultDrink().consumeSeconds(1.5f)
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 1000), 0.5f))
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SPEED, 1000), 0.75f))
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HASTE, 1000), 0.5f))
        .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 9000), 1.0f)).sound(SoundEvents.HONEY_DRINK).build();

}

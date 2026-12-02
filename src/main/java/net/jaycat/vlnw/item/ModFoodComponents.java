package net.jaycat.vlnw.item;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class ModFoodComponents {

    public static final FoodComponent PIZZA_SLICE = new FoodComponent.Builder().nutrition(9).saturationModifier(0.55f)
            .statusEffect(new StatusEffectInstance(StatusEffects.STRENGTH,  1200, 1), 0.20f ).build();
// there are 20 ticks per second
}

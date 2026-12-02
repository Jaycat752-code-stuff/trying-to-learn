package net.jaycat.vlnw.item.custom;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class ModDrinkComponents {

    public static final FoodComponent ROOT_BEER_DRINK = new FoodComponent.Builder().nutrition(0).saturationModifier(2.5f)
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED,  1200, 0), 0.20f )
              .statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION,  1200, 0), 0.20f )
            .statusEffect(new StatusEffectInstance(StatusEffects.HEALTH_BOOST,  1200, 2), 0.20f ).build();

}

// there are 20 ticks per second

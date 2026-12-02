package net.jaycat.vlnw.component;

import net.jaycat.vlnw.VLNW;
import net.minecraft.component.ComponentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

import java.util.function.UnaryOperator;

public class ModDataComponentTypes {
public static final ComponentType<BlockPos> COORDINATES = register("coordinates", builder -> builder.codec(BlockPos.CODEC));


    private static  <T>ComponentType<T> register(String name, UnaryOperator<ComponentType.Builder<T>> builderOperator){

        return Registry.register(Registries.DATA_COMPONENT_TYPE, Identifier.of(VLNW.MOD_ID, name),
                builderOperator.apply(ComponentType.builder()).build());
    }

    public static void registerDataComponentTypes(){

        VLNW.LOGGER.info("Registering Data Component for " + VLNW.MOD_ID);
    }
}

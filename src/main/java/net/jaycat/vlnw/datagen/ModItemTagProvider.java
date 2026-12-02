package net.jaycat.vlnw.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.jaycat.vlnw.item.ModItems;
import net.jaycat.vlnw.util.ModTags;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
getOrCreateTagBuilder(ModTags.Items.TRANSFORMABLE_ITEMS)
            .add(ModItems.COFFEE_BEANS);

getOrCreateTagBuilder(ItemTags.SWORDS)
        .add(ModItems.VEGGIE_DIAMOND_SWORD);

        getOrCreateTagBuilder(ItemTags.AXES)
                .add(ModItems.VEGGIE_DIAMOND_AXE);

        getOrCreateTagBuilder(ItemTags.PICKAXES)
                .add(ModItems.VEGGIE_DIAMOND_PICKAXE);

        getOrCreateTagBuilder(ItemTags.SHOVELS)
                .add(ModItems.VEGGIE_DIAMOND_SHOVEL);

        getOrCreateTagBuilder(ItemTags.HOES)
                .add(ModItems.VEGGIE_DIAMOND_HOE);  // Adds enchantables to the Toolset
    }
}

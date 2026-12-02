//Adding 2 Creative Mod Tabs to Minecraft!
package net.jaycat.vlnw.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.jaycat.vlnw.VLNW;
import net.jaycat.vlnw.block.ModBlocks;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
public static final ItemGroup VEGGIETALES_ADVENTURES_ITEMS_GROUP = Registry.register(Registries.ITEM_GROUP,
        Identifier.of(VLNW.MOD_ID, "veggietales_adventures_items" ),
        FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.BOB_THE_TOMATO))
                .displayName(Text.translatable("itemgroup.vlnw.veggietales_adventures_items"))
                .entries((displayContext, entries) -> {
entries.add(ModItems.BOB_THE_TOMATO);
entries.add(ModItems.LARRY_THE_CUCUMBER);
entries.add(ModItems.VEGGIE_DIAMOND);
entries.add(ModItems.SHERIFF_STAR);
entries.add(ModItems.JOPPA_JAVA);
entries.add(ModItems.COFFEE_BEANS);
entries.add(ModItems.Hairbrush);
entries.add(ModItems.PIZZA_SLICE);
entries.add(ModItems.BURNING_HOT_VEGGIE_DIAMOND);

entries.add(ModItems.VEGGIE_DIAMOND_PICKAXE);
entries.add(ModItems.VEGGIE_DIAMOND_AXE);
entries.add(ModItems.VEGGIE_DIAMOND_SWORD);
entries.add(ModItems.VEGGIE_DIAMOND_SHOVEL);
entries.add(ModItems.VEGGIE_DIAMOND_HOE);


                }).build());
// Adds a creative mod tab and puts 2 items in it


    public static final ItemGroup VEGGIETALES_ADVENTURES_BLOCKS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(VLNW.MOD_ID, "veggietales_adventures_blocks" ),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModBlocks.Counter_Top_Block))
                    .displayName(Text.translatable("itemgroup.vlnw.veggietales_adventures_blocks"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModBlocks.Counter_Top_Block);
                        entries.add(ModBlocks.Wall_Block);
                        entries.add(ModBlocks.VEGGIE_DIAMOND_ORE);
                        entries.add(ModBlocks.VEGGIE_DIAMOND_DEEPSLATE_ORE);
                        entries.add(ModBlocks.VEGGIE_DIAMOND_BLOCK);
                        entries.add(ModBlocks.COFFEE_MAKER_BLOCK);
                        entries.add(ModBlocks.EMPTY_COFFEE_MAKER_BLOCK);

                        entries.add(ModBlocks.Veggie_DIAMOND_STAIRS);
                        entries.add(ModBlocks.Veggie_DIAMOND_SLAB);

                        entries.add(ModBlocks.Veggie_DIAMOND_BUTTON);
                        entries.add(ModBlocks.Veggie_DIAMOND_PRESSURE_PLATE);

                        entries.add(ModBlocks.Veggie_DIAMOND_FENCE);
                        entries.add(ModBlocks.Veggie_DIAMOND_FENCE_GATE);
                        entries.add(ModBlocks.Veggie_DIAMOND_WALL);

                        entries.add(ModBlocks.Veggie_DIAMOND_DOOR);
                        entries.add(ModBlocks.Veggie_DIAMOND_TRAPDOOR);

                        entries.add(ModBlocks.PIZZA);

                        entries.add(ModBlocks.VEGGIE_DIAMOND_LAMP);

                    }).build());

    public static final ItemGroup WHATNOT_ITEMS = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(VLNW.MOD_ID, "whatnot_items" ),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.ROOT_BEER_DRINK
                    ))
                    .displayName(Text.translatable("itemgroup.vlnw.whatnot_items"))
                    .entries((displayContext, entries) -> {

                        entries.add(ModItems.BEER_MUG);
                        entries.add(ModItems.ROOT_BEER_DRINK);



                            }).build());
    // Adds another creative mod tab and puts 2 items in it
    public static void registerItemGroups() {

        VLNW.LOGGER.info("Registering Item Groups for " + VLNW.MOD_ID);


    }


}

package aster.botanial_garden;

import aster.botanial_garden.fancyitems.Lei;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;



public class GardenItems {
    public static final Item LEI = registerItem("lei", new Lei(new FabricItemSettings().maxCount(1)));





    public static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(Botanial_Garden.MOD_ID, name), item); }

    public static void registerModItems() {

        Botanial_Garden.LOGGER.info("Registering Mod Items for " + Botanial_Garden.MOD_ID);
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS);
    }
}

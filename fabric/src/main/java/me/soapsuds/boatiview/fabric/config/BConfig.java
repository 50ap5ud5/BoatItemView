package me.soapsuds.boatiview.fabric.config;

import com.google.common.collect.Lists;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;
import me.shedaniel.autoconfig.serializer.PartitioningSerializer;
import me.shedaniel.cloth.clothconfig.shadowed.blue.endless.jankson.Comment;
import me.soapsuds.boatiview.BoatItemView;
import me.soapsuds.boatiview.util.BConstants;

import java.util.List;

@Config(name = BoatItemView.MODID)
public class BConfig extends PartitioningSerializer.GlobalData {

    @ConfigEntry.Category(BConstants.CONFIG_NAME_CLOTH_CONFIG)
    @ConfigEntry.Gui.TransitiveObject
    public BClientConfig clientConfig = new BClientConfig();

    @Config(name = BConstants.CONFIG_NAME_CLOTH_CONFIG)
    public static class BClientConfig implements ConfigData {

        @ConfigEntry.Gui.Tooltip
        @Comment("Toggle whether the item held in hand should be rendered whilst the boat is moving")
        public boolean show_hands = true;

        @ConfigEntry.Gui.Tooltip
        @Comment("List of items that will make the hand display when a boat is moving. Seperate every entry except the last one with commas\nTo include all items for a particular modid use the wildcard character '*'. E.g. modid:*.\nIf no Mod ID is specified before the '*' character, all items will be included. E.g. '*'. Item Tags using a '#' character are also supported. E.g. #minecraft:clonable_maps")
        public List<String> whitelisted_items = BConstants.DEFAULT_CONFIG_OPTIONS;

        public BClientConfig() {

        }
    }

}

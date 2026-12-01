package com.jaquadro.minecraft.gardenstuff.config;

import java.io.File;

import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;

public class ConfigManager {

    private final Configuration config;

    public boolean enableCharcoalBlock;

    public ConfigManager(File file) {
        config = new Configuration(file);

        Property propEnableCharcoalBlock = config.get(Configuration.CATEGORY_GENERAL, "enableCharcoalBlock", true)
            .setRequiresMcRestart(true);
        propEnableCharcoalBlock.comment = "Enables the Block of Charcoal (9 charcoal <-> 1 block, burns as fuel, ore dict 'blockCharcoal').\n"
            + "Turn this off if another mod already provides a charcoal block (Et Futurum, Railcraft, ...),\n"
            + "so the two recipes and fuel values do not fight each other.";
        enableCharcoalBlock = propEnableCharcoalBlock.getBoolean();

        config.save();
    }
}

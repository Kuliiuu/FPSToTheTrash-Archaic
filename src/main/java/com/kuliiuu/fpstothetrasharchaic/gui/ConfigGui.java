package com.kuliiuu.fpstothetrasharchaic.gui;

import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.common.config.ConfigElement;
import net.minecraftforge.common.config.Configuration;

import com.kuliiuu.fpstothetrasharchaic.Config;
import com.kuliiuu.fpstothetrasharchaic.FPSToTheTrashArchaic;

import cpw.mods.fml.client.config.GuiConfig;

public class ConfigGui extends GuiConfig {

    @SuppressWarnings({ "unchecked", "rawtypes" })
    public ConfigGui(GuiScreen parent) {
        super(
            parent,
            new ConfigElement(Config.configuration.getCategory(Configuration.CATEGORY_GENERAL)).getChildElements(),
            FPSToTheTrashArchaic.MODID,
            false,
            false,
            "FPS to the Trash: Archaic");
    }
}

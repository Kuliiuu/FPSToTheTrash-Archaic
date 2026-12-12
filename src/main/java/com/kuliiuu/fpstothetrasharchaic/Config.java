package com.kuliiuu.fpstothetrasharchaic;

import java.io.File;

import net.minecraftforge.common.config.Configuration;

public class Config {

    public static Configuration configuration;
    public static int updates = 60;

    public static void synchronizeConfiguration(File configFile) {
        configuration = new Configuration(configFile);
        sync();
    }

    public static void sync() {
        updates = configuration.getInt(
            "Updates per second",
            Configuration.CATEGORY_GENERAL,
            0,
            0,
            1000,
            "Display updates per second (0 = match monitor refresh rate)");
        if (configuration.hasChanged()) {
            configuration.save();
        }
    }
}

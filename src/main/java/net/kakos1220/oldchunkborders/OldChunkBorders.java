package net.kakos1220.oldchunkborders;

import net.fabricmc.api.ModInitializer;
import net.kakos1220.oldchunkborders.config.ModConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OldChunkBorders implements ModInitializer {
    public static final String MOD_ID = "oldchunkborders";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModConfig.getConfig().load();
    }
}

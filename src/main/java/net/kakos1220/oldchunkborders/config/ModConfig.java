package net.kakos1220.oldchunkborders.config;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;


import net.fabricmc.loader.api.FabricLoader;

public class ModConfig {
  private static ModConfig SINGLE_INSTANCE = null;
  private final File configFile;

  public static final boolean DEFAULT_OLD_CHUNK_BORDERS_RENDERING = true;
  public static final boolean DEFAULT_OLD_ENTITY_HITBOX_RENDERING = true;

  private boolean oldChunkBorders;
  private boolean oldEntityHitbox;

  public ModConfig() {
    this.configFile = FabricLoader
        .getInstance()
        .getConfigDir()
        .resolve("olddebugrendering.json")
        .toFile();
    this.oldChunkBorders = DEFAULT_OLD_CHUNK_BORDERS_RENDERING;
    this.oldEntityHitbox = DEFAULT_OLD_ENTITY_HITBOX_RENDERING;
  }

  public static ModConfig getConfig() {
    if (SINGLE_INSTANCE == null) {
      SINGLE_INSTANCE = new ModConfig();
    }

    return SINGLE_INSTANCE;
  }

  public void load() {
    try {
      String jsonStr = new String(Files.readAllBytes(this.configFile.toPath()));
      if (!jsonStr. equals("")) {
        JsonObject jsonObject = (JsonObject) JsonParser.parseString(jsonStr);
        this.oldChunkBorders = jsonObject.has("oldChunkBorders")
                ? jsonObject.getAsJsonPrimitive("oldChunkBorders").getAsBoolean()
                : DEFAULT_OLD_CHUNK_BORDERS_RENDERING;
        this.oldEntityHitbox = jsonObject.has("oldEntityHitbox")
                ? jsonObject.getAsJsonPrimitive("oldEntityHitbox").getAsBoolean()
                : DEFAULT_OLD_ENTITY_HITBOX_RENDERING;
      }
    } catch (IOException e) {
      // Do nothing, we have no file and thus we have to keep everything as default
    }
  }

  public void save() {
    JsonObject jsonObject = new JsonObject();
    jsonObject.addProperty("oldChunkBorders", this.oldChunkBorders);
    jsonObject.addProperty("oldEntityHitbox", this.oldEntityHitbox);

    try (PrintWriter out = new PrintWriter(configFile)) {
       out.println(jsonObject.toString());
    } catch (FileNotFoundException e) {
      e.printStackTrace();
    }
  }

  public boolean isOldChunkBordersEnabled() {
    return oldChunkBorders;
  }

  public void setOldChunkBordersEnabled(boolean oldChunkBordersEnabled) {
    this.oldChunkBorders = oldChunkBordersEnabled;
  }

  public boolean isOldEntityHitboxEnabled() {
    return oldEntityHitbox;
  }

  public void setOldEntityHitboxEnabled(boolean oldEntityHitboxEnabled) {
    this.oldEntityHitbox = oldEntityHitboxEnabled;
  }
}

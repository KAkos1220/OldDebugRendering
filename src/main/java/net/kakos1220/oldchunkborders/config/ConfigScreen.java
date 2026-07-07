package net.kakos1220.oldchunkborders.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import dev.isxander.yacl3.api.*;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import net.kakos1220.oldchunkborders.OldChunkBorders;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class ConfigScreen implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parentScreen -> YetAnotherConfigLib.createBuilder()
                .title(Component.translatable("config.title"))
                .category(ConfigCategory.createBuilder()
                        .name(Component.translatable("config.title"))
                        .option(Option.<Boolean>createBuilder()
                                .name(Component.translatable("config.oldChunkBorders"))
                                .description(opt -> OptionDescription.createBuilder()
                                        .image(Identifier.fromNamespaceAndPath(OldChunkBorders.MOD_ID,
                                                        opt ? "textures/config/chunkborders/true.png" : "textures/config/chunkborders/false.png"),
                                                1332, 749)
                                        .build()
                                )
                                .binding(ModConfig.DEFAULT_OLD_CHUNK_BORDERS_RENDERING,
                                        () -> ModConfig.getConfig().isOldChunkBordersEnabled(),
                                        newOldChunkBordersEnabled  -> ModConfig.getConfig().setOldChunkBordersEnabled(newOldChunkBordersEnabled))
                                .controller(TickBoxControllerBuilder::create)
                                .build())
                        .option(Option. <Boolean>createBuilder()
                                .name(Component.translatable("config.oldEntityHitbox"))
                                .description(opt -> OptionDescription.createBuilder()
                                        .image(Identifier.fromNamespaceAndPath(OldChunkBorders.MOD_ID,
                                                        opt ? "textures/config/mobhitbox/true.png" : "textures/config/mobhitbox/false.png"),
                                                906, 510)
                                        .build()
                                )
                                .binding(ModConfig.DEFAULT_OLD_ENTITY_HITBOX_RENDERING,
                                        () -> ModConfig.getConfig().isOldEntityHitboxEnabled(),
                                        newOldEntityHitboxEnabled  -> ModConfig.getConfig().setOldEntityHitboxEnabled(newOldEntityHitboxEnabled))
                                .controller(TickBoxControllerBuilder::create)
                                .build())
                        .build()
                ).save(() -> ModConfig.getConfig().save())
                .build().generateScreen(parentScreen);
    }
}

package com.troblecodings.tcutility.init;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.troblecodings.tcutility.TCUtilityMain;
import com.troblecodings.tcutility.entities.TCPaintingEntity;
import com.troblecodings.tcutility.items.TCPaintingItem;
import com.troblecodings.tcutility.utils.PaintingProperties;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;

public final class TCEntities {

    private static List<EntityEntry> entitiesToRegister = new ArrayList<>();

    private TCEntities() {
    }

    public static void init() {
        entitiesToRegister.clear();
        initPaintings();
    }

    @SubscribeEvent
    public static void registerEntities(final RegistryEvent.Register<EntityEntry> event) {
        entitiesToRegister.forEach(event.getRegistry()::register);
    }

    private static Map<String, PaintingProperties> getFromJson(final String directory) {
        final Gson gson = new Gson();
        final List<Entry<String, String>> entrySet = TCUtilityMain.fileHandler.getFiles(directory);
        final Map<String, PaintingProperties> properties = new HashMap<>();
        final Type typeOfHashMap = new TypeToken<Map<String, PaintingProperties>>() {
        }.getType();
        if (entrySet != null) {
            entrySet.forEach(entry -> {
                final Map<String, PaintingProperties> json =
                        gson.fromJson(entry.getValue(), typeOfHashMap);
                if (json != null) {
                    properties.putAll(json);
                }
            });
        }
        return properties;
    }

    private static void initPaintings() {
        entitiesToRegister
                .add(EntityEntryBuilder.create().entity(TCPaintingEntity.class)
                        .id(new ResourceLocation(TCUtilityMain.MODID, "painting"),
                                entitiesToRegister.size())
                        .name("painting").tracker(128, 1, true).build());

        final Map<String, PaintingProperties> paintings = getFromJson("paintingdefinitions");
        for (final Entry<String, PaintingProperties> entry : paintings.entrySet()) {
            final String paintingName = entry.getKey();
            final PaintingProperties properties = entry.getValue();
            if (properties.getWidth() <= 0 || properties.getHeight() <= 0
                    || properties.getTexture() == null) {
                TCUtilityMain.LOG.error("Invalid painting properties: " + paintingName);
                continue;
            }
            TCPaintingEntity.registerPainting(paintingName, properties);
            TCPaintingItem item = new TCPaintingItem(paintingName);
            item.setCreativeTab(TCTabs.ITEMS);
            TCItems.setName(item, "painting_" + paintingName);
            TCPaintingEntity.setItem(paintingName, item);
        }
    }

}

package com.troblecodings.tcutility.proxy;

import com.troblecodings.tcutility.init.TCBlocks;
import com.troblecodings.tcutility.init.TCEntities;
import com.troblecodings.tcutility.init.TCFluidsInit;
import com.troblecodings.tcutility.init.TCItems;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class CommonProxy {

    public void preinit(final FMLPreInitializationEvent event) {
        TCFluidsInit.initJsonFiles();
        TCItems.init();
        TCBlocks.init();
        TCBlocks.initJsonFiles();
        TCItems.initJsonFiles();
        TCEntities.init();

        MinecraftForge.EVENT_BUS.register(TCItems.class);
        MinecraftForge.EVENT_BUS.register(TCBlocks.class);
        MinecraftForge.EVENT_BUS.register(TCFluidsInit.class);
        MinecraftForge.EVENT_BUS.register(TCEntities.class);
    }

    public void init(final FMLInitializationEvent event) {

    }

    public void postinit(final FMLPostInitializationEvent event) {

    }

}

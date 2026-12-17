package br.edu.parasita;

import br.edu.parasita.registry.ModCreativeTabs;
import br.edu.parasita.registry.ModItems;
import br.edu.parasita.system.InfectionEvents;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(ParasitaMod.MODID)
public class ParasitaMod {
    public static final String MODID = "parasita";

    public ParasitaMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(modBus);
        ModCreativeTabs.TABS.register(modBus);
        MinecraftForge.EVENT_BUS.register(new InfectionEvents());
    }
}

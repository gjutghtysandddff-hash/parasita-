package br.edu.parasita;
import br.edu.parasita.registry.ModItems;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
@Mod(ParasitaMod.MODID)
public class ParasitaMod {
 public static final String MODID="parasita";
 public ParasitaMod() {
  IEventBus bus=FMLJavaModLoadingContext.get().getModEventBus();
  ModItems.register(bus);
 }
}

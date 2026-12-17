package br.edu.parasita.registry;
import br.edu.parasita.ParasitaMod;
import br.edu.parasita.item.*;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.*;
public class ModItems {
 public static final DeferredRegister<Item> ITEMS=DeferredRegister.create(ForgeRegistries.ITEMS,ParasitaMod.MODID);
 public static final RegistryObject<Item> SPORE=ITEMS.register("parasite_spore",()->new InfectionSporeItem(new Item.Properties().stacksTo(16)));
 public static final RegistryObject<Item> CLAW=ITEMS.register("symbiote_claw",()->new SymbioteClawItem(new Item.Properties().stacksTo(1)));
 public static final RegistryObject<Item> TENDRIL=ITEMS.register("tendril_focus",()->new TendrilFocusItem(new Item.Properties().stacksTo(1)));
 public static final RegistryObject<Item> ROAR=ITEMS.register("roar_charm",()->new RoarCharmItem(new Item.Properties().stacksTo(1)));
 public static void register(IEventBus bus){ITEMS.register(bus);}
}

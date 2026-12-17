package br.edu.parasita.item;
import br.edu.parasita.system.InfectionSystem;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
public class InfectionSporeItem extends Item {
 public InfectionSporeItem(Properties p){super(p);}
 @Override public InteractionResultHolder<ItemStack> use(Level level,Player player,InteractionHand hand){
  ItemStack s=player.getItemInHand(hand);
  if(!level.isClientSide){InfectionSystem.infect(player);if(!player.getAbilities().instabuild)s.shrink(1);player.getCooldowns().addCooldown(this,40);}
  return InteractionResultHolder.sidedSuccess(s,level.isClientSide);
 }
}

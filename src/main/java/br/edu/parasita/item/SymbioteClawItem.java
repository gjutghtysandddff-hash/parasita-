package br.edu.parasita.item;
import br.edu.parasita.system.InfectionSystem;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
public class SymbioteClawItem extends Item {
 public SymbioteClawItem(Properties p){super(p);}
 @Override public InteractionResultHolder<ItemStack> use(Level level,Player player,InteractionHand hand){
  ItemStack s=player.getItemInHand(hand);
  if(!level.isClientSide && InfectionSystem.isBalanced(player)){
   for(LivingEntity e:level.getEntitiesOfClass(LivingEntity.class,player.getBoundingBox().inflate(3.5),e->e!=player&&e.isAlive())){
    e.hurt(level.damageSources().playerAttack(player),8F);
    e.knockback(.8,player.getX()-e.getX(),player.getZ()-e.getZ());
   }
   player.getCooldowns().addCooldown(this,60);
  }
  return InteractionResultHolder.sidedSuccess(s,level.isClientSide);
 }
}

package br.edu.parasita.item;
import br.edu.parasita.system.InfectionSystem;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
public class RoarCharmItem extends Item {
 public RoarCharmItem(Properties p){super(p);}
 @Override public InteractionResultHolder<ItemStack> use(Level level,Player player,InteractionHand hand){
  ItemStack s=player.getItemInHand(hand);
  if(!level.isClientSide&&InfectionSystem.isBalanced(player)){
   for(Mob m:level.getEntitiesOfClass(Mob.class,player.getBoundingBox().inflate(10),m->m.isAlive())){
    m.knockback(1.8,player.getX()-m.getX(),player.getZ()-m.getZ());m.setTarget(null);
   }
   level.sendParticles(ParticleTypes.SONIC_BOOM,player.getX(),player.getY()+1,player.getZ(),1,0,0,0,0);
   player.getCooldowns().addCooldown(this,360);
  }
  return InteractionResultHolder.sidedSuccess(s,level.isClientSide);
 }
}

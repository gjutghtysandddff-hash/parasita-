package br.edu.parasita.item;
import br.edu.parasita.system.InfectionSystem;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
public class TendrilFocusItem extends Item {
 public TendrilFocusItem(Properties p){super(p);}
 @Override public InteractionResultHolder<ItemStack> use(Level level,Player player,InteractionHand hand){
  ItemStack s=player.getItemInHand(hand);
  if(!level.isClientSide&&InfectionSystem.isBalanced(player)){
   for(Mob m:level.getEntitiesOfClass(Mob.class,player.getBoundingBox().inflate(8),m->m.isAlive())){
    m.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,80,2));
    m.addEffect(new MobEffectInstance(MobEffects.WEAKNESS,80,0));
   }
   level.sendParticles(ParticleTypes.PORTAL,player.getX(),player.getY()+1,player.getZ(),45,1.5,.8,1.5,.1);
   player.getCooldowns().addCooldown(this,100);
  }
  return InteractionResultHolder.sidedSuccess(s,level.isClientSide);
 }
}

package br.edu.parasita.system;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
@Mod.EventBusSubscriber
public class InfectionSystem {
 private static final String INF="parasita_infected", NIGHTS="parasita_nights", BAL="parasita_balanced", WAS_NIGHT="parasita_was_night";
 public static void infect(Player p){
  CompoundTag d=p.getPersistentData();
  if(!d.getBoolean(INF)){d.putBoolean(INF,true);d.putInt(NIGHTS,0);p.displayClientMessage(Component.literal("§5[Parasita] §fAlgo despertou dentro de você..."),true);}
  else p.displayClientMessage(Component.literal("§5[Parasita] §fA infecção já está ativa."),true);
 }
 public static boolean isBalanced(Player p){return p.getPersistentData().getBoolean(BAL);}
 @SubscribeEvent public static void tick(TickEvent.PlayerTickEvent e){
  if(e.phase!=TickEvent.Phase.END||e.player.level().isClientSide||e.player.tickCount%20!=0)return;
  Player p=e.player;CompoundTag d=p.getPersistentData();if(!d.getBoolean(INF))return;
  Level l=p.level();long t=l.getDayTime()%24000L;boolean night=t>=13000&&t<23000;
  if(night){
   p.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION,240,0,true,false));
   if(p.tickCount%100==0){l.sendParticles(ParticleTypes.PORTAL,p.getX(),p.getY()+1,p.getZ(),8,.35,.5,.35,.02);
    String[] whispers={"Estou com fome...","Deixe-me guiar.","Há algo perto.","Nós somos mais fortes juntos."};
    p.displayClientMessage(Component.literal("§5[Parasita] §7"+whispers[(int)(p.tickCount/100%whispers.length)]),true);}
   // Impulso de movimento é a primeira simulação do controle noturno; não bloqueia teclado/câmera.
   if(!d.getBoolean(BAL)&&p instanceof ServerPlayer&&p.tickCount%40==0){
    Mob prey=l.getEntitiesOfClass(Mob.class,p.getBoundingBox().inflate(12),m->m.isAlive()).stream().findFirst().orElse(null);
    if(prey!=null){double dx=prey.getX()-p.getX(),dz=prey.getZ()-p.getZ(),len=Math.max(.001,Math.sqrt(dx*dx+dz*dz));
     p.setDeltaMovement(p.getDeltaMovement().add(dx/len*.18,.02,dz/len*.18));p.hurtMarked=true;}
   }
   d.putBoolean(WAS_NIGHT,true);
  }else if(d.getBoolean(WAS_NIGHT)){
   d.putBoolean(WAS_NIGHT,false);int n=d.getInt(NIGHTS)+1;d.putInt(NIGHTS,n);
   p.displayClientMessage(Component.literal("§5[Parasita] §fNoites sobrevividas: "+n),false);
   if(n>=3&&!d.getBoolean(BAL)){d.putBoolean(BAL,true);p.displayClientMessage(Component.literal("§bEQUILÍBRIO alcançado! Suas habilidades simbióticas despertaram."),false);p.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,1200,0));}
  }
  if(d.getBoolean(BAL)&&p.getHealth()<p.getMaxHealth()*.5F&&p.tickCount%100==0)p.heal(1F);
 }
}

package me.komi.komiArenas.listeners;

import me.komi.komiArenas.data.PlayerSession;
import me.komi.komiArenas.managers.ArenaManager;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.UUID;

public class EntityDamageByEntityListener implements Listener {
    public ArenaManager arenaManager;
    public EntityDamageByEntityListener(ArenaManager arenaManager){
        this.arenaManager = arenaManager;
    }
     @EventHandler
    public void entityDamageByEntityListener(EntityDamageByEntityEvent e){
         if (!(e.getEntity() instanceof Player victim)) return;
         if (!(e.getDamager() instanceof Player attacker)) return;

         UUID victimId = victim.getUniqueId();
         PlayerSession victimSession = arenaManager.getSession(victimId);

         UUID attackerID = attacker.getUniqueId();

         if (victimSession == null || victimSession.getArenaData() == null) return;

         double finalHealth = victim.getHealth() - e.getFinalDamage();

         if (finalHealth <= 0) {
             e.setCancelled(true);
             arenaManager.leaveArena(victimId, true, victimSession.getArenaData());
             arenaManager.addKill(attackerID, false);
         }
     }

}

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.TNTPrimed
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.entity.EntityDamageEvent
 *  org.bukkit.event.entity.EntityDamageEvent$DamageCause
 *  org.bukkit.event.entity.EntityDeathEvent
 *  org.bukkit.event.entity.EntityExplodeEvent
 *  org.bukkit.plugin.Plugin
 */
package bukkit.Download_Fritz.lavasurvival;

import Download_Fritz.lavasurvival.Arena;
import Download_Fritz.lavasurvival.Functions;
import Download_Fritz.lavasurvival.modes.Push;
import bukkit.Download_Fritz.lavasurvival.LavaSurvival;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.plugin.Plugin;

public class LavaEntityListener
implements Listener {
    private final LavaSurvival plugin;
    List<Block> blocks = new ArrayList<Block>();

    public LavaEntityListener(LavaSurvival instance) {
        this.plugin = instance;
        this.plugin.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)this.plugin);
    }

    @EventHandler
    public void onEntityDeath(EntityDeathEvent event) {
        LivingEntity e = event.getEntity();
        if (e instanceof Player) {
            Player player = (Player)e;
            int x = 0;
            while (x < LavaSurvival.arenaList.size()) {
                Block bl;
                Arena arena = LavaSurvival.arenaList.get(x);
                if (arena.getPlayers().contains(player) && !arena.getInLobby().contains(player)) {
                    if (arena.getGameMode() != "TDM" && arena.getGameMode() != "DM") {
                        bl = player.getWorld().getBlockAt((int)((double)(arena.getX() - 2) + (double)arena.getLength() * 0.5), arena.getHeight() + 4, (int)((double)(arena.getZ() - 1) + (double)arena.getLength() * 0.5));
                        arena.addToLobby(player);
                        player.teleport(bl.getLocation());
                        if (!arena.canChoose(player)) {
                            arena.addToCanChoose(player);
                        }
                        player.setHealth(20);
                        player.sendMessage(ChatColor.GRAY + "You can leave and get your inventory back with: /ls leave <spawn>");
                        if (player.getFireTicks() > 0) {
                            Functions.No_Fire(this.plugin, player);
                            this.plugin.getServer().broadcastMessage("");
                            this.plugin.getServer().broadcastMessage(ChatColor.GRAY + "The lava got: " + ChatColor.RED + player.getDisplayName());
                        } else {
                            this.plugin.getServer().broadcastMessage("");
                            this.plugin.getServer().broadcastMessage(ChatColor.RED + player.getDisplayName() + ChatColor.GRAY + " died (not by lava).");
                        }
                        event.getDrops().clear();
                    }
                } else if (arena.getInLobby().contains(player)) {
                    player.setHealth(20);
                    bl = player.getWorld().getBlockAt((int)((double)(arena.getX() - 2) + (double)arena.getLength() * 0.5), arena.getHeight() + 4, (int)((double)(arena.getZ() - 1) + (double)arena.getLength() * 0.5));
                    player.teleport(bl.getLocation());
                }
                ++x;
            }
        }
    }

    @EventHandler
    public void onEntityDamage(EntityDamageEvent event) {
        Entity e = event.getEntity();
        if (e instanceof Player) {
            Player player = (Player)e;
            int x = 0;
            while (x < LavaSurvival.arenaList.size()) {
                Arena arena = LavaSurvival.arenaList.get(x);
                if (arena.getPlayers().contains(player) && arena.getGameMode() == "push" && !arena.getInLobby().contains(player)) {
                    if (event.getCause() == EntityDamageEvent.DamageCause.ENTITY_ATTACK) {
                        event.setDamage(1);
                        player.setHealth(Push.lives.get(player).intValue());
                    } else if (Push.lives.get(player) != null) {
                        int dmg = (int)event.getDamage();
                        Push.lives.put(player, Push.lives.get(player) - dmg);
                        if (Push.lives.get(player) <= 0) {
                            Push.lives.remove(player);
                            Block bl = player.getWorld().getBlockAt((int)((double)(arena.getX() - 2) + (double)arena.getLength() * 0.5), arena.getHeight() + 4, (int)((double)(arena.getZ() - 1) + (double)arena.getLength() * 0.5));
                            player.teleport(bl.getLocation());
                            arena.getInLobby().add(player);
                            player.setHealth(20);
                            arena.removePlayer(player);
                            if (player.getFireTicks() > 0) {
                                Functions.No_Fire(this.plugin, player);
                                this.plugin.getServer().broadcastMessage("");
                                this.plugin.getServer().broadcastMessage(ChatColor.RED + player.getDisplayName() + ChatColor.GRAY + " got pushed into the lava.");
                            } else {
                                this.plugin.getServer().broadcastMessage("");
                                this.plugin.getServer().broadcastMessage(ChatColor.RED + player.getDisplayName() + ChatColor.GRAY + " died (not by lava).");
                            }
                        }
                    }
                }
                if (arena.getPlayers().contains(player) && arena.getGameMode() == "spleef") {
                    if (event.getCause() == EntityDamageEvent.DamageCause.ENTITY_ATTACK) {
                        event.setCancelled(true);
                    }
                    if (event.getCause() == EntityDamageEvent.DamageCause.LAVA) {
                        Block bl = player.getWorld().getBlockAt((int)((double)(arena.getX() - 2) + (double)arena.getLength() * 0.5), arena.getHeight() + 4, (int)((double)(arena.getZ() - 1) + (double)arena.getLength() * 0.5));
                        player.teleport(bl.getLocation());
                        arena.addToLobby(player);
                        player.setHealth(20);
                        arena.removePlayer(player);
                        if (player.getFireTicks() > 0) {
                            Functions.No_Fire(this.plugin, player);
                            this.plugin.getServer().broadcastMessage("");
                            this.plugin.getServer().broadcastMessage(ChatColor.RED + player.getDisplayName() + ChatColor.GRAY + " fell into the lava.");
                        } else {
                            this.plugin.getServer().broadcastMessage("");
                            this.plugin.getServer().broadcastMessage(ChatColor.RED + player.getDisplayName() + ChatColor.GRAY + " died (not by lava).");
                        }
                    }
                }
                ++x;
            }
        }
    }

    @EventHandler
    public void onEntityExplode(EntityExplodeEvent event) {
        Entity e = event.getEntity();
        if (e instanceof TNTPrimed && LavaSurvival.arenaList.size() > 0) {
            this.blocks = event.blockList();
            int i = 0;
            while (i < this.blocks.size()) {
                Block block = this.blocks.get(i);
                int x = 0;
                while (x < LavaSurvival.arenaList.size()) {
                    Arena a = LavaSurvival.arenaList.get(x);
                    if ((block.getX() == a.getX() - 3 || block.getX() == a.getX() - 3 + a.getLength() + 1) && block.getZ() >= a.getZ() - 2 && block.getZ() <= a.getZ() - 2 + a.getLength() + 1 || (block.getZ() == a.getZ() - 2 || block.getZ() == a.getZ() - 2 + a.getLength() + 1) && block.getX() >= a.getX() - 3 && block.getX() <= a.getX() - 3 + a.getLength() + 1) {
                        final Location loc = block.getLocation();
                        final int ID = block.getTypeId();
                        this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, new Runnable(){

                            @Override
                            public void run() {
                                loc.getBlock().setTypeId(ID);
                            }
                        }, 6L);
                    }
                    ++x;
                }
                ++i;
            }
        }
    }
}


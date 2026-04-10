/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.player.PlayerInteractEvent
 *  org.bukkit.event.player.PlayerMoveEvent
 *  org.bukkit.event.player.PlayerQuitEvent
 *  org.bukkit.event.player.PlayerTeleportEvent
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 */
package bukkit.Download_Fritz.lavasurvival;

import Download_Fritz.lavasurvival.Arena;
import Download_Fritz.lavasurvival.Functions;
import Download_Fritz.lavasurvival.modes.Push;
import bukkit.Download_Fritz.lavasurvival.LavaSurvival;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class LavaPlayerListener
implements Listener {
    private final LavaSurvival plugin;

    public LavaPlayerListener(LavaSurvival instance) {
        this.plugin = instance;
        this.plugin.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)this.plugin);
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        int x = 0;
        while (x < LavaSurvival.activeArenaList.size()) {
            Arena arena = LavaSurvival.activeArenaList.get(x);
            if (arena.getPlayers().contains(player) || arena.getInLobby().contains(player) || arena.getJoinLater().contains(player)) {
                if (arena.getPlayers().contains(player)) {
                    arena.removePlayer(player);
                }
                if (arena.getInLobby().contains(player)) {
                    arena.removeInLobby(player);
                }
                arena.getFct().RestorePlayerLocation(player);
                arena.getFct().RestorePlayerInventory(player);
            }
            ++x;
        }
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        int x = 0;
        while (x < LavaSurvival.activeArenaList.size()) {
            ItemStack stack;
            Arena arena = LavaSurvival.activeArenaList.get(x);
            if (arena.getPlayers().contains(player) && arena.getGameMode() == "push" && (stack = event.getItem()) != null && stack.getTypeId() == 280) {
                Block blc = Functions.findGround(Push.Anker);
                player.teleport(blc.getLocation());
                if (stack.getAmount() - 1 == 0) {
                    player.getInventory().remove(stack);
                } else {
                    stack.setAmount(stack.getAmount() - 1);
                }
            }
            ++x;
        }
    }

    @EventHandler
    public void onPlayerTeleport(PlayerTeleportEvent event) {
        Player player = event.getPlayer();
        int x = 0;
        while (x < LavaSurvival.activeArenaList.size()) {
            Arena arena = LavaSurvival.activeArenaList.get(x);
            if (arena.getPlayers().contains(player) && !arena.getInLobby().contains(player) && !arena.getJoinLater().contains(player) && arena.getBlockTP()) {
                player.sendMessage(ChatColor.RED + "No no, do not try to get out of here :P ");
                event.setCancelled(true);
            }
            ++x;
        }
    }

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        Location to = event.getTo();
        int x = 0;
        while (x < LavaSurvival.activeArenaList.size()) {
            Arena arena = LavaSurvival.activeArenaList.get(x);
            if (arena.getPlayers().contains(player) && !arena.getInLobby().contains(player) && !arena.getJoinLater().contains(player) && (to.getY() >= (double)arena.getHeight() || (to.getX() <= (double)(arena.getX() - 3) || to.getX() >= (double)(arena.getX() - 3 + arena.getLength() + 1)) && to.getZ() <= (double)(arena.getZ() - 2) && to.getZ() >= (double)(arena.getZ() - 2 + arena.getLength() + 1) || (to.getZ() <= (double)(arena.getZ() - 2) || to.getZ() >= (double)(arena.getZ() - 2 + arena.getLength() + 1)) && to.getX() <= (double)(arena.getX() - 3) && to.getX() >= (double)(arena.getX() - 3 + arena.getLength() + 1))) {
                player.sendMessage(ChatColor.RED + "No no, do not try to get out of here :P ");
                event.setCancelled(true);
                player.teleport(event.getFrom());
            }
            ++x;
        }
    }
}


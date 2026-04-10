/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.block.BlockBreakEvent
 *  org.bukkit.event.block.BlockDamageEvent
 *  org.bukkit.plugin.Plugin
 */
package bukkit.Download_Fritz.lavasurvival;

import Download_Fritz.lavasurvival.Arena;
import Download_Fritz.lavasurvival.modes.Agilest;
import Download_Fritz.lavasurvival.modes.Fastest;
import bukkit.Download_Fritz.lavasurvival.LavaSurvival;
import org.bukkit.ChatColor;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockDamageEvent;
import org.bukkit.plugin.Plugin;

public class LavaBlockListener
implements Listener {
    private final LavaSurvival plugin;

    public LavaBlockListener(LavaSurvival instance) {
        this.plugin = instance;
        this.plugin.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)this.plugin);
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();
        Block block = event.getBlock();
        int x = 0;
        while (x < LavaSurvival.arenaList.size()) {
            Arena a = LavaSurvival.arenaList.get(x);
            if (player != null && block != null && block.getTypeId() == LavaSurvival.Border_Typ && ((block.getX() == a.getX() - 3 || block.getX() == a.getX() - 3 + a.getLength() + 1) && block.getZ() >= a.getZ() - 2 && block.getZ() <= a.getZ() - 2 + a.getLength() + 1 || (block.getZ() == a.getZ() - 2 || block.getZ() == a.getZ() - 2 + a.getLength() + 1) && block.getX() >= a.getX() - 3 && block.getX() <= a.getX() - 3 + a.getLength() + 1) && block.getY() <= a.getHeight()) {
                player.sendMessage(ChatColor.DARK_GRAY + "You can not destroy this.");
                event.setCancelled(true);
                return;
            }
            if (player != null && block != null && block.getTypeId() == 20) {
                int center_x = (int)((double)(a.getX() - 3) + (double)a.getLength() * 0.5);
                int center_z = (int)((double)(a.getZ() - 1) + (double)a.getLength() * 0.5);
                if (block.getY() >= a.getHeight() + 3 && block.getY() <= a.getHeight() + 6 && block.getX() >= center_x - 2 && block.getX() <= center_x + 2 && block.getZ() >= center_z - 2 && block.getZ() <= center_z + 2) {
                    player.sendMessage(ChatColor.DARK_GRAY + "You can not destroy this.");
                    event.setCancelled(true);
                    return;
                }
            }
            if (block.getTypeId() == 41 && a.getGameMode() == "agilest" && a.getPlayers().contains(player)) {
                this.plugin.getServer().broadcastMessage(ChatColor.GREEN + player.getName() + ChatColor.GRAY + " has found a block!");
                int Rest = 10 - ++Agilest.Blocks_Found;
                this.plugin.getServer().broadcastMessage(ChatColor.GRAY + "You have to find " + ChatColor.GOLD + Rest + ChatColor.GRAY + " more golden blocks.");
                this.plugin.getServer().broadcastMessage("");
            }
            if (block.getTypeId() == 41 && a.getGameMode() == "fastest" && a.getPlayers().contains(player)) {
                Fastest.Treasure_Mine();
            }
            ++x;
        }
    }

    @EventHandler
    public void onBlockDamage(BlockDamageEvent event) {
        Player player = event.getPlayer();
        Block block = event.getBlock();
        int x = 0;
        while (x < LavaSurvival.arenaList.size()) {
            Arena a = LavaSurvival.arenaList.get(x);
            if (block.getTypeId() == LavaSurvival.Spleef_Typ && a.getGameMode() == "spleef" && a.getPlayers().contains(player)) {
                event.setInstaBreak(true);
            }
            ++x;
        }
    }
}


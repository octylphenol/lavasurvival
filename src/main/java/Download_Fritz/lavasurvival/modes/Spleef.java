/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 */
package Download_Fritz.lavasurvival.modes;

import Download_Fritz.lavasurvival.Arena;
import Download_Fritz.lavasurvival.Functions;
import Download_Fritz.lavasurvival.Volume_Border_File;
import bukkit.Download_Fritz.lavasurvival.LavaSurvival;
import java.util.Random;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class Spleef {
    LavaSurvival plugin;
    Player player;
    World world;
    int BorderHeight;
    int AreaLength;
    int X_Here;
    int Z_Here;
    static Volume_Border_File Spleef_File;
    Functions fct;
    Arena arena;

    public Spleef(Functions fct, LavaSurvival instance, Arena arena) {
        this.fct = fct;
        this.plugin = instance;
        this.arena = arena;
        this.world = arena.getWorld();
        this.BorderHeight = arena.getHeight();
        this.AreaLength = arena.getLength();
        this.X_Here = arena.getX();
        this.Z_Here = arena.getZ();
        this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Spleef_P_Teleport(), 450L);
        this.plugin.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)this.plugin, (Runnable)new Player_Check(), 550L, 60L);
        this.makeSpleefField();
        this.plugin.getServer().broadcastMessage(ChatColor.GRAY + "The game starts in 30 seconds.");
    }

    public void makeSpleefField() {
        Block blk;
        int j;
        int i = this.BorderHeight;
        while (i >= this.BorderHeight - 9) {
            j = this.X_Here - 2;
            while (j < this.X_Here - 2 + this.AreaLength) {
                int k = this.Z_Here - 1;
                while (k < this.Z_Here - 1 + this.AreaLength) {
                    blk = this.world.getBlockAt(j, i, k);
                    blk.setTypeId(0);
                    ++k;
                }
                ++j;
            }
            --i;
        }
        int j2 = this.X_Here - 2;
        while (j2 < this.X_Here - 2 + this.AreaLength) {
            int k = this.Z_Here - 1;
            while (k < this.Z_Here - 1 + this.AreaLength) {
                Block bl = this.world.getBlockAt(j2, this.BorderHeight - 5, k);
                bl.setTypeId(LavaSurvival.Spleef_Typ);
                ++k;
            }
            ++j2;
        }
        i = this.BorderHeight - 7;
        while (i >= this.BorderHeight - 9) {
            j = this.X_Here - 2;
            while (j < this.X_Here - 2 + this.AreaLength) {
                int k = this.Z_Here - 1;
                while (k < this.Z_Here - 1 + this.AreaLength) {
                    blk = this.world.getBlockAt(j, i, k);
                    blk.setTypeId(10);
                    ++k;
                }
                ++j;
            }
            --i;
        }
        this.saveSpleefField();
    }

    private void saveSpleefField() {
        Spleef_File = new Volume_Border_File(String.valueOf(this.plugin.getDataFolder().getPath()) + "/dat/Spleef_" + this.arena.getName() + "_Volume.data");
        Spleef_File.Spleef_saveSpleefField(this.world, this.X_Here, this.Z_Here, this.BorderHeight, this.AreaLength);
    }

    public void Players_Teleport() {
        if (this.arena.getJoinLater().size() > 0) {
            int i = 0;
            while (i < this.arena.getJoinLater().size()) {
                Player player = this.arena.getJoinLater().get(i);
                if (!this.fct.Check_Saved_Locs(player)) {
                    this.fct.StorePlayerLocation(player);
                    this.fct.StorePlayerInventory(player);
                }
                Functions.Clear_Inv(player);
                ++i;
            }
            this.arena.clearJoinLater();
        }
        Block bl = this.fct.findPlayerPoint();
        Random randomGenerator = new Random();
        int i = 0;
        while (i < this.arena.getPlayers().size()) {
            int rnd1 = randomGenerator.nextInt(this.AreaLength - 1);
            int rnd2 = randomGenerator.nextInt(this.AreaLength - 1);
            int rnd_X = this.X_Here - 1 + rnd1;
            int rnd_Z = this.Z_Here + rnd2;
            bl = this.world.getBlockAt(rnd_X, bl.getY(), rnd_Z);
            Player player = this.arena.getPlayers().get(i);
            if (this.arena.getInLobby().contains(player)) {
                this.arena.removeInLobby(player);
            }
            player.teleport(bl.getLocation());
            player.setHealth(20);
            ++i;
        }
    }

    public class Player_Check
    implements Runnable {
        @Override
        public void run() {
            if (Spleef.this.arena.getInLobby().size() == Spleef.this.arena.getPlayers().size() - 1) {
                Player player = null;
                int x = 0;
                while (x < Spleef.this.arena.getPlayers().size()) {
                    if (!Spleef.this.arena.getInLobby().contains(Spleef.this.arena.getPlayers().get(x))) {
                        player = Spleef.this.arena.getPlayers().get(x);
                        break;
                    }
                    ++x;
                }
                Spleef.this.plugin.getServer().getScheduler().cancelTasks((Plugin)Spleef.this.plugin);
                Spleef.this.plugin.getServer().broadcastMessage(ChatColor.GREEN + "WE HAVE A WINNER !!!");
                Spleef.this.plugin.getServer().broadcastMessage(ChatColor.RED + player.getDisplayName() + ChatColor.YELLOW + " is the Spleef MASTER.");
                Spleef.this.plugin.getServer().broadcastMessage(ChatColor.GRAY + "Congratulations " + player.getDisplayName() + " ;)");
                int center_x = (int)((double)(Spleef.this.X_Here - 2) + (double)Spleef.this.AreaLength * 0.5);
                int center_z = (int)((double)(Spleef.this.Z_Here - 1) + (double)Spleef.this.AreaLength * 0.5);
                Spleef.this.arena.setBlockTP(false);
                Spleef.this.arena.getPlayers().get(0).teleport(new Location(Spleef.this.world, (double)center_x, (double)(Spleef.this.BorderHeight + 4), (double)center_z));
                LavaSurvival.scores.Add_Score(player);
                Spleef.this.plugin.addMoney(player, Spleef.this.arena, Spleef.this.arena.getPlayers().size() * 100 - Spleef.this.arena.getPayToPlay());
                Functions.No_Fire(Spleef.this.plugin, player);
                Spleef.this.arena.setJoinReady(true);
                Spleef.this.arena.setGameMode("none");
                Spleef.this.arena.setPayToPlay(0);
                Spleef.this.arena.clearPlayerPayToPlay();
                Spleef_File.Spleef_Refresh(Spleef.this.world, Spleef.this.X_Here, Spleef.this.Z_Here, Spleef.this.BorderHeight, Spleef.this.AreaLength);
            }
        }
    }

    public class Spleef_P_Teleport
    implements Runnable {
        @Override
        public void run() {
            Spleef.this.arena.setJoinReady(false);
            for (Player p : Spleef.this.arena.getPlayers()) {
                if (Spleef.this.arena.getPlayers().contains(p) && Spleef.this.arena.getInLobby().contains(p) && Spleef.this.arena.getJoinLater().contains(p)) continue;
                if (Spleef.this.arena.getPlayers().contains(p)) {
                    Spleef.this.arena.removePlayer(p);
                }
                if (Spleef.this.arena.getInLobby().contains(p)) {
                    Spleef.this.arena.removeInLobby(p);
                }
                if (Spleef.this.arena.getJoinLater().contains(p)) {
                    Spleef.this.arena.removeJoinLater(p);
                }
                Spleef.this.arena.getFct().RestorePlayerLocation(p);
                Spleef.this.arena.getFct().RestorePlayerInventory(p);
            }
            Spleef.this.Players_Teleport();
            Spleef.this.arena.setBlockTP(true);
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 */
package Download_Fritz.lavasurvival;

import Download_Fritz.lavasurvival.Arena;
import Download_Fritz.lavasurvival.Functions;
import bukkit.Download_Fritz.lavasurvival.LavaSurvival;
import java.util.List;
import java.util.Random;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class Random_Spawn
implements Runnable {
    int X_Here;
    int Z_Here;
    int Delay_Time;
    int AreaLength;
    int BorderHeight;
    World world;
    LavaSurvival plugin;
    Random randomGenerator = new Random();
    List<Player> players;
    Player player;
    String gamemode;
    Functions fct;
    Arena arena;

    public Random_Spawn(Functions fct, Arena arena, LavaSurvival instance) {
        this.plugin = instance;
        this.fct = fct;
        this.arena = arena;
        this.X_Here = arena.getX();
        this.Z_Here = arena.getZ();
        this.AreaLength = arena.getLength();
        this.BorderHeight = arena.getHeight();
        this.world = arena.getWorld();
        this.players = arena.getPlayers();
        this.gamemode = arena.getGameMode();
        this.Delay_Time = this.gamemode == "normal" ? LavaSurvival.Delay_Time * 20 : 0;
    }

    @Override
    public void run() {
        int rnd_Z;
        int rnd_X;
        int rnd2;
        int rnd1;
        int i;
        this.arena.setJoinReady(false);
        this.Players_Teleport(this.players);
        this.arena.setBlockTP(true);
        Random randomGenerator = new Random();
        if (this.AreaLength < 6) {
            i = 1;
            while (i <= this.AreaLength / 3) {
                rnd1 = randomGenerator.nextInt(this.AreaLength);
                rnd2 = randomGenerator.nextInt(this.AreaLength);
                rnd_X = this.X_Here - 2 + rnd1;
                rnd_Z = this.Z_Here - 1 + rnd2;
                this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new LavaSpawn(this.world, rnd_X, rnd_Z), (long)this.Delay_Time + (long)i * 100L);
                ++i;
            }
        }
        if (this.AreaLength >= 6 && this.AreaLength < 15) {
            i = 1;
            while (i <= this.AreaLength / 4) {
                rnd1 = randomGenerator.nextInt(this.AreaLength);
                rnd2 = randomGenerator.nextInt(this.AreaLength);
                rnd_X = this.X_Here - 2 + rnd1;
                rnd_Z = this.Z_Here - 1 + rnd2;
                this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new LavaSpawn(this.world, rnd_X, rnd_Z), (long)this.Delay_Time + (long)i * 100L);
                ++i;
            }
        }
        if (this.AreaLength >= 15) {
            i = 1;
            while (i <= this.AreaLength / 5) {
                rnd1 = randomGenerator.nextInt(this.AreaLength);
                rnd2 = randomGenerator.nextInt(this.AreaLength);
                rnd_X = this.X_Here - 2 + rnd1;
                rnd_Z = this.Z_Here - 1 + rnd2;
                this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new LavaSpawn(this.world, rnd_X, rnd_Z), (long)this.Delay_Time + (long)i * 100L);
                ++i;
            }
        }
    }

    public void Players_Teleport(List<Player> players) {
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
        int i = 0;
        while (i < players.size()) {
            this.player = players.get(i);
            if (this.arena.getInLobby().contains(this.player)) {
                this.arena.removeInLobby(this.player);
            }
            this.player.teleport(bl.getLocation());
            this.player.setHealth(20);
            if (this.gamemode == "fastest") {
                if (this.arena.getW_Boys().contains(this.player)) {
                    int water = this.player.getInventory().firstEmpty();
                    this.player.getInventory().setItem(water, new ItemStack(9, 3));
                    int bucket = this.player.getInventory().firstEmpty();
                    this.player.getInventory().setItem(bucket, new ItemStack(325, 1));
                }
                if (this.arena.getT_Boys().contains(players.get(i))) {
                    int shovel = this.player.getInventory().firstEmpty();
                    this.player.getInventory().setItem(shovel, new ItemStack(273, 1));
                    int pickaxe = this.player.getInventory().firstEmpty();
                    this.player.getInventory().setItem(pickaxe, new ItemStack(270, 1));
                }
                if (this.arena.getL_Boys().contains(players.get(i))) {
                    int lazuli = this.player.getInventory().firstEmpty();
                    this.player.getInventory().setItem(lazuli, new ItemStack(22, 5));
                }
                if (this.arena.getTNT_Boys().contains(players.get(i))) {
                    int tnt = this.player.getInventory().firstEmpty();
                    this.player.getInventory().setItem(tnt, new ItemStack(46, 3));
                }
            }
            if (this.gamemode != "normal") {
                int torch = this.player.getInventory().firstEmpty();
                this.player.getInventory().setItem(torch, new ItemStack(50, 9));
            }
            ++i;
        }
    }

    public class LavaSpawn
    implements Runnable {
        private int rnd_X;
        private int rnd_Z;
        private World wo;

        public LavaSpawn(World wo, int rnd_X, int rnd_Z) {
            this.rnd_X = rnd_X;
            this.rnd_Z = rnd_Z;
            this.wo = wo;
        }

        @Override
        public void run() {
            this.wo.getBlockAt(this.rnd_X, Random_Spawn.this.BorderHeight - 1, this.rnd_Z).setTypeId(10);
        }
    }
}


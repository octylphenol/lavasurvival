/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 */
package Download_Fritz.lavasurvival.modes;

import Download_Fritz.lavasurvival.Arena;
import Download_Fritz.lavasurvival.Functions;
import Download_Fritz.lavasurvival.Volume_Border_File;
import bukkit.Download_Fritz.lavasurvival.LavaSurvival;
import java.util.HashMap;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class Push {
    LavaSurvival plugin;
    Player player;
    World world;
    int BorderHeight;
    int AreaLength;
    int X_Here;
    int Z_Here;
    int Level = 0;
    int y;
    int H;
    int Raise_Task;
    int Shrink_Task;
    float factor;
    public static HashMap<Player, Integer> lives = new HashMap();
    static Volume_Border_File Push_File;
    public static Block Anker;
    Functions fct;
    String Difficulty;
    Arena arena;

    public Push(Functions fct, LavaSurvival instance, Arena arena, String Difficulty) {
        this.fct = fct;
        this.plugin = instance;
        this.arena = arena;
        this.world = arena.getWorld();
        this.BorderHeight = arena.getHeight();
        this.AreaLength = arena.getLength();
        this.X_Here = arena.getX();
        this.Z_Here = arena.getZ();
        this.Difficulty = Difficulty;
        int center_x = (int)((double)(this.X_Here - 2) + (double)this.AreaLength * 0.5);
        int center_z = (int)((double)(this.Z_Here - 1) + (double)this.AreaLength * 0.5);
        Anker = this.world.getBlockAt(new Location(this.world, (double)center_x, (double)(this.BorderHeight - 4), (double)center_z));
        if (Difficulty.equalsIgnoreCase("easy")) {
            this.factor = 1.3f;
        }
        if (Difficulty.equalsIgnoreCase("normal")) {
            this.factor = 1.0f;
        }
        if (Difficulty.equalsIgnoreCase("hard")) {
            this.factor = 0.7f;
        }
        this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Push_P_Teleport(), 450L);
        this.plugin.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)this.plugin, (Runnable)new Player_Check(), 550L, 60L);
        this.Raise_Task = this.plugin.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)this.plugin, (Runnable)new Lava_Raise(), 100L, (long)(300.0f * this.factor));
        this.makeField();
        this.plugin.getServer().broadcastMessage(ChatColor.GRAY + "The game starts in 30 seconds.");
    }

    public void Fill_Hashmap() {
        lives.clear();
        int i = 0;
        while (i < this.arena.getPlayers().size()) {
            Player player = this.arena.getPlayers().get(i);
            lives.put(player, 20);
            ++i;
        }
    }

    private void makeField() {
        Block bl;
        int j;
        this.y = this.BorderHeight - 20;
        int i = this.BorderHeight;
        while (i >= this.y) {
            int j2 = this.X_Here - 2;
            while (j2 < this.X_Here - 2 + this.AreaLength) {
                int k = this.Z_Here - 1;
                while (k < this.Z_Here - 1 + this.AreaLength) {
                    Block blk = this.world.getBlockAt(j2, i, k);
                    blk.setTypeId(0);
                    ++k;
                }
                ++j2;
            }
            --i;
        }
        int counter = 0;
        int i2 = this.y;
        while (i2 < this.BorderHeight - 5) {
            j = this.X_Here - 2 + counter;
            while (j < this.X_Here - 2 + this.AreaLength - counter) {
                int k = this.Z_Here - 1 + counter;
                while (k < this.Z_Here - 1 + this.AreaLength - counter) {
                    bl = this.world.getBlockAt(j, i2, k);
                    bl.setTypeId(3);
                    ++k;
                }
                ++j;
            }
            ++counter;
            ++i2;
        }
        counter = 0;
        i2 = this.y;
        while (i2 < this.BorderHeight - 5) {
            j = this.X_Here - 2 + counter;
            while (j < this.X_Here - 2 + this.AreaLength - counter) {
                int k = this.Z_Here - 1 + counter;
                while (k < this.Z_Here - 1 + this.AreaLength - counter) {
                    bl = this.world.getBlockAt(j, i2, k);
                    if (Functions.getFace(bl, BlockFace.UP).getTypeId() == 0) {
                        bl.setTypeId(2);
                    }
                    ++k;
                }
                ++j;
            }
            ++counter;
            ++i2;
        }
        this.saveField();
    }

    private void saveField() {
        Push_File = new Volume_Border_File(String.valueOf(this.plugin.getDataFolder().getPath()) + "/dat/Push_" + this.arena.getName() + "_Volume.data");
        Push_File.Push_saveField(this.world, this.X_Here, this.Z_Here, this.BorderHeight, this.AreaLength);
    }

    private void Players_Teleport() {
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
        while (i < this.arena.getPlayers().size()) {
            Player player = this.arena.getPlayers().get(i);
            if (this.arena.getInLobby().contains(player)) {
                this.arena.removeInLobby(player);
            }
            player.teleport(bl.getLocation());
            player.setHealth(20);
            player.getInventory().setItem(0, new ItemStack(276, 1));
            player.getInventory().setItem(1, new ItemStack(261, 1));
            player.getInventory().setItem(2, new ItemStack(280, 1));
            player.getInventory().setItem(3, new ItemStack(297, 1));
            player.getInventory().setItem(8, new ItemStack(262, 64));
            ++i;
        }
    }

    private class Lava_Raise
    implements Runnable {
        private Lava_Raise() {
        }

        @Override
        public void run() {
            Block bl;
            int k;
            int j = Push.this.X_Here - 2;
            while (j < Push.this.X_Here - 2 + Push.this.AreaLength) {
                k = Push.this.Z_Here - 1;
                while (k < Push.this.Z_Here - 1 + Push.this.AreaLength) {
                    bl = Push.this.world.getBlockAt(j, Push.this.y + Push.this.Level, k);
                    bl.setTypeId(10);
                    ++k;
                }
                ++j;
            }
            j = Push.this.X_Here - 2 + Push.this.Level;
            while (j < Push.this.X_Here - 2 + Push.this.AreaLength - Push.this.Level) {
                k = Push.this.Z_Here - 1 + Push.this.Level;
                while (k < Push.this.Z_Here - 1 + Push.this.AreaLength - Push.this.Level) {
                    bl = Push.this.world.getBlockAt(j, Push.this.y + Push.this.Level, k);
                    bl.setTypeId(3);
                    ++k;
                }
                ++j;
            }
            if (Push.this.y + Push.this.Level < Push.this.BorderHeight - 6) {
                ++Push.this.Level;
            } else {
                Push.this.plugin.getServer().getScheduler().cancelTask(Push.this.Raise_Task);
                Push.this.H = Push.this.Level;
                Push.this.Shrink_Task = Push.this.plugin.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)Push.this.plugin, (Runnable)new Lava_Shrink(), 1L, (long)(350.0f * Push.this.factor));
            }
        }
    }

    private class Lava_Shrink
    implements Runnable {
        private Lava_Shrink() {
        }

        @Override
        public void run() {
            if (Math.abs(2 * Push.this.Level - Push.this.AreaLength) >= 6) {
                int i = Push.this.y;
                while (i <= Push.this.y + Push.this.H) {
                    Block bl;
                    int j = Push.this.X_Here - 2 + Push.this.Level;
                    while (j <= Push.this.X_Here - 2 + Push.this.AreaLength - Push.this.Level) {
                        bl = Push.this.world.getBlockAt(j, i, Push.this.Z_Here - 1 + Push.this.Level);
                        bl.setTypeId(10);
                        ++j;
                    }
                    j = Push.this.X_Here - 2 + Push.this.Level;
                    while (j <= Push.this.X_Here - 2 + Push.this.AreaLength - Push.this.Level) {
                        bl = Push.this.world.getBlockAt(j, i, Push.this.Z_Here - 1 + Push.this.AreaLength - Push.this.Level);
                        bl.setTypeId(10);
                        ++j;
                    }
                    int k = Push.this.Z_Here - 1 + Push.this.Level;
                    while (k <= Push.this.Z_Here - 1 + Push.this.AreaLength - Push.this.Level) {
                        bl = Push.this.world.getBlockAt(Push.this.X_Here - 2 + Push.this.Level, i, k);
                        bl.setTypeId(10);
                        ++k;
                    }
                    k = Push.this.Z_Here - 1 + Push.this.Level;
                    while (k <= Push.this.Z_Here - 1 + Push.this.AreaLength - Push.this.Level) {
                        bl = Push.this.world.getBlockAt(Push.this.X_Here - 2 + Push.this.AreaLength - Push.this.Level, i, k);
                        bl.setTypeId(10);
                        ++k;
                    }
                    ++i;
                }
                if (Math.abs(2 * Push.this.Level - Push.this.AreaLength) == 6) {
                    Push.this.plugin.getServer().broadcastMessage(ChatColor.YELLOW + "SHOWDOWN !!!");
                }
                ++Push.this.Level;
            } else {
                Push.this.plugin.getServer().getScheduler().cancelTask(Push.this.Shrink_Task);
            }
        }
    }

    private class Player_Check
    implements Runnable {
        private Player_Check() {
        }

        @Override
        public void run() {
            if (Push.this.arena.getInLobby().size() == Push.this.arena.getPlayers().size() - 1) {
                Player player = null;
                int x = 0;
                while (x < Push.this.arena.getPlayers().size()) {
                    if (!Push.this.arena.getInLobby().contains(Push.this.arena.getPlayers().get(x))) {
                        player = Push.this.arena.getPlayers().get(x);
                        break;
                    }
                    ++x;
                }
                Push.this.plugin.getServer().getScheduler().cancelTasks((Plugin)Push.this.plugin);
                Push.this.plugin.getServer().broadcastMessage(ChatColor.GREEN + "WE HAVE A WINNER !!!");
                Push.this.plugin.getServer().broadcastMessage(ChatColor.RED + player.getDisplayName() + ChatColor.YELLOW + " has pushed all players into the lava.");
                Push.this.plugin.getServer().broadcastMessage(ChatColor.GRAY + "Congratulations " + player.getDisplayName() + " ;)");
                int center_x = (int)((double)(Push.this.X_Here - 2) + (double)Push.this.AreaLength * 0.5);
                int center_z = (int)((double)(Push.this.Z_Here - 1) + (double)Push.this.AreaLength * 0.5);
                Push.this.arena.setBlockTP(false);
                player.teleport(new Location(Push.this.world, (double)center_x, (double)(Push.this.BorderHeight + 4), (double)center_z));
                LavaSurvival.scores.Add_Score(player);
                Push.this.plugin.addMoney(player, Push.this.arena, Push.this.arena.getPlayers().size() * 100 - Push.this.arena.getPayToPlay());
                Functions.No_Fire(Push.this.plugin, player);
                lives.clear();
                Push.this.arena.setJoinReady(true);
                Push.this.arena.setGameMode("none");
                Push.this.arena.setPayToPlay(0);
                Push.this.arena.clearPlayerPayToPlay();
                Push_File.Push_Refresh(Push.this.world, Push.this.X_Here, Push.this.Z_Here, Push.this.BorderHeight, Push.this.AreaLength);
            }
        }
    }

    private class Push_P_Teleport
    implements Runnable {
        private Push_P_Teleport() {
        }

        @Override
        public void run() {
            Push.this.Fill_Hashmap();
            Push.this.arena.setJoinReady(false);
            for (Player p : Push.this.arena.getPlayers()) {
                if (Push.this.arena.getPlayers().contains(p) && Push.this.arena.getInLobby().contains(p) && Push.this.arena.getJoinLater().contains(p)) continue;
                if (Push.this.arena.getPlayers().contains(p)) {
                    Push.this.arena.removePlayer(p);
                }
                if (Push.this.arena.getInLobby().contains(p)) {
                    Push.this.arena.removeInLobby(p);
                }
                if (Push.this.arena.getJoinLater().contains(p)) {
                    Push.this.arena.removeJoinLater(p);
                }
                Push.this.arena.getFct().RestorePlayerLocation(p);
                Push.this.arena.getFct().RestorePlayerInventory(p);
            }
            Push.this.Players_Teleport();
            Push.this.arena.setBlockTP(true);
        }
    }
}


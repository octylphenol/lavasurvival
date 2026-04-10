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
import Download_Fritz.lavasurvival.Random_Spawn;
import bukkit.Download_Fritz.lavasurvival.LavaSurvival;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class Fastest
implements Runnable {
    LavaSurvival plugin;
    Player player;
    Player senderPlayer;
    World world;
    int BorderHeight;
    int AreaLength;
    int X_Here;
    int Z_Here;
    static int Treasures_Found = 0;
    int Treasure_Hight = 20;
    float factor;
    boolean Loose = false;
    int[] TimeTable;
    static boolean Treasure_Found = false;
    boolean Treasure_Dead = false;
    boolean Air_To_Lava;
    List<Block> Blocklist = new ArrayList<Block>();
    String gamemode = "fastest";
    Functions fct;
    String Difficulty;
    static Arena arena;

    public Fastest(Functions fct, LavaSurvival instance, Arena arena, boolean Air_To_Lava, String Difficulty, Player player) {
        this.fct = fct;
        this.plugin = instance;
        Fastest.arena = arena;
        this.world = arena.getWorld();
        this.BorderHeight = arena.getHeight();
        this.AreaLength = arena.getLength();
        this.X_Here = arena.getX();
        this.Z_Here = arena.getZ();
        this.Air_To_Lava = Air_To_Lava;
        this.Difficulty = Difficulty;
        this.senderPlayer = player;
        int j = this.X_Here - 2;
        while (j < this.X_Here - 2 + this.AreaLength) {
            int k = this.Z_Here - 1;
            while (k < this.Z_Here - 1 + this.AreaLength) {
                Block Treasure = this.world.getBlockAt(j, this.Treasure_Hight, k);
                Treasure.setTypeId(41);
                ++k;
            }
            ++j;
        }
        this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, new Runnable(){

            @Override
            public void run() {
                Fastest.this.Treasure_Exam();
            }
        }, 60L);
        this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Random_Spawn(fct, arena, this.plugin), 400L);
        int[] nArray = new int[95];
        nArray[1] = 3;
        nArray[2] = 1;
        nArray[3] = 1;
        nArray[4] = 2;
        nArray[5] = 20;
        nArray[6] = 1;
        nArray[12] = 1;
        nArray[13] = 2;
        nArray[14] = 3;
        nArray[15] = 3;
        nArray[16] = 2;
        nArray[17] = 1;
        nArray[19] = 5;
        nArray[20] = 50;
        nArray[21] = 20;
        nArray[22] = 100;
        nArray[23] = 5;
        nArray[24] = 30;
        nArray[25] = 5;
        nArray[37] = 1;
        nArray[38] = 1;
        nArray[39] = 1;
        nArray[40] = 1;
        nArray[41] = 10;
        nArray[42] = 70;
        nArray[43] = 35;
        nArray[44] = 10;
        nArray[45] = 50;
        nArray[47] = 10;
        nArray[48] = 50;
        nArray[49] = 1;
        nArray[50] = 2;
        nArray[51] = 1;
        nArray[52] = 1;
        nArray[53] = 5;
        nArray[54] = 5;
        nArray[55] = 1;
        nArray[56] = 50;
        nArray[57] = 80;
        nArray[58] = 5;
        nArray[59] = 1;
        nArray[60] = 10;
        nArray[61] = 5;
        nArray[62] = 5;
        nArray[63] = 2;
        nArray[64] = 10;
        nArray[65] = 7;
        nArray[66] = 10;
        nArray[67] = 10;
        nArray[68] = 2;
        nArray[69] = 2;
        nArray[70] = 3;
        nArray[71] = 50;
        nArray[72] = 1;
        nArray[73] = 3;
        nArray[74] = 3;
        nArray[75] = 2;
        nArray[76] = 2;
        nArray[77] = 2;
        nArray[78] = 10;
        nArray[79] = 100;
        nArray[80] = 80;
        nArray[81] = 10;
        nArray[82] = 7;
        nArray[83] = 5;
        nArray[84] = 5;
        nArray[85] = 7;
        nArray[86] = 7;
        nArray[87] = 50;
        nArray[88] = 50;
        nArray[89] = 50;
        nArray[90] = 50;
        nArray[91] = 80;
        nArray[92] = 10;
        this.TimeTable = nArray;
        if (Difficulty.equalsIgnoreCase("easy")) {
            this.factor = 2.0f;
        }
        if (Difficulty.equalsIgnoreCase("normal")) {
            this.factor = 1.0f;
        }
        if (Difficulty.equalsIgnoreCase("hard")) {
            this.factor = 0.4f;
        }
        this.plugin.getServer().broadcastMessage(ChatColor.GRAY + "The game starts in 30 seconds, please choose a character.");
        this.plugin.getServer().broadcastMessage(ChatColor.GRAY + "For more informations about characters, type: /ls help chars");
    }

    @Override
    public void run() {
        if (arena.getInLobby().size() == arena.getPlayers().size()) {
            this.plugin.getServer().getScheduler().cancelTasks((Plugin)this.plugin);
            this.plugin.getServer().broadcastMessage(ChatColor.YELLOW + "Every player has died...");
            this.plugin.getServer().broadcastMessage(ChatColor.RED + "You LOOSE");
            arena.setJoinReady(true);
            arena.setStartReady(true);
            arena.setBlockTP(false);
            arena.setGameMode("none");
            arena.getVolumeFile().Reset_Volume(this.senderPlayer);
        }
        if (Treasure_Found) {
            this.plugin.getServer().getScheduler().cancelTasks((Plugin)this.plugin);
            this.plugin.getServer().broadcastMessage(ChatColor.GREEN + "You have reached and taken the treasure.");
            this.plugin.getServer().broadcastMessage(ChatColor.RED + "You won :)");
            this.plugin.getServer().broadcastMessage(ChatColor.GRAY + "You will be teleported to the surface in a moment...");
            final int center_x = (int)((double)(this.X_Here - 2) + (double)this.AreaLength * 0.5);
            final int center_z = (int)((double)(this.Z_Here - 1) + (double)this.AreaLength * 0.5);
            arena.setBlockTP(false);
            int i = 0;
            while (i < arena.getPlayers().size()) {
                if (!arena.getInLobby().contains(arena.getPlayers().get(i))) {
                    final int ii = i;
                    this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, new Runnable(){

                        @Override
                        public void run() {
                            arena.getPlayers().get(ii).teleport(new Location(Fastest.this.world, (double)center_x, (double)(Fastest.this.BorderHeight + 4), (double)center_z));
                        }
                    }, 120L);
                    Functions.No_Fire(this.plugin, arena.getPlayers().get(ii));
                }
                ++i;
            }
            arena.setJoinReady(true);
            arena.setStartReady(true);
            arena.setGameMode("none");
            arena.getVolumeFile().Reset_Volume(this.senderPlayer);
        } else if (this.Treasure_Dead) {
            this.plugin.getServer().getScheduler().cancelTasks((Plugin)this.plugin);
            this.plugin.getServer().broadcastMessage(ChatColor.YELLOW + "The Lava has reached and destroyed the Treasure.");
            this.plugin.getServer().broadcastMessage(ChatColor.RED + "You loose.");
            arena.setJoinReady(true);
            arena.setStartReady(true);
            arena.setBlockTP(false);
            arena.setGameMode("none");
            arena.getVolumeFile().Reset_Volume(this.senderPlayer);
        }
        int i = this.BorderHeight - 1;
        while (i > 2) {
            int j = this.X_Here - 2;
            while (j < this.X_Here - 2 + this.AreaLength) {
                int k = this.Z_Here - 1;
                while (k < this.Z_Here - 1 + this.AreaLength) {
                    Block bl = this.world.getBlockAt(j, i, k);
                    if (!this.Blocklist.contains(bl)) {
                        int time;
                        if (!this.Air_To_Lava) {
                            if (bl.getTypeId() != 10 && bl.getTypeId() != 11 && bl.getTypeId() != 0 && bl.getTypeId() != 7 && this.fct.Check_For_Lava(bl)) {
                                this.Blocklist.add(bl);
                                time = (int)((float)this.TimeTable[bl.getTypeId()] * this.factor);
                                this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new ToLava(bl), (long)time * 20L);
                            }
                        } else if (bl.getTypeId() != 10 && bl.getTypeId() != 11 && bl.getTypeId() != 7 && this.fct.Check_For_Lava(bl)) {
                            this.Blocklist.add(bl);
                            time = this.TimeTable[bl.getTypeId()];
                            this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new ToLava(bl), (long)time * 20L);
                        }
                    }
                    ++k;
                }
                ++j;
            }
            --i;
        }
    }

    public void Treasure_Exam() {
        boolean Treasure_Exists = false;
        int j = this.X_Here - 2;
        while (j < this.X_Here - 2 + this.AreaLength) {
            int k = this.Z_Here - 1;
            while (k < this.Z_Here - 1 + this.AreaLength) {
                Block T = this.world.getBlockAt(j, this.Treasure_Hight, k);
                if (T.getTypeId() != 10 && T.getTypeId() != 11) {
                    Treasure_Exists = true;
                }
                ++k;
            }
            ++j;
        }
        if (!Treasure_Exists) {
            this.Treasure_Dead = true;
        }
    }

    public static void Treasure_Mine() {
        if (++Treasures_Found == arena.getPlayers().size() && Treasures_Found != 0) {
            Treasure_Found = true;
        }
    }

    public class ToLava
    implements Runnable {
        Block bl;

        public ToLava(Block bl) {
            this.bl = bl;
        }

        @Override
        public void run() {
            this.bl.setTypeId(10);
            Fastest.this.Blocklist.remove(this.bl);
        }
    }
}


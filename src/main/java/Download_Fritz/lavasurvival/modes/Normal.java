/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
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
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class Normal
implements Runnable {
    LavaSurvival plugin;
    Player player;
    Player senderPlayer;
    World world;
    int BorderHeight;
    int AreaLength;
    int X_Here;
    int Z_Here;
    int Delay_Time;
    float factor;
    List<Block> Blocklist = new ArrayList<Block>();
    int[] TimeTable;
    boolean Air_To_Lava;
    Functions fct;
    String Difficulty;
    Arena arena;

    public Normal(Functions fct, LavaSurvival instance, Arena arena, boolean Air_To_Lava, String Difficulty, Player player) {
        this.fct = fct;
        this.plugin = instance;
        this.arena = arena;
        this.X_Here = arena.getX();
        this.Z_Here = arena.getZ();
        this.world = arena.getWorld();
        this.BorderHeight = arena.getHeight();
        this.AreaLength = arena.getLength();
        this.Air_To_Lava = Air_To_Lava;
        this.Difficulty = Difficulty;
        this.Delay_Time = LavaSurvival.Delay_Time;
        this.senderPlayer = player;
        this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Random_Spawn(fct, arena, this.plugin), 400L);
        int[] nArray = new int[95];
        nArray[0] = 7;
        nArray[1] = 35;
        nArray[2] = 15;
        nArray[3] = 15;
        nArray[4] = 30;
        nArray[5] = 20;
        nArray[6] = 1;
        nArray[12] = 12;
        nArray[13] = 15;
        nArray[14] = 35;
        nArray[15] = 30;
        nArray[16] = 25;
        nArray[17] = 3;
        nArray[18] = 2;
        nArray[19] = 5;
        nArray[20] = 50;
        nArray[21] = 20;
        nArray[22] = 20;
        nArray[23] = 5;
        nArray[24] = 30;
        nArray[25] = 5;
        nArray[37] = 1;
        nArray[38] = 1;
        nArray[39] = 1;
        nArray[40] = 1;
        nArray[41] = 80;
        nArray[42] = 70;
        nArray[43] = 35;
        nArray[44] = 10;
        nArray[45] = 50;
        nArray[47] = 10;
        nArray[48] = 50;
        nArray[49] = 160;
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
        nArray[73] = 35;
        nArray[74] = 35;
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
        nArray[92] = 100;
        this.TimeTable = nArray;
        if (Difficulty.equalsIgnoreCase("easy")) {
            this.factor = 1.4f;
        }
        if (Difficulty.equalsIgnoreCase("normal")) {
            this.factor = 1.0f;
        }
        if (Difficulty.equalsIgnoreCase("hard")) {
            this.factor = 0.3f;
        }
        this.plugin.getServer().broadcastMessage(ChatColor.GRAY + "The game starts in 30 seconds.");
        if (this.Delay_Time != 0) {
            this.plugin.getServer().broadcastMessage(ChatColor.GRAY + "--(with lava delay time: " + this.Delay_Time + ChatColor.GRAY + " sec.)");
        }
    }

    @Override
    public void run() {
        if (this.arena.getPlayers().size() == 0 || this.arena.getInLobby().size() == this.arena.getPlayers().size()) {
            this.plugin.getServer().getScheduler().cancelTasks((Plugin)this.plugin);
            this.plugin.getServer().broadcastMessage(ChatColor.YELLOW + "Every player has died...");
            this.arena.setJoinReady(true);
            this.arena.setStartReady(true);
            this.arena.setBlockTP(false);
            this.arena.setGameMode("none");
            this.arena.getVolumeFile().Reset_Volume(this.senderPlayer);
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

    private class ToLava
    implements Runnable {
        Block bl;

        private ToLava(Block bl) {
            this.bl = bl;
        }

        @Override
        public void run() {
            this.bl.setTypeId(10);
            Normal.this.Blocklist.remove(this.bl);
        }
    }
}


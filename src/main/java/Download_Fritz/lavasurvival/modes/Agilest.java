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
import bukkit.Download_Fritz.lavasurvival.LavaSurvival;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class Agilest
implements Runnable {
    LavaSurvival plugin;
    Player player;
    Player senderPlayer;
    World world;
    int BorderHeight;
    int AreaLength;
    int X_Here;
    int Z_Here;
    int average;
    int H;
    float factor;
    public static int Blocks_Found;
    int[] TimeTable;
    List<Block> Blocklist = new ArrayList<Block>();
    boolean Air_To_Lava = false;
    Functions fct;
    String Difficulty;
    Arena arena;

    public Agilest(Functions fct, LavaSurvival instance, Arena arena, String Difficulty, Player player) {
        this.fct = fct;
        this.plugin = instance;
        this.arena = arena;
        this.world = arena.getWorld();
        this.BorderHeight = arena.getHeight();
        this.AreaLength = arena.getLength();
        this.X_Here = arena.getX();
        this.Z_Here = arena.getZ();
        this.Difficulty = Difficulty;
        this.senderPlayer = player;
        Blocks_Found = 0;
        this.setSpecialBlocks();
        this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new Agile_Random_Spawn(), 400L);
        int[] nArray = new int[95];
        nArray[0] = 7;
        nArray[1] = 40;
        nArray[2] = 20;
        nArray[3] = 20;
        nArray[4] = 25;
        nArray[5] = 20;
        nArray[6] = 1;
        nArray[12] = 12;
        nArray[13] = 15;
        nArray[14] = 40;
        nArray[15] = 35;
        nArray[16] = 30;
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
        nArray[41] = 90;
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
            this.factor = 0.4f;
        }
        this.plugin.getServer().broadcastMessage(ChatColor.GRAY + "The game starts in 30 seconds.");
    }

    @Override
    public void run() {
        if (Blocks_Found == 10) {
            this.plugin.getServer().getScheduler().cancelTasks((Plugin)this.plugin);
            this.plugin.getServer().broadcastMessage("");
            this.plugin.getServer().broadcastMessage(ChatColor.GREEN + "You have gathered all the blocks");
            this.plugin.getServer().broadcastMessage(ChatColor.RED + "You won :)");
            this.plugin.getServer().broadcastMessage(ChatColor.GRAY + "You will be teleported to the surface in a moment...");
            final int center_x = (int)((double)(this.X_Here - 2) + (double)this.AreaLength * 0.5);
            final int center_z = (int)((double)(this.Z_Here - 1) + (double)this.AreaLength * 0.5);
            this.arena.setBlockTP(false);
            int i = 0;
            while (i < this.arena.getPlayers().size()) {
                if (!this.arena.getInLobby().contains(this.arena.getPlayers().get(i))) {
                    final int ii = i;
                    this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, new Runnable(){

                        @Override
                        public void run() {
                            Agilest.this.arena.getPlayers().get(ii).teleport(new Location(Agilest.this.world, (double)center_x, (double)(Agilest.this.BorderHeight + 4), (double)center_z));
                        }
                    }, 160L);
                    Functions.No_Fire(this.plugin, this.arena.getPlayers().get(ii));
                }
                ++i;
            }
            this.arena.setJoinReady(true);
            this.arena.setStartReady(true);
            this.arena.setGameMode("none");
            this.arena.getVolumeFile().Reset_Volume(this.senderPlayer);
        }
        if (this.arena.getInLobby().size() == this.arena.getPlayers().size()) {
            this.plugin.getServer().getScheduler().cancelTasks((Plugin)this.plugin);
            this.plugin.getServer().broadcastMessage("");
            this.plugin.getServer().broadcastMessage(ChatColor.YELLOW + "Every player has died...");
            this.plugin.getServer().broadcastMessage(ChatColor.RED + "You LOOSE");
            this.arena.setJoinReady(true);
            this.arena.setStartReady(true);
            this.arena.setBlockTP(false);
            this.arena.setGameMode("none");
            this.arena.getVolumeFile().Reset_Volume(this.senderPlayer);
        }
        int i = this.BorderHeight - 1;
        while (i > 1) {
            int j = this.X_Here - 2;
            while (j < this.X_Here - 2 + this.AreaLength) {
                int k = this.Z_Here - 1;
                while (k < this.Z_Here - 1 + this.AreaLength) {
                    Block bl = this.world.getBlockAt(j, i, k);
                    if (!this.Blocklist.contains(bl)) {
                        int time;
                        if (!this.Air_To_Lava) {
                            if (bl.getTypeId() != 10 && bl.getTypeId() != 11 && bl.getTypeId() != 0 && bl.getTypeId() != 7) {
                                if (this.fct.Check_For_Lava(bl)) {
                                    this.Blocklist.add(bl);
                                    time = (int)((float)this.TimeTable[bl.getTypeId()] * this.factor);
                                    this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, (Runnable)new ToLava(bl), (long)time * 20L);
                                }
                                bl.getY();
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

    public void setSpecialBlocks() {
        boolean ground = false;
        Block bl = this.world.getBlockAt((int)((double)(this.X_Here - 2) + (double)this.AreaLength * 0.5), this.BorderHeight, (int)((double)(this.Z_Here - 1) + (double)this.AreaLength * 0.5));
        Block down = Functions.getFace(bl, BlockFace.DOWN);
        if (down.getTypeId() == 0) {
            while (!ground) {
                if (down.getTypeId() != 0) {
                    ground = true;
                    continue;
                }
                down = Functions.getFace(down, BlockFace.DOWN);
            }
            if (down.getTypeId() == 18) {
                boolean noTree = false;
                while (!noTree) {
                    if (down.getTypeId() != 18 && down.getTypeId() != 17 && down.getTypeId() != 0) {
                        noTree = true;
                        continue;
                    }
                    down = Functions.getFace(down, BlockFace.DOWN);
                }
            }
            this.H = down.getY() - 2;
        } else {
            this.H = this.BorderHeight - 2;
        }
        int BlockCount = 0;
        int i = down.getY();
        while (i > 4) {
            int j = this.X_Here - 2;
            while (j < this.X_Here - 2 + this.AreaLength) {
                int k = this.Z_Here - 1;
                while (k < this.Z_Here - 1 + this.AreaLength) {
                    Block blk = this.world.getBlockAt(j, i, k);
                    if (blk.getTypeId() != 0) {
                        ++BlockCount;
                    }
                    ++k;
                }
                ++j;
            }
            --i;
        }
        this.average = BlockCount / this.arena.getPlayers().size();
        Random randomGenerator = new Random();
        int dif_g = this.Difficulty.equalsIgnoreCase("easy") ? 90 : (this.Difficulty.equalsIgnoreCase("normal") ? 140 : 190);
        int i2 = 0;
        while (i2 < this.average / dif_g) {
            int rnd3;
            int rnd_Z;
            int rnd_Y;
            int rnd1 = randomGenerator.nextInt(this.H - 5);
            int rnd2 = randomGenerator.nextInt(this.AreaLength);
            int rnd_X = this.X_Here - 2 + rnd2;
            Block blc = this.world.getBlockAt(rnd_X, rnd_Y = 5 + rnd1, rnd_Z = this.Z_Here - 1 + (rnd3 = randomGenerator.nextInt(this.AreaLength)));
            if (this.fct.Check_Relatives(blc, 41) || blc.getTypeId() == 0) {
                rnd1 = randomGenerator.nextInt(this.H - 5);
                rnd2 = randomGenerator.nextInt(this.AreaLength);
                rnd3 = randomGenerator.nextInt(this.AreaLength);
                rnd_Y = 7 + rnd1;
                rnd_X = this.X_Here - 2 + rnd2;
                rnd_Z = this.Z_Here - 1 + rnd3;
                blc = this.world.getBlockAt(rnd_X, rnd_Y, rnd_Z);
            }
            blc.setTypeId(41);
            ++i2;
        }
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
        int i = 0;
        while (i < this.arena.getPlayers().size()) {
            Player player = this.arena.getPlayers().get(i);
            if (this.arena.getInLobby().contains(player)) {
                this.arena.removeInLobby(player);
            }
            player.teleport(bl.getLocation());
            player.setHealth(20);
            int pickaxe = player.getInventory().firstEmpty();
            player.getInventory().setItem(pickaxe, new ItemStack(257, 2));
            int torch = player.getInventory().firstEmpty();
            player.getInventory().setItem(torch, new ItemStack(50, 64));
            int shovel = player.getInventory().firstEmpty();
            player.getInventory().setItem(shovel, new ItemStack(256, 1));
            int bread = player.getInventory().firstEmpty();
            player.getInventory().setItem(bread, new ItemStack(297, 1));
            ++i;
        }
    }

    public class Agile_Random_Spawn
    implements Runnable {
        Random randomGenerator = new Random();
        List<Player> players;

        @Override
        public void run() {
            Agilest.this.arena.setJoinReady(false);
            Agilest.this.Players_Teleport();
            Agilest.this.arena.setBlockTP(true);
            int dif_l = Agilest.this.Difficulty.equalsIgnoreCase("easy") ? 840 : (Agilest.this.Difficulty.equalsIgnoreCase("normal") ? 790 : 740);
            int i = 0;
            while (i < Agilest.this.average / dif_l) {
                int rnd3;
                int rnd_Z;
                int rnd_Y;
                int rnd1 = this.randomGenerator.nextInt(Agilest.this.H - 5);
                int rnd2 = this.randomGenerator.nextInt(Agilest.this.AreaLength);
                int rnd_X = Agilest.this.X_Here - 2 + rnd2;
                Block blc = Agilest.this.world.getBlockAt(rnd_X, rnd_Y = 5 + rnd1, rnd_Z = Agilest.this.Z_Here - 1 + (rnd3 = this.randomGenerator.nextInt(Agilest.this.AreaLength)));
                if (Agilest.this.fct.Check_Relatives(blc, 10)) {
                    rnd1 = this.randomGenerator.nextInt(Agilest.this.H - 5);
                    rnd2 = this.randomGenerator.nextInt(Agilest.this.AreaLength);
                    rnd3 = this.randomGenerator.nextInt(Agilest.this.AreaLength);
                    rnd_Y = 6 + rnd1;
                    rnd_X = Agilest.this.X_Here - 2 + rnd2;
                    rnd_Z = Agilest.this.Z_Here - 1 + rnd3;
                    blc = Agilest.this.world.getBlockAt(rnd_X, rnd_Y, rnd_Z);
                }
                blc.setTypeId(10);
                ++i;
            }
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
            Agilest.this.Blocklist.remove(this.bl);
        }
    }
}


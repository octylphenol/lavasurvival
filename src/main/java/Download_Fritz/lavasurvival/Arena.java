/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.World
 *  org.bukkit.entity.Player
 */
package Download_Fritz.lavasurvival;

import Download_Fritz.lavasurvival.Functions;
import Download_Fritz.lavasurvival.Volume_Border_File;
import bukkit.Download_Fritz.lavasurvival.LavaSurvival;
// import com.nijikokun.register.payment.Methods;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.ChatColor;
import org.bukkit.World;
import org.bukkit.entity.Player;

public class Arena {
    protected String name;
    protected int AreaLength = 0;
    protected int BorderHeight = 0;
    protected int X_Here = 0;
    protected int Y_Here = 0;
    protected int Z_Here = 0;
    protected World world;
    protected Volume_Border_File Volume_Border_File;
    protected Volume_Border_File Volume_File;
    protected LavaSurvival plugin;
    protected boolean start_ready = false;
    protected boolean join_ready = false;
    protected boolean block_tp = false;
    protected Functions fct;
    protected String game_mode = "none";
    protected List<Player> players = new ArrayList<Player>();
    protected List<Player> In_Lobby = new ArrayList<Player>();
    protected List<Player> Join_Later = new ArrayList<Player>();
    protected List<Player> Can_Char = new ArrayList<Player>();
    protected List<Player> W_Boys = new ArrayList<Player>();
    protected List<Player> T_Boys = new ArrayList<Player>();
    protected List<Player> L_Boys = new ArrayList<Player>();
    protected List<Player> TNT_Boys = new ArrayList<Player>();
    protected int payToPlay = 0;
    protected List<Player> playersPayToPlay = new ArrayList<Player>();

    public Arena(String name, int AreaLength, int BorderHeight, int X_Here, int Y_Here, int Z_Here, World world, LavaSurvival plugin) {
        this.name = name;
        this.AreaLength = AreaLength;
        this.BorderHeight = BorderHeight;
        this.X_Here = X_Here;
        this.Y_Here = Y_Here;
        this.Z_Here = Z_Here;
        this.world = world;
        this.fct = new Functions(plugin, world, BorderHeight, AreaLength, X_Here, Z_Here);
        this.Volume_Border_File = new Volume_Border_File(String.valueOf(plugin.getDataFolder().getPath()) + "/dat/borders_" + this.getName() + ".data");
        this.Volume_File = new Volume_Border_File(String.valueOf(plugin.getDataFolder().getPath()) + "/dat/innerVolume_" + this.getName() + ".data");
    }

    public String getName() {
        return this.name;
    }

    public int getHeight() {
        return this.BorderHeight;
    }

    public int getLength() {
        return this.AreaLength;
    }

    public int getX() {
        return this.X_Here;
    }

    public int getY() {
        return this.Y_Here;
    }

    public int getZ() {
        return this.Z_Here;
    }

    public World getWorld() {
        return this.world;
    }

    public Volume_Border_File getVolumeFile() {
        return this.Volume_File;
    }

    public Volume_Border_File getVolumeBorderFile() {
        return this.Volume_Border_File;
    }

    public boolean isActive() {
        return LavaSurvival.activeArenaList.contains(this);
    }

    public String getGameMode() {
        return this.game_mode;
    }

    public void setGameMode(String mode) {
        this.game_mode = mode;
    }

    public boolean getJoinReady() {
        return this.join_ready;
    }

    public void setJoinReady(boolean bool) {
        this.join_ready = bool;
    }

    public boolean getStartReady() {
        return this.start_ready;
    }

    public void setStartReady(boolean bool) {
        this.start_ready = bool;
    }

    public void addPlayer(Player player) {
        this.players.add(player);
    }

    public List<Player> getPlayers() {
        return this.players;
    }

    public List<Player> getInLobby() {
        return this.In_Lobby;
    }

    public void addToLobby(Player player) {
        if (!this.In_Lobby.contains(player)) {
            this.In_Lobby.add(player);
        }
    }

    public void addToCanChoose(Player player) {
        if (!this.Can_Char.contains(player)) {
            this.Can_Char.add(player);
        }
    }

    public void clearLobby() {
        this.In_Lobby.clear();
    }

    public void clearPlayers() {
        this.players.clear();
    }

    public boolean canChoose(Player player) {
        return this.Can_Char.contains(player);
    }

    public boolean setPlayerType(Player player, String type) {
        if (!this.players.contains(player)) {
            return false;
        }
        if (type.equals("w")) {
            this.W_Boys.add(player);
            this.Can_Char.remove(player);
            return true;
        }
        if (type.equals("t")) {
            this.T_Boys.add(player);
            this.Can_Char.remove(player);
            return true;
        }
        if (type.equals("l")) {
            this.L_Boys.add(player);
            this.Can_Char.remove(player);
            return true;
        }
        if (type.equals("tnt")) {
            this.TNT_Boys.add(player);
            this.Can_Char.remove(player);
            return true;
        }
        return false;
    }

    public void addJoinLater(Player player) {
        if (!this.Join_Later.contains(player)) {
            this.Join_Later.add(player);
        }
    }

    public void removeJoinLater(Player player) {
        this.Join_Later.remove(player);
    }

    public List<Player> getJoinLater() {
        return this.Join_Later;
    }

    public void clearJoinLater() {
        this.Join_Later.clear();
    }

    public void removePlayer(Player player) {
        if (this.players.contains(player)) {
            this.players.remove(player);
        }
    }

    public void removeInLobby(Player player) {
        if (this.In_Lobby.contains(player)) {
            this.In_Lobby.remove(player);
        }
    }

    public List<Player> getW_Boys() {
        return this.W_Boys;
    }

    public List<Player> getT_Boys() {
        return this.T_Boys;
    }

    public List<Player> getL_Boys() {
        return this.L_Boys;
    }

    public List<Player> getTNT_Boys() {
        return this.TNT_Boys;
    }

    public boolean getBlockTP() {
        return this.block_tp;
    }

    public void setBlockTP(boolean bool) {
        this.block_tp = bool;
    }

    public Functions getFct() {
        return this.fct;
    }

    public int getPayToPlay() {
        return this.payToPlay;
    }

    public void setPayToPlay(int amount) {
        this.payToPlay = amount;
    }

    public List<Player> getPlayersPayToPlay() {
        return this.playersPayToPlay;
    }

    public void addPlayerPayToPlay(Player player) {
        this.playersPayToPlay.add(player);
    }

    public void clearPlayerPayToPlay() {
        this.playersPayToPlay.clear();
    }

    public void sendPlayersPay() {
        if (this.plugin.ecoAvailable) {
            for (Player p : this.players) {
                p.sendMessage(ChatColor.RED + "You need to pay " + ChatColor.YELLOW + this.payToPlay + ChatColor.RED + " to play.");
                p.sendMessage(ChatColor.YELLOW + "Of course you will get a 'little' money-reward if you win ;)");
                p.sendMessage(ChatColor.GRAY + "Type '/ls accept' to pay or '/ls deny' to leave. If you don't react, you will get kicked out of the game.");
            }
        }
    }
}


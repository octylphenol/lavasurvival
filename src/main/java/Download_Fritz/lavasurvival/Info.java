/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.entity.Player
 */
package Download_Fritz.lavasurvival;

import Download_Fritz.lavasurvival.Arena;
import bukkit.Download_Fritz.lavasurvival.LavaSurvival;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class Info {
    String[] args;
    Player player;
    String topic;
    Arena arena;

    public Info(Player player, String[] args) {
        this.player = player;
        this.args = args;
    }

    public void Exe() {
        if (this.args.length == 3) {
            this.topic = this.args[1];
            this.arena = LavaSurvival.getArena(this.args[2]);
            if (this.arena == null) {
                this.player.sendMessage(ChatColor.GRAY + "You have to select an arena to use this command.");
                this.player.sendMessage(ChatColor.GRAY + "Command: /ls edit [arena name]");
                return;
            }
            if (this.topic.equalsIgnoreCase("players")) {
                String msg = "";
                int x = 0;
                while (x < this.arena.getPlayers().size()) {
                    msg = x == 0 ? this.arena.getPlayers().get(x).getName() : String.valueOf(msg) + ", " + this.arena.getPlayers().get(x).getName();
                    ++x;
                }
                this.player.sendMessage("");
                this.player.sendMessage("Arena info: " + this.arena.getName());
                this.player.sendMessage(ChatColor.GRAY + "Players: " + msg);
            } else if (this.topic.equalsIgnoreCase("game")) {
                this.player.sendMessage("");
                this.player.sendMessage("Arena info: " + this.arena.getName());
                if (!this.arena.getStartReady() && !this.arena.getJoinReady()) {
                    this.player.sendMessage(ChatColor.GRAY + "Running game: " + this.arena.getGameMode());
                } else {
                    this.player.sendMessage(ChatColor.GRAY + "No game is running.");
                }
            } else if (this.topic.equalsIgnoreCase("coords")) {
                this.player.sendMessage("");
                this.player.sendMessage("Arena info: " + this.arena.getName());
                this.player.sendMessage("coords: " + this.arena.getX() + ", " + this.arena.getY() + ", " + this.arena.getZ());
            } else if (this.topic.equalsIgnoreCase("status")) {
                this.player.sendMessage("");
                this.player.sendMessage("Arena info: " + this.arena.getName());
                if (this.arena.isActive()) {
                    if (this.arena.start_ready) {
                        this.player.sendMessage("Status: Ready to start!");
                    } else {
                        this.player.sendMessage("Status: Waiting for refresh...");
                    }
                } else {
                    this.player.sendMessage("Status: Inactive");
                }
            } else if (this.topic.equalsIgnoreCase("measure")) {
                this.player.sendMessage("");
                this.player.sendMessage("Arena info: " + this.arena.getName());
                this.player.sendMessage("Length: " + this.arena.getLength());
                this.player.sendMessage("Height: " + this.arena.getHeight());
            } else {
                this.player.sendMessage(ChatColor.GRAY + "Could not find a topic with this name, please check the help.");
                this.player.sendMessage("Topics are: coords, game, measure, players, status");
            }
        } else if (this.args.length == 2) {
            this.arena = LavaSurvival.getArena(this.args[1]);
            if (this.arena == null) {
                this.player.sendMessage(ChatColor.GRAY + "You have to select an arena to use this command.");
                this.player.sendMessage(ChatColor.GRAY + "Command: /ls edit [arena name]");
                return;
            }
            String msg = "";
            int x = 0;
            while (x < this.arena.getPlayers().size()) {
                msg = x == 0 ? this.arena.getPlayers().get(x).getName() : String.valueOf(msg) + ", " + this.arena.getPlayers().get(x).getName();
                ++x;
            }
            this.player.sendMessage("");
            this.player.sendMessage("Arena info: " + this.arena.getName());
            this.player.sendMessage(ChatColor.GRAY + "Players: " + msg);
            if (!this.arena.getStartReady() && !this.arena.getJoinReady()) {
                this.player.sendMessage(ChatColor.GRAY + "Running game: " + this.arena.getGameMode());
            } else {
                this.player.sendMessage(ChatColor.GRAY + "No game is running.");
            }
            this.player.sendMessage("coords: " + this.arena.getX() + ", " + this.arena.getY() + ", " + this.arena.getZ());
            this.player.sendMessage("Length: " + this.arena.getLength());
            this.player.sendMessage("Height: " + this.arena.getHeight());
            if (this.arena.isActive()) {
                if (this.arena.start_ready) {
                    this.player.sendMessage("Status: Ready to start!");
                } else {
                    this.player.sendMessage("Status: Waiting for refresh...");
                }
            } else {
                this.player.sendMessage("Status: Inactive");
            }
        } else {
            this.player.sendMessage("HELP:");
            this.player.sendMessage("Please pick a specific topic and use /ls info [topic] [arena name]");
            this.player.sendMessage("Topics are: coords, game, measure, players, status");
        }
    }
}


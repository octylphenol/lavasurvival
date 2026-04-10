/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.entity.Player
 */
package Download_Fritz.lavasurvival;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class Scoreboard {
    File file;
    String filename;
    Player player;
    int BorderHeight;
    public static HashMap<String, Integer> scores = new HashMap();

    public Scoreboard(String filename) {
        this.file = new File(filename);
        if (!this.file.exists()) {
            try {
                this.file.createNewFile();
            }
            catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public HashMap<String, Integer> Get_Scores() {
        return scores;
    }

    public void Add_Score(Player player) {
        this.Load_Scores();
        String pn = player.getName();
        if (scores.containsKey(pn)) {
            scores.put(pn, scores.get(pn) + 1);
        } else {
            scores.put(pn, 1);
        }
        this.Save_Scores();
    }

    public void Save_Scores() {
        BufferedWriter out = null;
        try {
            try {
                out = new BufferedWriter(new FileWriter(this.file));
                for (String Hash_Line : scores.keySet()) {
                    int playerscore = scores.get(Hash_Line);
                    String line = String.valueOf(Hash_Line) + "-" + playerscore;
                    out.write(line);
                    out.newLine();
                }
            }
            catch (IOException e) {
                this.player.sendMessage(ChatColor.RED + "Failed to save the Scores.");
                e.printStackTrace();
                try {
                    if (out != null) {
                        out.flush();
                        out.close();
                    }
                    out.close();
                }
                catch (IOException ex) {
                    this.player.sendMessage(ChatColor.RED + "Failed to close the file writer.");
                    ex.printStackTrace();
                }
            }
        }
        finally {
            try {
                if (out != null) {
                    out.flush();
                    out.close();
                }
                out.close();
            }
            catch (IOException ex) {
                this.player.sendMessage(ChatColor.RED + "Failed to close the file writer.");
                ex.printStackTrace();
            }
        }
    }

    public void Load_Scores() {
        String line = "bla";
        BufferedReader in = null;
        try {
            try {
                in = new BufferedReader(new FileReader(this.file));
                while (line != null) {
                    line = in.readLine();
                    if (line == null || line == "bla") continue;
                    String[] split = line.split("-");
                    scores.put(split[0], Integer.valueOf(split[1]));
                }
            }
            catch (NumberFormatException e) {
                e.printStackTrace();
                try {
                    in.close();
                }
                catch (IOException e2) {
                    this.player.sendMessage(ChatColor.RED + "Failed to close the file reader.");
                    e2.printStackTrace();
                }
            }
            catch (IOException e) {
                this.player.sendMessage(ChatColor.RED + "Failed to reset the Scores.");
                e.printStackTrace();
                try {
                    in.close();
                }
                catch (IOException e3) {
                    this.player.sendMessage(ChatColor.RED + "Failed to close the file reader.");
                    e3.printStackTrace();
                }
            }
        }
        finally {
            try {
                in.close();
            }
            catch (IOException e) {
                this.player.sendMessage(ChatColor.RED + "Failed to close the file reader.");
                e.printStackTrace();
            }
        }
    }
}


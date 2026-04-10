/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.configuration.InvalidConfigurationException
 *  org.bukkit.configuration.file.YamlConfiguration
 */
package bukkit.Download_Fritz.lavasurvival;

import Download_Fritz.lavasurvival.Arena;
import Download_Fritz.lavasurvival.PropertiesFile;
import bukkit.Download_Fritz.lavasurvival.LavaSurvival;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;

public class SettingsManager {
    LavaSurvival plugin = null;
    static PropertiesFile LavaConfig;
    protected YamlConfiguration arenaConfig;
    protected File arenaFile;

    public SettingsManager(LavaSurvival instance) {
        this.plugin = instance;
    }

    public void loadSettings() {
        this.plugin.getDataFolder().mkdir();
        LavaConfig = new PropertiesFile(String.valueOf(this.plugin.getDataFolder().getPath()) + "/LavaSurvival.txt");
        try {
            LavaConfig.load();
            if (LavaConfig.containsKey("Use_Spout")) {
                this.plugin.useSpout = Boolean.parseBoolean(SettingsManager.LavaConfig.props.getProperty("Use_Spout"));
            }
            if (LavaConfig.containsKey("Use_Economy")) {
                this.plugin.useEconomy = Boolean.parseBoolean(SettingsManager.LavaConfig.props.getProperty("Use_Economy"));
            }
            if (LavaConfig.containsKey("Border_TypID")) {
                LavaSurvival.Border_Typ = Integer.parseInt(SettingsManager.LavaConfig.props.getProperty("Border_TypID"));
            }
            if (LavaConfig.containsKey("Spleef_Ground_ID")) {
                LavaSurvival.Spleef_Typ = Integer.parseInt(SettingsManager.LavaConfig.props.getProperty("Spleef_Ground_ID"));
            }
            if (LavaConfig.containsKey("Air_To_Lava")) {
                LavaSurvival.Air_To_Lava = Boolean.parseBoolean(SettingsManager.LavaConfig.props.getProperty("Air_To_Lava"));
            }
            if (LavaConfig.containsKey("Difficulty")) {
                this.plugin.Difficulty = SettingsManager.LavaConfig.props.getProperty("Difficulty");
            }
        }
        catch (IOException ioe) {
            LavaConfig.saveDefaultSettings();
        }
    }

    public void loadArenaList() throws FileNotFoundException, IOException, InvalidConfigurationException {
        this.plugin.getDataFolder().mkdir();
        new File(String.valueOf(this.plugin.getDataFolder().getPath()) + "/dat").mkdir();
        this.arenaFile = new File(String.valueOf(this.plugin.getDataFolder().getPath()) + "/arenalist.yml");
        if (!this.arenaFile.exists()) {
            this.arenaFile.createNewFile();
        }
        this.arenaConfig = new YamlConfiguration();
        this.arenaConfig.load(this.arenaFile);
        ArrayList<String> templist = new ArrayList<String>();
        for (String key : this.arenaConfig.getKeys(false)) {
            templist.add(key);
        }
        int x = 0;
        while (x < templist.size()) {
            if (((String)templist.get(x)).contains(".")) {
                templist.remove(x);
            }
            if (((String)templist.get(x)).equals("activeArenas")) {
                templist.remove(x);
            }
            ++x;
        }
        x = 0;
        while (x < templist.size()) {
            Arena currentArena = new Arena(this.arenaConfig.getString(String.valueOf((String)templist.get(x)) + ".Name"), this.arenaConfig.getInt(String.valueOf((String)templist.get(x)) + ".Length", 0), this.arenaConfig.getInt(String.valueOf((String)templist.get(x)) + ".Height", 0), this.arenaConfig.getInt(String.valueOf((String)templist.get(x)) + ".X", 0), this.arenaConfig.getInt(String.valueOf((String)templist.get(x)) + ".Y", 0), this.arenaConfig.getInt(String.valueOf((String)templist.get(x)) + ".Z", 0), this.plugin.getServer().getWorld(this.arenaConfig.getString(String.valueOf((String)templist.get(x)) + ".World")), this.plugin);
            LavaSurvival.arenaList.add(currentArena);
            ++x;
        }
        if (this.arenaConfig.getString("activeArenas", "none") != "none") {
            ArrayList<String> activeArenas = new ArrayList<String>();
            if (this.arenaConfig.getString("activeArenas").contains(", ")) {
                String[] temp;
                String[] stringArray = temp = this.arenaConfig.getString("activeArenas").split(", ");
                int n = temp.length;
                int n2 = 0;
                while (n2 < n) {
                    String str = stringArray[n2];
                    activeArenas.add(str);
                    ++n2;
                }
            } else {
                activeArenas.add(this.arenaConfig.getString("activeArenas"));
            }
            if (activeArenas.size() == 0) {
                return;
            }
            int x2 = 0;
            while (x2 < LavaSurvival.arenaList.size()) {
                int x22 = 0;
                while (x22 < activeArenas.size()) {
                    if (LavaSurvival.arenaList.get(x2).getName().equals(activeArenas.get(x22)) && !LavaSurvival.activeArenaList.contains(LavaSurvival.arenaList.get(x2))) {
                        LavaSurvival.activeArenaList.add(LavaSurvival.arenaList.get(x2));
                        LavaSurvival.arenaList.get(x2).setJoinReady(true);
                        LavaSurvival.arenaList.get(x2).setStartReady(true);
                    }
                    ++x22;
                }
                ++x2;
            }
        }
    }

    public void saveArenaList() throws IOException {
        this.arenaConfig = new YamlConfiguration();
        if (LavaSurvival.activeArenaList.size() == 0) {
            this.arenaConfig.set("activeArenas", (Object)"none");
        } else {
            String str = "";
            int x = 0;
            while (x < LavaSurvival.activeArenaList.size()) {
                str = x != 0 ? String.valueOf(str) + ", " + LavaSurvival.activeArenaList.get(x).getName() : String.valueOf(str) + LavaSurvival.activeArenaList.get(x).getName();
                ++x;
            }
            this.arenaConfig.set("activeArenas", (Object)str);
        }
        int x = 0;
        while (x < LavaSurvival.arenaList.size()) {
            Arena a = LavaSurvival.arenaList.get(x);
            this.arenaConfig.set(String.valueOf(a.getName()) + ".Name", (Object)a.getName());
            this.arenaConfig.set(String.valueOf(a.getName()) + ".X", (Object)a.getX());
            this.arenaConfig.set(String.valueOf(a.getName()) + ".Y", (Object)a.getY());
            this.arenaConfig.set(String.valueOf(a.getName()) + ".Z", (Object)a.getZ());
            this.arenaConfig.set(String.valueOf(a.getName()) + ".Height", (Object)a.getHeight());
            this.arenaConfig.set(String.valueOf(a.getName()) + ".Length", (Object)a.getLength());
            this.arenaConfig.set(String.valueOf(a.getName()) + ".World", (Object)a.getWorld().getName());
            ++x;
        }
        this.arenaConfig.save(this.arenaFile);
    }
}


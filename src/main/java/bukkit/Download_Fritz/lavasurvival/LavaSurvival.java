package bukkit.Download_Fritz.lavasurvival;

import Download_Fritz.lavasurvival.Arena;
import Download_Fritz.lavasurvival.Functions;
import Download_Fritz.lavasurvival.Help;
import Download_Fritz.lavasurvival.Info;
import Download_Fritz.lavasurvival.Scoreboard;
import Download_Fritz.lavasurvival.characters.Lazuliboy;
import Download_Fritz.lavasurvival.characters.TNTboy;
import Download_Fritz.lavasurvival.characters.Toolboy;
import Download_Fritz.lavasurvival.characters.Waterboy;
import Download_Fritz.lavasurvival.modes.Agilest;
import Download_Fritz.lavasurvival.modes.Fastest;
import Download_Fritz.lavasurvival.modes.Normal;
import Download_Fritz.lavasurvival.modes.Push;
import Download_Fritz.lavasurvival.modes.Spleef;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.plugin.java.JavaPlugin;

public class LavaSurvival extends JavaPlugin {
    static int Border_Typ = 20;
    public static int Spleef_Typ = 44;
    public static int Delay_Time = 0;
    static int[] TimeTable;
    static boolean Air_To_Lava = false;
    static Block Treasure;
    public static Player player;
    String Difficulty = "normal";
    public static Scoreboard scores;
    public static ArrayList<Arena> arenaList = new ArrayList<Arena>();
    public static ArrayList<Arena> activeArenaList = new ArrayList<Arena>();
    public static HashMap<Player, Arena> arenaToEdit = new HashMap<Player, Arena>();
    protected static Object Permissions = null;
    protected boolean useEconomy = false;
    public boolean ecoAvailable = false;
    protected boolean useSpout = false;
    private static org.bukkit.Server Server = null;
    protected static Object spoutMan = null;
    private PermissionsManager permManager;
    private SettingsManager settingsManager;

    public void onEnable() {
        this.permManager = new PermissionsManager(this);
        this.settingsManager = new SettingsManager(this);
        this.getDataFolder().mkdir();
        this.settingsManager.loadSettings();
        try {
            this.settingsManager.loadArenaList();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.permManager.setupPermissions();
        this.registerEvents();
        PluginDescriptionFile pdfFile = this.getDescription();
        System.out.println("[LavaSurvival] DON'T LET THE LAVA GET YOU cat src_new/main/java/bukkit/Download_Fritz/lavasurvival/LavaSurvival.java | sed -n '80,110p'! " + pdfFile.getName() + " version " + pdfFile.getVersion() + " enabled!");
        scores = new Scoreboard(this.getDataFolder().getPath() + "/scores.txt");
    }

    public void onDisable() {
        this.getServer().getScheduler().cancelTasks(this);
        try {
            this.settingsManager.saveArenaList();
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("[LavaSurvival] Thanks for trying the LavaSurvival plugin, LavaSurvival disabled!");
    }

    private void registerEvents() {
        new LavaBlockListener(this);
        new LavaEntityListener(this);
        new LavaPlayerListener(this);
        new LavaPluginListener(this);
    }

    public boolean onCommand(CommandSender sender, Command command, String commandLabel, String[] args) {
        if (sender instanceof Player) {
            String commandName = command.getName().toLowerCase();
            if (commandName.equals("lavasurvival") || commandName.equals("ls")) {
                if (args.length >= 1) {
                    player = (Player)sender;
                    Arena arena = LavaSurvival.getArenaToEdit(player);
                    if (args[0].equalsIgnoreCase("help")) {
                        new Help(player, args).Exe();
                    } else if (args[0].equalsIgnoreCase("list")) {
                        for (Arena a : arenaList) {
                            player.sendMessage(ChatColor.GRAY + a.getName() + ": " + (a.isActive() ? "active" : "inactive"));
                        }
                        if (arenaList.isEmpty()) player.sendMessage(ChatColor.GRAY + "No arena exists.");
                    } else if (args[0].equalsIgnoreCase("join")) {
                        if (args.length >= 2) {
                            Arena a = getArena(args[1]);
                            if (a == null) {
                                player.sendMessage(ChatColor.GRAY + "Could not find an arena with this name.");
                                return true;
                            }
                            if (a.getJoinReady()) {
                                if (!a.getPlayers().contains(player)) {
                                    if (!a.getFct().Check_Saved_Locs(player)) {
                                        a.getFct().StorePlayerLocation(player);
                                        a.getFct().StorePlayerInventory(player);
                                    }
                                    a.addToCanChoose(player);
                                    a.addPlayer(player);
                                    a.addToLobby(player);
                                    int center_x = (int)((double)(a.getX() - 2) + (double)a.getLength() * 0.5);
                                    int center_z = (int)((double)(a.getZ() - 1) + (double)a.getLength() * 0.5);
                                    player.teleport(new Location(a.getWorld(), center_x, a.getHeight() + 4, center_z));
                                    Functions.Clear_Inv(player);
                                } else {
                                    player.sendMessage(ChatColor.GRAY + "You already joined this game.");
                                }
                            } else {
                                player.sendMessage(ChatColor.GRAY + "Sorry, the game already started or the arena is inactive.");
                            }
                        }
                    } else if (args[0].equalsIgnoreCase("start")) {
                        if (arena == null) {
                            player.sendMessage(ChatColor.GRAY + "Select an arena first: /ls edit [name]");
                            return true;
                        }
                        if (args.length >= 2) {
                            if (args[1].equalsIgnoreCase("normal")) {
                                arena.setStartReady(false);
                                arena.setGameMode("normal");
                                this.getServer().getScheduler().scheduleSyncRepeatingTask(this, new Normal(arena.getFct(), this, arena, Air_To_Lava, this.Difficulty, player), 400L, 18L);
                            } else if (args[1].equalsIgnoreCase("fastest")) {
                                arena.setStartReady(false);
                                arena.setGameMode("fastest");
                                this.getServer().getScheduler().scheduleSyncRepeatingTask(this, new Fastest(arena.getFct(), this, arena, Air_To_Lava, this.Difficulty, player), 400L, 18L);
                            } else if (args[1].equalsIgnoreCase("agilest")) {
                                arena.setStartReady(false);
                                arena.setGameMode("agilest");
                                this.getServer().getScheduler().scheduleSyncRepeatingTask(this, new Agilest(arena.getFct(), this, arena, this.Difficulty, player), 400L, 18L);
                            } else if (args[1].equalsIgnoreCase("strongest")) {
                                player.sendMessage(ChatColor.RED + "Strongest mode is not available in this build.");
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static org.bukkit.Server getBukkitServer() {
        return Server;
    }

    public static Object getSpout() {
        return null;
    }

    public void addMoney(Player player, Arena arena, double amount) {}
    public boolean removeMoney(Player player, Arena arena, double amount) { return true; }

    public static Arena getArena(String name) {
        for (Arena a : arenaList) {
            if (a.getName().equals(name)) return a;
        }
        return null;
    }

    public static Arena getArenaToEdit(Player player) {
        return arenaToEdit.get(player);
    }
}

package bukkit.Download_Fritz.lavasurvival;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class PermissionsManager {
    LavaSurvival plugin = null;

    public PermissionsManager(LavaSurvival instance) {
        this.plugin = instance;
    }

    public void setupPermissions() {
    }

    public boolean checkPermissions(Player player, String Typ) {
        if (player.isOp() || Typ.equals("play")) {
            return true;
        }
        if (!player.isOp() && !Typ.equals("play")) {
            player.sendMessage(ChatColor.RED + "You do not have permissions to use this.");
            return false;
        }
        return true;
    }
}

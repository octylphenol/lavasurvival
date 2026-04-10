package bukkit.Download_Fritz.lavasurvival;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.server.PluginEnableEvent;
import org.bukkit.plugin.Plugin;

public class LavaPluginListener implements Listener {
    private final LavaSurvival plugin;

    public LavaPluginListener(LavaSurvival instance) {
        this.plugin = instance;
        this.plugin.getServer().getPluginManager().registerEvents(this, this.plugin);
    }

    @EventHandler
    public void onPluginEnable(PluginEnableEvent event) {
        // Optional economy and spout support disabled
    }

    @EventHandler
    public void onPluginDisable(PluginDisableEvent event) {
        // Optional economy and spout support disabled
    }
}

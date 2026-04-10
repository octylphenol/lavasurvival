/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 */
package Download_Fritz.lavasurvival.characters;

import Download_Fritz.lavasurvival.Arena;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class Lazuliboy
implements Runnable {
    Player player;
    Arena arena;
    int empty;

    public Lazuliboy(Player player, Arena arena) {
        this.player = player;
        this.arena = arena;
    }

    @Override
    public void run() {
        if (!this.arena.getStartReady()) {
            if (this.player.getInventory().contains(22)) {
                ItemStack Laz_Stack = this.player.getInventory().getItem(this.player.getInventory().first(22));
                Laz_Stack.setAmount(Laz_Stack.getAmount() + 1);
            } else {
                this.empty = this.player.getInventory().firstEmpty();
                if (this.empty >= 0) {
                    this.player.getInventory().setItem(this.empty, new ItemStack(22, 1));
                }
            }
            if (this.player.getInventory().contains(50)) {
                ItemStack Torch_Stack = this.player.getInventory().getItem(this.player.getInventory().first(50));
                Torch_Stack.setAmount(Torch_Stack.getAmount() + 1);
            } else {
                this.empty = this.player.getInventory().firstEmpty();
                if (this.empty >= 0) {
                    this.player.getInventory().setItem(this.empty, new ItemStack(50, 1));
                }
            }
        }
    }
}


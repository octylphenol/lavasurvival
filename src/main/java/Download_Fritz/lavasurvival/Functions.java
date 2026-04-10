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
 *  org.bukkit.inventory.PlayerInventory
 *  org.bukkit.plugin.Plugin
 */
package Download_Fritz.lavasurvival;

import Download_Fritz.lavasurvival.InventoryStash;
import bukkit.Download_Fritz.lavasurvival.LavaSurvival;
import java.util.HashMap;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.plugin.Plugin;

public class Functions {
    World world;
    int BorderHeight;
    int AreaLength;
    int X_Here;
    int Y_Here;
    int Z_Here;
    HashMap<Player, InventoryStash> inventories = new HashMap();
    HashMap<Player, Location> locations = new HashMap();
    LavaSurvival plugin;

    public Functions(LavaSurvival instance, World world, int BorderHeight, int AreaLength, int X_Here, int Z_Here) {
        this.plugin = instance;
        this.world = world;
        this.BorderHeight = BorderHeight;
        this.AreaLength = AreaLength;
        this.X_Here = X_Here;
        this.Z_Here = Z_Here;
    }

    public void Check_Underground(Player player) {
        boolean Ohoh = false;
        int i = this.BorderHeight - 1;
        while (i > 1) {
            int j = this.X_Here - 2;
            while (j < this.X_Here - 2 + this.AreaLength) {
                int k = this.Z_Here - 1;
                while (k < this.Z_Here - 1 + this.AreaLength) {
                    Block bl = this.world.getBlockAt(j, i, k);
                    if (bl.getTypeId() == 10 || bl.getTypeId() == 11) {
                        Ohoh = true;
                    }
                    ++k;
                }
                ++j;
            }
            --i;
        }
        if (Ohoh) {
            player.sendMessage(ChatColor.YELLOW + "Be careful !! Underground lava was found in your area !!!");
        } else {
            player.sendMessage(ChatColor.GREEN + "Everything is ok. No lava found :)");
        }
    }

    public boolean Check_Underground() {
        boolean Ohoh = false;
        int i = this.BorderHeight - 1;
        while (i > 1) {
            int j = this.X_Here - 2;
            while (j < this.X_Here - 2 + this.AreaLength) {
                int k = this.Z_Here - 1;
                while (k < this.Z_Here - 1 + this.AreaLength) {
                    Block bl = this.world.getBlockAt(j, i, k);
                    if (bl.getTypeId() == 10 || bl.getTypeId() == 11) {
                        Ohoh = true;
                    }
                    ++k;
                }
                ++j;
            }
            --i;
        }
        return Ohoh;
    }

    public void Remove_Lava() {
        int i = this.BorderHeight - 1;
        while (i > 1) {
            int j = this.X_Here - 2;
            while (j < this.X_Here - 2 + this.AreaLength) {
                int k = this.Z_Here - 1;
                while (k < this.Z_Here - 1 + this.AreaLength) {
                    Block bl = this.world.getBlockAt(j, i, k);
                    if (bl.getTypeId() == 10 || bl.getTypeId() == 11) {
                        bl.setTypeId(1);
                    }
                    ++k;
                }
                ++j;
            }
            --i;
        }
    }

    public boolean Check_For_Lava(Block bl) {
        if (Functions.getFace(bl, BlockFace.NORTH).getTypeId() == 10 || Functions.getFace(bl, BlockFace.NORTH).getTypeId() == 11) {
            return true;
        }
        if (Functions.getFace(bl, BlockFace.EAST).getTypeId() == 10 || Functions.getFace(bl, BlockFace.EAST).getTypeId() == 11) {
            return true;
        }
        if (Functions.getFace(bl, BlockFace.SOUTH).getTypeId() == 10 || Functions.getFace(bl, BlockFace.SOUTH).getTypeId() == 11) {
            return true;
        }
        if (Functions.getFace(bl, BlockFace.WEST).getTypeId() == 10 || Functions.getFace(bl, BlockFace.WEST).getTypeId() == 11) {
            return true;
        }
        if (Functions.getFace(bl, BlockFace.UP).getTypeId() == 10 || Functions.getFace(bl, BlockFace.UP).getTypeId() == 11) {
            return true;
        }
        return Functions.getFace(bl, BlockFace.DOWN).getTypeId() == 10 || Functions.getFace(bl, BlockFace.DOWN).getTypeId() == 11;
    }

    public boolean Check_Relatives(Block bl, int ID) {
        if (Functions.getFace(bl, BlockFace.NORTH).getTypeId() == ID) {
            return true;
        }
        if (Functions.getFace(bl, BlockFace.EAST).getTypeId() == ID) {
            return true;
        }
        if (Functions.getFace(bl, BlockFace.SOUTH).getTypeId() == ID) {
            return true;
        }
        if (Functions.getFace(bl, BlockFace.WEST).getTypeId() == ID) {
            return true;
        }
        if (Functions.getFace(bl, BlockFace.UP).getTypeId() == ID) {
            return true;
        }
        return Functions.getFace(bl, BlockFace.DOWN).getTypeId() == ID;
    }

    public void Draw_Lobby(Player player) {
        Block bl;
        int k;
        int j;
        int center_x = (int)((double)(this.X_Here - 3) + (double)this.AreaLength * 0.5);
        int center_z = (int)((double)(this.Z_Here - 1) + (double)this.AreaLength * 0.5);
        int i = this.BorderHeight + 3;
        while (i <= this.BorderHeight + 6) {
            j = center_x + 2;
            while (j >= center_x - 2) {
                k = center_z - 2;
                while (k <= center_z + 2) {
                    bl = player.getWorld().getBlockAt(j, i, k);
                    bl.setTypeId(20);
                    ++k;
                }
                --j;
            }
            ++i;
        }
        i = this.BorderHeight + 4;
        while (i <= this.BorderHeight + 5) {
            j = center_x + 1;
            while (j >= center_x - 1) {
                k = center_z - 1;
                while (k <= center_z + 1) {
                    bl = player.getWorld().getBlockAt(j, i, k);
                    bl.setTypeId(0);
                    ++k;
                }
                --j;
            }
            ++i;
        }
    }

    public void StorePlayerLocation(Player player) {
        this.locations.put(player, player.getLocation());
    }

    public boolean Check_Saved_Locs(Player player) {
        return this.locations.containsKey(player);
    }

    public void RestorePlayerLocation(Player player) {
        Location originalLocation = this.locations.remove(player);
        if (originalLocation != null) {
            player.teleport(originalLocation);
        }
    }

    public void StorePlayerInventory(Player player) {
        PlayerInventory inventory = player.getInventory();
        ItemStack[] contents = inventory.getContents();
        this.inventories.put(player, new InventoryStash(contents, inventory.getHelmet(), inventory.getChestplate(), inventory.getLeggings(), inventory.getBoots()));
    }

    public void RestorePlayerInventory(Player player) {
        InventoryStash originalContents = this.inventories.remove(player);
        PlayerInventory playerInv = player.getInventory();
        if (originalContents != null && playerInv != null) {
            this.playerInvFromInventoryStash(playerInv, originalContents);
        }
    }

    private void playerInvFromInventoryStash(PlayerInventory playerInv, InventoryStash originalContents) {
        this.Clear_Inv(playerInv);
        ItemStack[] itemStackArray = originalContents.getContents();
        int n = itemStackArray.length;
        int n2 = 0;
        while (n2 < n) {
            ItemStack item = itemStackArray[n2];
            if (item != null && item.getTypeId() != 0) {
                playerInv.addItem(new ItemStack[]{item});
            }
            ++n2;
        }
        if (originalContents.getHelmet() != null && originalContents.getHelmet().getTypeId() != 0) {
            playerInv.setHelmet(originalContents.getHelmet());
        }
        if (originalContents.getChest() != null && originalContents.getChest().getTypeId() != 0) {
            playerInv.setChestplate(originalContents.getChest());
        }
        if (originalContents.getLegs() != null && originalContents.getLegs().getTypeId() != 0) {
            playerInv.setLeggings(originalContents.getLegs());
        }
        if (originalContents.getFeet() != null && originalContents.getFeet().getTypeId() != 0) {
            playerInv.setBoots(originalContents.getFeet());
        }
    }

    public static void Clear_Inv(Player player) {
        PlayerInventory inv = player.getInventory();
        inv.clear();
        inv.clear(inv.getSize() + 0);
        inv.clear(inv.getSize() + 1);
        inv.clear(inv.getSize() + 2);
        inv.clear(inv.getSize() + 3);
    }

    public void Clear_Inv(PlayerInventory inv) {
        inv.clear();
        inv.clear(inv.getSize() + 0);
        inv.clear(inv.getSize() + 1);
        inv.clear(inv.getSize() + 2);
        inv.clear(inv.getSize() + 3);
    }

    public Block findPlayerPoint() {
        Block bl = this.world.getBlockAt((int)((double)(this.X_Here - 2) + (double)this.AreaLength * 0.5), this.BorderHeight, (int)((double)(this.Z_Here - 1) + (double)this.AreaLength * 0.5));
        boolean ground = false;
        Block tmp = bl = Functions.getFace(bl, BlockFace.DOWN);
        if (tmp.getTypeId() == 0) {
            while (!ground) {
                if (tmp.getTypeId() != 0) {
                    ground = true;
                    continue;
                }
                tmp = Functions.getFace(tmp, BlockFace.DOWN);
            }
            tmp = Functions.getFace(tmp, BlockFace.UP);
            return tmp;
        }
        tmp = Functions.getFace(bl, BlockFace.EAST);
        if (tmp.getTypeId() == 0) {
            while (!ground) {
                if (tmp.getTypeId() != 0) {
                    ground = true;
                    continue;
                }
                tmp = Functions.getFace(tmp, BlockFace.DOWN);
            }
            tmp = Functions.getFace(tmp, BlockFace.UP);
            return tmp;
        }
        tmp = Functions.getFace(bl, BlockFace.WEST);
        if (tmp.getTypeId() == 0) {
            while (!ground) {
                if (tmp.getTypeId() != 0) {
                    ground = true;
                    continue;
                }
                tmp = Functions.getFace(tmp, BlockFace.DOWN);
            }
            tmp = Functions.getFace(tmp, BlockFace.UP);
            return tmp;
        }
        return bl;
    }

    public static Block findGround(Block bl) {
        boolean ground = false;
        Block down = Functions.getFace(bl, BlockFace.DOWN);
        if (down.getTypeId() == 0) {
            while (!ground) {
                if (down.getTypeId() != 0) {
                    ground = true;
                    continue;
                }
                down = Functions.getFace(down, BlockFace.DOWN);
            }
            bl = Functions.getFace(down, BlockFace.UP);
            return bl;
        }
        return bl;
    }

    public static void No_Fire(final LavaSurvival plugin, final Player player) {
        plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)plugin, new Runnable(){

            @Override
            public void run() {
                player.setFireTicks(0);
                player.setHealth(20);
                plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)plugin, new Runnable(){

                    @Override
                    public void run() {
                        if (player.getFireTicks() > 0) {
                            Functions.No_Fire(plugin, player);
                        }
                    }
                }, 40L);
            }
        }, 15L);
    }

    public static Block getFace(Block bl, BlockFace face) {
        int x = bl.getX() + face.getModX();
        int y = bl.getY() + face.getModY();
        int z = bl.getZ() + face.getModZ();
        return bl.getWorld().getBlockAt(x, y, z);
    }
}


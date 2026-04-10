/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Player
 */
package Download_Fritz.lavasurvival;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import org.bukkit.ChatColor;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

public class Volume_Border_File {
    File file;
    String filename;
    Player player;
    int BorderHeight;

    public Volume_Border_File(String filename) {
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

    public void Draw_Border(Player player, int X_Here, int Z_Here, int BorderHeight, int AreaLength, int Border_Typ) {
        this.player = player;
        this.BorderHeight = BorderHeight;
        Volume_Border_File.Save_Volume_Border(player, X_Here, Z_Here, BorderHeight, AreaLength, this.file);
        int i = BorderHeight;
        while (i > 1) {
            Block bl;
            int j = X_Here - 3;
            while (j <= X_Here - 3 + AreaLength + 1) {
                bl = player.getWorld().getBlockAt(j, i, Z_Here - 2);
                bl.setTypeId(Border_Typ);
                ++j;
            }
            int k = Z_Here - 1;
            while (k <= Z_Here - 2 + AreaLength + 1) {
                bl = player.getWorld().getBlockAt(X_Here - 3, i, k);
                bl.setTypeId(Border_Typ);
                ++k;
            }
            int l = Z_Here - 1;
            while (l <= Z_Here - 2 + AreaLength + 1) {
                bl = player.getWorld().getBlockAt(X_Here - 3 + AreaLength + 1, i, l);
                bl.setTypeId(Border_Typ);
                ++l;
            }
            int m = X_Here - 2;
            while (m <= X_Here - 3 + AreaLength) {
                bl = player.getWorld().getBlockAt(m, i, Z_Here - 2 + AreaLength + 1);
                bl.setTypeId(Border_Typ);
                ++m;
            }
            --i;
        }
    }

    public void Reset_Volume_Border(Player player) {
        BufferedReader in = null;
        try {
            try {
                in = new BufferedReader(new FileReader(this.file));
                int X_Here = Integer.parseInt(in.readLine());
                int Z_Here = Integer.parseInt(in.readLine());
                int BorderHeight = Integer.parseInt(in.readLine());
                int AreaLength = Integer.parseInt(in.readLine());
                int i = BorderHeight + 6;
                while (i > 1) {
                    int j = X_Here - 3;
                    while (j <= X_Here - 3 + AreaLength + 1) {
                        int k = Z_Here - 2;
                        while (k <= Z_Here - 2 + AreaLength + 1) {
                            Block bl = player.getWorld().getBlockAt(j, i, k);
                            int Typ = Integer.parseInt(in.readLine());
                            if (bl.getTypeId() != Typ) {
                                bl.setTypeId(Typ);
                            }
                            ++k;
                        }
                        ++j;
                    }
                    --i;
                }
            }
            catch (NumberFormatException e) {
                e.printStackTrace();
                try {
                    in.close();
                }
                catch (IOException e2) {
                    player.sendMessage(ChatColor.RED + "Failed to close the file reader.");
                    e2.printStackTrace();
                }
            }
            catch (IOException e) {
                player.sendMessage(ChatColor.RED + "Failed to reset the Border.");
                e.printStackTrace();
                try {
                    in.close();
                }
                catch (IOException e3) {
                    player.sendMessage(ChatColor.RED + "Failed to close the file reader.");
                    e3.printStackTrace();
                }
            }
        }
        finally {
            try {
                in.close();
            }
            catch (IOException e) {
                player.sendMessage(ChatColor.RED + "Failed to close the file reader.");
                e.printStackTrace();
            }
        }
    }

    public void Reset_Volume(Player player) {
        BufferedReader in = null;
        try {
            try {
                in = new BufferedReader(new FileReader(this.file));
                int X_Here = Integer.parseInt(in.readLine());
                int Z_Here = Integer.parseInt(in.readLine());
                int BorderHeight = Integer.parseInt(in.readLine());
                int AreaLength = Integer.parseInt(in.readLine());
                int i = BorderHeight;
                while (i > 1) {
                    int j = X_Here - 2;
                    while (j <= X_Here - 2 + AreaLength + 1) {
                        int k = Z_Here - 1;
                        while (k <= Z_Here - 1 + AreaLength + 1) {
                            Block bl = player.getWorld().getBlockAt(j, i, k);
                            int Typ = Integer.parseInt(in.readLine());
                            if (bl.getTypeId() != Typ) {
                                bl.setTypeId(Typ);
                            }
                            ++k;
                        }
                        ++j;
                    }
                    --i;
                }
            }
            catch (NumberFormatException e) {
                e.printStackTrace();
                try {
                    in.close();
                }
                catch (IOException e2) {
                    player.sendMessage(ChatColor.RED + "Failed to close the file reader.");
                    e2.printStackTrace();
                }
            }
            catch (IOException e) {
                player.sendMessage(ChatColor.RED + "Failed to reset the Border.");
                e.printStackTrace();
                try {
                    in.close();
                }
                catch (IOException e3) {
                    player.sendMessage(ChatColor.RED + "Failed to close the file reader.");
                    e3.printStackTrace();
                }
            }
        }
        finally {
            try {
                in.close();
            }
            catch (IOException e) {
                player.sendMessage(ChatColor.RED + "Failed to close the file reader.");
                e.printStackTrace();
            }
        }
    }

    public void Save_Volume(Player player, int X_Here, int Z_Here, int BorderHeight, int AreaLength) {
        BufferedWriter out = null;
        try {
            try {
                out = new BufferedWriter(new FileWriter(this.file));
                out.write("" + X_Here);
                out.newLine();
                out.write("" + Z_Here);
                out.newLine();
                out.write("" + BorderHeight);
                out.newLine();
                out.write("" + AreaLength);
                out.newLine();
                int i = BorderHeight;
                while (i > 1) {
                    int j = X_Here - 2;
                    while (j <= X_Here - 2 + AreaLength + 1) {
                        int k = Z_Here - 1;
                        while (k <= Z_Here - 1 + AreaLength + 1) {
                            Block bl = player.getWorld().getBlockAt(j, i, k);
                            out.write("" + bl.getTypeId());
                            out.newLine();
                            ++k;
                        }
                        ++j;
                    }
                    --i;
                }
            }
            catch (IOException e) {
                player.sendMessage(ChatColor.RED + "Failed to save the Border.");
                e.printStackTrace();
                try {
                    if (out != null) {
                        out.flush();
                        out.close();
                    }
                    out.close();
                }
                catch (IOException ex) {
                    player.sendMessage(ChatColor.RED + "Failed to close the file writer.");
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
                player.sendMessage(ChatColor.RED + "Failed to close the file writer.");
                ex.printStackTrace();
            }
        }
    }

    public static void Save_Volume_Border(Player player, int X_Here, int Z_Here, int BorderHeight, int AreaLength, File file) {
        BufferedWriter out = null;
        try {
            try {
                out = new BufferedWriter(new FileWriter(file));
                out.write("" + X_Here);
                out.newLine();
                out.write("" + Z_Here);
                out.newLine();
                out.write("" + BorderHeight);
                out.newLine();
                out.write("" + AreaLength);
                out.newLine();
                int i = BorderHeight + 6;
                while (i > 1) {
                    int j = X_Here - 3;
                    while (j <= X_Here - 3 + AreaLength + 1) {
                        int k = Z_Here - 2;
                        while (k <= Z_Here - 2 + AreaLength + 1) {
                            Block bl = player.getWorld().getBlockAt(j, i, k);
                            out.write("" + bl.getTypeId());
                            out.newLine();
                            ++k;
                        }
                        ++j;
                    }
                    --i;
                }
            }
            catch (IOException e) {
                player.sendMessage(ChatColor.RED + "Failed to save the Border.");
                e.printStackTrace();
                try {
                    if (out != null) {
                        out.flush();
                        out.close();
                    }
                    out.close();
                }
                catch (IOException ex) {
                    player.sendMessage(ChatColor.RED + "Failed to close the file writer.");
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
                player.sendMessage(ChatColor.RED + "Failed to close the file writer.");
                ex.printStackTrace();
            }
        }
    }

    public void Push_saveField(World world, int X_Here, int Z_Here, int BorderHeight, int AreaLength) {
        BufferedWriter out = null;
        try {
            try {
                out = new BufferedWriter(new FileWriter(this.file));
                int y = BorderHeight - 20;
                int i = BorderHeight;
                while (i >= y) {
                    int j = X_Here - 2;
                    while (j < X_Here - 2 + AreaLength) {
                        int k = Z_Here - 1;
                        while (k < Z_Here - 1 + AreaLength) {
                            Block blk = world.getBlockAt(j, i, k);
                            out.write("" + blk.getTypeId());
                            out.newLine();
                            ++k;
                        }
                        ++j;
                    }
                    --i;
                }
            }
            catch (IOException e) {
                this.player.sendMessage(ChatColor.RED + "Failed to save the Push Volume.");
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

    public void Push_Refresh(World world, int X_Here, int Z_Here, int BorderHeight, int AreaLength) {
        BufferedReader in = null;
        try {
            try {
                in = new BufferedReader(new FileReader(this.file));
                int y = BorderHeight - 20;
                int i = BorderHeight;
                while (i >= y) {
                    int j = X_Here - 2;
                    while (j < X_Here - 2 + AreaLength) {
                        int k = Z_Here - 1;
                        while (k < Z_Here - 1 + AreaLength) {
                            Block blk = world.getBlockAt(j, i, k);
                            int Typ = Integer.parseInt(in.readLine());
                            if (blk.getTypeId() != Typ) {
                                blk.setTypeId(Typ);
                            }
                            ++k;
                        }
                        ++j;
                    }
                    --i;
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
                this.player.sendMessage(ChatColor.RED + "Failed to reset the Push Volume.");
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

    public void Spleef_saveSpleefField(World world, int X_Here, int Z_Here, int BorderHeight, int AreaLength) {
        BufferedWriter out = null;
        try {
            try {
                out = new BufferedWriter(new FileWriter(this.file));
                int i = BorderHeight;
                while (i >= BorderHeight - 9) {
                    int j = X_Here - 2;
                    while (j < X_Here - 2 + AreaLength) {
                        int k = Z_Here - 1;
                        while (k < Z_Here - 1 + AreaLength) {
                            Block blk = world.getBlockAt(j, i, k);
                            out.write("" + blk.getTypeId());
                            out.newLine();
                            ++k;
                        }
                        ++j;
                    }
                    --i;
                }
            }
            catch (IOException e) {
                this.player.sendMessage(ChatColor.RED + "Failed to save the Spleef Volume.");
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

    public void Spleef_Refresh(World world, int X_Here, int Z_Here, int BorderHeight, int AreaLength) {
        BufferedReader in = null;
        try {
            try {
                in = new BufferedReader(new FileReader(this.file));
                int i = BorderHeight;
                while (i >= BorderHeight - 9) {
                    int j = X_Here - 2;
                    while (j < X_Here - 2 + AreaLength) {
                        int k = Z_Here - 1;
                        while (k < Z_Here - 1 + AreaLength) {
                            Block blk = world.getBlockAt(j, i, k);
                            int Typ = Integer.parseInt(in.readLine());
                            if (blk.getTypeId() != Typ) {
                                blk.setTypeId(Typ);
                            }
                            ++k;
                        }
                        ++j;
                    }
                    --i;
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
                this.player.sendMessage(ChatColor.RED + "Failed to reset the Push Volume.");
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

    public void TDM_saveField(World world, int X_Here, int Z_Here, int BorderHeight, int AreaLength) {
        BufferedWriter out = null;
        try {
            try {
                out = new BufferedWriter(new FileWriter(this.file));
                int y = BorderHeight - 20;
                int i = BorderHeight;
                while (i >= y) {
                    int j = X_Here - 2;
                    while (j < X_Here - 2 + AreaLength) {
                        int k = Z_Here - 1;
                        while (k < Z_Here - 1 + AreaLength) {
                            Block blk = world.getBlockAt(j, i, k);
                            out.write("" + blk.getTypeId());
                            out.newLine();
                            ++k;
                        }
                        ++j;
                    }
                    --i;
                }
            }
            catch (IOException e) {
                this.player.sendMessage(ChatColor.RED + "Failed to save the TDM Volume.");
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

    public void TDM_Refresh(World world, int X_Here, int Z_Here, int BorderHeight, int AreaLength) {
        BufferedReader in = null;
        try {
            try {
                in = new BufferedReader(new FileReader(this.file));
                int y = BorderHeight - 20;
                int i = BorderHeight;
                while (i >= y) {
                    int j = X_Here - 2;
                    while (j < X_Here - 2 + AreaLength) {
                        int k = Z_Here - 1;
                        while (k < Z_Here - 1 + AreaLength) {
                            Block blk = world.getBlockAt(j, i, k);
                            int Typ = Integer.parseInt(in.readLine());
                            if (blk.getTypeId() != Typ) {
                                blk.setTypeId(Typ);
                            }
                            ++k;
                        }
                        ++j;
                    }
                    --i;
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
                this.player.sendMessage(ChatColor.RED + "Failed to reset the TDM Volume.");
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

    public void DM_saveField(World world, int X_Here, int Z_Here, int BorderHeight, int AreaLength) {
        BufferedWriter out = null;
        try {
            try {
                out = new BufferedWriter(new FileWriter(this.file));
                int y = BorderHeight - 20;
                int i = BorderHeight;
                while (i >= y) {
                    int j = X_Here - 2;
                    while (j < X_Here - 2 + AreaLength) {
                        int k = Z_Here - 1;
                        while (k < Z_Here - 1 + AreaLength) {
                            Block blk = world.getBlockAt(j, i, k);
                            out.write("" + blk.getTypeId());
                            out.newLine();
                            ++k;
                        }
                        ++j;
                    }
                    --i;
                }
            }
            catch (IOException e) {
                this.player.sendMessage(ChatColor.RED + "Failed to save the DM Volume.");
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

    public void DM_Refresh(World world, int X_Here, int Z_Here, int BorderHeight, int AreaLength) {
        BufferedReader in = null;
        try {
            try {
                in = new BufferedReader(new FileReader(this.file));
                int y = BorderHeight - 20;
                int i = BorderHeight;
                while (i >= y) {
                    int j = X_Here - 2;
                    while (j < X_Here - 2 + AreaLength) {
                        int k = Z_Here - 1;
                        while (k < Z_Here - 1 + AreaLength) {
                            Block blk = world.getBlockAt(j, i, k);
                            int Typ = Integer.parseInt(in.readLine());
                            if (blk.getTypeId() != Typ) {
                                blk.setTypeId(Typ);
                            }
                            ++k;
                        }
                        ++j;
                    }
                    --i;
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
                this.player.sendMessage(ChatColor.RED + "Failed to reset the DM Volume.");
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

    public boolean exits() {
        return this.file.exists() && this.file.length() > 0L;
    }

    public void delete() {
        this.file.delete();
    }

    public int X() {
        int X = 0;
        try {
            BufferedReader in = null;
            in = new BufferedReader(new FileReader(this.file));
            X = Integer.parseInt(in.readLine());
        }
        catch (NumberFormatException e) {
            e.printStackTrace();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        return X;
    }

    public int Z() {
        int Z = 0;
        try {
            BufferedReader in = null;
            in = new BufferedReader(new FileReader(this.file));
            in.readLine();
            Z = Integer.parseInt(in.readLine());
        }
        catch (NumberFormatException e) {
            e.printStackTrace();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        return Z;
    }

    public int B() {
        int B = 0;
        try {
            BufferedReader in = null;
            in = new BufferedReader(new FileReader(this.file));
            in.readLine();
            in.readLine();
            B = Integer.parseInt(in.readLine());
        }
        catch (NumberFormatException e) {
            e.printStackTrace();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        return B;
    }

    public int A() {
        int A = 0;
        try {
            BufferedReader in = null;
            in = new BufferedReader(new FileReader(this.file));
            in.readLine();
            in.readLine();
            in.readLine();
            A = Integer.parseInt(in.readLine());
        }
        catch (NumberFormatException e) {
            e.printStackTrace();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        return A;
    }
}


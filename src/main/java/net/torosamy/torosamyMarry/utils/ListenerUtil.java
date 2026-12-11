package net.torosamy.torosamyMarry.utils;


import net.torosamy.torosamyMarry.TorosamyMarry;
import net.torosamy.torosamyMarry.listener.JoinQuitListener;


public class ListenerUtil {
    public static void registerListener() {
        TorosamyMarry.getInstance().getServer().getPluginManager().registerEvents(new JoinQuitListener(), TorosamyMarry.getInstance());
    }
}

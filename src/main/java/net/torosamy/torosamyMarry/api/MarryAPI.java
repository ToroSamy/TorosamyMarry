package net.torosamy.torosamyMarry.api;

import net.torosamy.torosamyCore.api.TorosamyCoreAPI;
import net.torosamy.torosamyCore.request.RequestManager;
import net.torosamy.torosamyMarry.TorosamyMarry;
import net.torosamy.torosamyMarry.marry.Marry;
import net.torosamy.torosamyMarry.marry.MarryRequest;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;

public class MarryAPI {
    private static final Map<String, Marry> marries = new HashMap<>();

    public static boolean isMarried(String playerName) {
        for (Marry marry : marries.values()) {
            if (marry.isDivorced()) {
                continue;
            }

            if (marry.getManName().equals(playerName)) {
                return true;
            }

            if (marry.getWomanName().equals(playerName)) {
                return true;
            }
        }
        return false;
    }



    public static void save() {
        for (Marry marry : marries.values()) {
            try {
                marry.save();
            } catch (RuntimeException exception) {
                TorosamyMarry.instance.getLogger().log(Level.WARNING, "Save marry file error: " + marry.getUuid(), exception);
            }
        }
    }

    public static void add(Marry marry) {
        marries.put(marry.getUuid(), marry);
    }
    
    public static void load() {
        marries.clear();
        RequestManager.getInstance().clearRequest(MarryRequest.class);

        TorosamyCoreAPI.getConfigs(TorosamyMarry.instance, List.of("marry")).forEach((uuid, section) -> {
            String manName = section.getString("man-name", null);
            if (manName == null) {
                return;
            }

            String womanName = section.getString("woman-name", null);
            if (womanName == null) {
                return;
            }

            if (section.getBoolean("divorced", false)) {
                return;
            }

            Marry marry = new Marry(section, uuid, manName, womanName);

            marries.put(marry.getUuid(), marry);
        });
    }
    

    public static Marry getMarry(String playerName) {
        for (Marry marry : marries.values()) {
            if (marry.isDivorced()) {
                continue;
            }

            if (marry.getWomanName().equals(playerName)) {
                return marry;
            }

            if (marry.getManName().equals(playerName)) {
                return marry;
            }
        }
        return null;
    }

}

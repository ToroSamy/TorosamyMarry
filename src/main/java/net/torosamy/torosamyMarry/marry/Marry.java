package net.torosamy.torosamyMarry.marry;

import net.torosamy.torosamyCore.api.TorosamyCoreAPI;
import net.torosamy.torosamyCore.config.ConfigFile;
import net.torosamy.torosamyMarry.TorosamyMarry;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.jspecify.annotations.Nullable;


import java.util.List;
import java.util.UUID;

public class Marry {
    private final String uuid;

    private final String manName;

    private final String womanName;
    
    private final Long startTime;
    
    private Long manLogoutTime = 0L;
    
    private Long womanLogoutTime = 0L;

    private Long endTime = 0L;

    private boolean divorced = false;

    @Nullable
    private Location home = null;
    
    
    public Marry(String manName, String womanName) {
        this.manName = manName;
        this.womanName = womanName;
        this.startTime = System.currentTimeMillis();
        this.uuid = UUID.randomUUID().toString();
    }

    public Marry(ConfigurationSection config, String uuid, String manName, String womanName) {
        this.manName = manName;
        this.womanName = womanName;
        this.uuid = uuid;

        long newTime = System.currentTimeMillis();
        long manLogoutTime = config.getLong("man-logout-time", 0);
        this.manLogoutTime = manLogoutTime == 0 ? newTime : manLogoutTime;

        long womanLogoutTime = config.getLong("woman-logout-time", 0);
        this.womanLogoutTime = womanLogoutTime == 0 ? newTime : womanLogoutTime;

        long startTime = config.getLong("start-time", 0);
        this.startTime = startTime == 0 ? newTime : startTime;

        this.endTime = config.getLong("end-time", 0L);
        this.home = TorosamyCoreAPI.getLocation(config.getConfigurationSection("home"));
    }


    public @Nullable String getOtherName(String playerName) {
        if (womanName.equals(playerName)) {
            return manName;
        }
        if (manName.equals(playerName)) {
            return womanName;
        }
        return null;
    }

    public void save() {
        ConfigFile configFile = new ConfigFile(TorosamyMarry.getInstance(), uuid + ".yml", List.of("marry"));

        
        YamlConfiguration config = configFile.getConfig();
        config.set("man-logout-time", manLogoutTime);
        config.set("divorced", divorced);
        config.set("end-time", endTime);
        config.set("man-name", manName);
        config.set("woman-name", womanName);
        config.set("start-time", startTime);
        config.set("uuid", uuid);
        config.set("woman-logout-time", womanLogoutTime);

        if (home != null && home.isWorldLoaded()) {
            config.set("home", TorosamyCoreAPI.getConfig(home));
        }

        configFile.save(config);
    }



    public boolean isMan(String playerName) {
        return manName.equals(playerName);
    }
    
    
    public String getManName() {
        return manName;
    }

    public String getWomanName() {
        return womanName;
    }
    
    public Long getStartTime() {
        return startTime;
    }

    public @Nullable Location getHome() {
        return home;
    }
    
    public String getUuid() {
        return uuid;
    }
    
    public void setHome(@Nullable Location home) {
        this.home = home;
    }

    public Long getWomanLogoutTime() {
        return womanLogoutTime;
    }

    public void setWomanLogoutTime(Long womanLogoutTime) {
        this.womanLogoutTime = womanLogoutTime;
    }

    public Long getManLogoutTime() {
        return manLogoutTime;
    }

    public void setManLogoutTime(Long manLogoutTime) {
        this.manLogoutTime = manLogoutTime;
    }

    public void divorce() {
        this.divorced = true;
        this.endTime = System.currentTimeMillis();
    }

    public boolean isDivorced() {
        return divorced;
    }
}

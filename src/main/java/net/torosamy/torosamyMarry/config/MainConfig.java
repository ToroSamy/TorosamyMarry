package net.torosamy.torosamyMarry.config;

import net.torosamy.torosamyCore.config.IConfigManage;

public class MainConfig implements IConfigManage {
    public Integer hugDistance = 3;
    public Integer kissDistance = 3;
    public Integer requestExpiredTime = 120;
    public Integer teleportWaitTime = 3;
    public String teleportWaitTimeBypassPermission = "torosamymarry.home.wait.time.bypass";
}

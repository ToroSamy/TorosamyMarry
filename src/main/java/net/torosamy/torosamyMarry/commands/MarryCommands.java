package net.torosamy.torosamyMarry.commands;

import net.torosamy.torosamyCore.teleport.TeleportTask;
import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyMarry.api.MarryAPI;
import net.torosamy.torosamyMarry.marry.Marry;
import net.torosamy.torosamyMarry.utils.ConfigUtil;
import org.bukkit.*;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.annotations.Permission;

import java.time.Duration;

public class MarryCommands {
    @Command(value = "marry sethome")
    @Permission("torosamymarry.sethome")
    @CommandDescription("设置脚下为共同的家")
    public void setHome(Player player) {
        if (!MarryAPI.isMarried(player.getName())) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.singleError));
            return;
        }

        Marry marry = MarryAPI.getMarry(player.getName());
        if (marry == null) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.singleError));
            return;
        }
        
        marry.setHome(player.getLocation());

        marry.save();

        player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.setHomeSelf));

        String otherName = marry.getOtherName(player.getName());
        if (otherName == null) {
            return;
        }

        Player other = Bukkit.getPlayer(otherName);
        if (other != null && other.isOnline()) {
            other.sendMessage(MessageUtil.component(ConfigUtil.langConfig.setHomeOther));
        }
    }
    @Command(value = "marry help")
    @Permission("torosamymarry.help")
    @CommandDescription("查看帮助")
    public void help(Player player) {
        ConfigUtil.langConfig.help.forEach(it-> {
            player.sendMessage(MessageUtil.component(player, it));
        });
    }

    @Command(value = "mtp")
    @Permission("torosamymarry.tp")
    @CommandDescription("传送至您的伴侣身边")
    public void mtp(Player player) {
        teleport(player);
    }
    @Command(value = "marry tp")
    @Permission("torosamymarry.tp")
    @CommandDescription("传送至您的伴侣身边")
    public void tp(Player player) {
        teleport(player);
    }

    private void teleport(Player player) {
        if (!MarryAPI.isMarried(player.getName())) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.singleError));
            return;
        }

        Marry marry = MarryAPI.getMarry(player.getName());
        if (marry == null) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.singleError));
            return;
        }

        String otherName = marry.getOtherName(player.getName());
        if (otherName == null) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.singleError));
            return;
        }

        Player other = Bukkit.getPlayer(otherName);
        if (other == null || !other.isOnline()) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.playerNotFound));
            return;
        }

        int cooldown = !player.hasPermission(ConfigUtil.mainConfig.teleportWaitTimeBypassPermission) ?
                ConfigUtil.mainConfig.teleportWaitTime : 0;

        TeleportTask.startTask(cooldown, player, other.getLocation());
    }

    @Command(value = "marry home")
    @Permission("torosamymarry.home")
    @CommandDescription("传送回共同的家")
    public void home(Player player) {
        teleportHome(player);
    }


    @Command(value = "mhome")
    @Permission("torosamymarry.home")
    @CommandDescription("传送回共同的家")
    public void mh(Player player) {
        teleportHome(player);
    }

    private void teleportHome(Player player) {
        if (!MarryAPI.isMarried(player.getName())) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.singleError));
            return;
        }

        Marry marry = MarryAPI.getMarry(player.getName());
        if (marry == null) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.singleError));
            return;
        }

        Location home = marry.getHome();
        
        if (home == null || !home.isWorldLoaded()) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.notSetAnyHome));
            return;
        }

        int cooldown = !player.hasPermission(ConfigUtil.mainConfig.teleportWaitTimeBypassPermission) ?
                ConfigUtil.mainConfig.teleportWaitTime : 0;

        TeleportTask.startTask(cooldown, player, home);
    }

    @Command(value = "marry time")
    @Permission("torosamymarry.time")
    @CommandDescription("查看结婚时长")
    public void duration(Player player) {
        if (!MarryAPI.isMarried(player.getName())) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.singleError));
            return;
        }

        Marry marry = MarryAPI.getMarry(player.getName());
        if (marry == null) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.singleError));
            return;
        }

        String startTime = MessageUtil.formatTimestamp(marry.getStartTime());

        player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.lookupStartTime.replaceAll("%time%", startTime)));
        player.sendMessage(formatDuration(System.currentTimeMillis() - marry.getStartTime()));
    }

    @Command(value = "kiss")
    @Permission("torosamymarry.kiss")
    @CommandDescription("亲吻您的伴侣")
    public void kiss(Player player) {
        if (!MarryAPI.isMarried(player.getName())) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.singleError));
            return;
        }

        Marry marry = MarryAPI.getMarry(player.getName());
        if (marry == null) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.singleError));
            return;
        }

        String otherName = marry.getOtherName(player.getName());
        if (otherName == null) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.playerNotFound));
            return;
        }

        Player partner = Bukkit.getPlayer(otherName);
        if (partner == null || !partner.isOnline()) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.playerNotFound));
            return;
        }

        Location playerLocation = player.getLocation();
        Location partnerLocation = partner.getLocation();

        if (ConfigUtil.mainConfig.kissDistance > 0) {
            if (!playerLocation.getWorld().getName().equals(partnerLocation.getWorld().getName()) ||
                playerLocation.distance(partnerLocation) > ConfigUtil.mainConfig.kissDistance) {

                player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.notNearby));
                return;
            }
        }
        
        player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1, 1);
        partner.playSound(partner.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1, 1);
        
        player.getWorld().spawnParticle(Particle.HEART, player.getLocation().add(0, 1, 0), 5, 0.5, 0.5, 0.5, 0.1);
        partner.getWorld().spawnParticle(Particle.HEART, partner.getLocation().add(0, 1, 0), 5, 0.5, 0.5, 0.5, 0.1);

        
        partner.showTitle(MessageUtil.title(
                MessageUtil.component(ConfigUtil.langConfig.kissBigTitle),
                MessageUtil.component(ConfigUtil.langConfig.kissSmallTitle)
        ));
    }

    @Command(value = "hug")
    @Permission("torosamymarry.hug")
    @CommandDescription("拥抱您的伴侣")
    public void hug(Player player) {
        if (!MarryAPI.isMarried(player.getName())) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.singleError));
            return;
        }

        Marry marry = MarryAPI.getMarry(player.getName());
        if (marry == null) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.singleError));
            return;
        }

        String otherName = marry.getOtherName(player.getName());
        if (otherName == null) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.playerNotFound));
            return;
        }

        Player partner = Bukkit.getPlayer(otherName);
        if (partner == null || !partner.isOnline()) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.playerNotFound));
            return;
        }

        Location playerLocation = player.getLocation();
        Location partnerLocation = partner.getLocation();

        if (ConfigUtil.mainConfig.hugDistance > 0) {
            if (!playerLocation.getWorld().getName().equals(partnerLocation.getWorld().getName()) ||
                playerLocation.distance(partnerLocation) > ConfigUtil.mainConfig.hugDistance) {
                
                player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.notNearby));
                return;
            }
        }

        player.getWorld().spawnParticle(Particle.HEART, player.getLocation().add(0, 1, 0), 5, 0.5, 0.5, 0.5, 0.1);
        partner.getWorld().spawnParticle(Particle.HEART, partner.getLocation().add(0, 1, 0), 5, 0.5, 0.5, 0.5, 0.1);


        partner.showTitle(MessageUtil.title(
                MessageUtil.component(ConfigUtil.langConfig.hugBigTitle),
                MessageUtil.component(ConfigUtil.langConfig.hugSmallTitle)
        ));
    }

    @Command(value = "marry divorce")
    @Permission("torosamymarry.divorce")
    @CommandDescription("离婚")
    public void divorce(Player player) {
        if (!MarryAPI.isMarried(player.getName())) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.singleError));
            return;
        }

        Marry marry = MarryAPI.getMarry(player.getName());
        
        if (marry == null) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.singleError));
            return;
        }

        String otherName = marry.getOtherName(player.getName());
        if (otherName == null) {
            player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.singleError));
            return;
        }

        marry.divorce();
        marry.save();
        
        
        player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.divorceSender));

        Player other = Bukkit.getPlayer(otherName);
        
        if (other != null && other.isOnline()) {
            other.sendMessage(MessageUtil.component(ConfigUtil.langConfig.divorceReceiver));
        }
    }

    public String formatDuration(long diffMs) {
        Duration duration = Duration.ofMillis(diffMs);

        String days = String.valueOf(duration.toDays());
        String hours = String.valueOf(duration.toHours() % 24);
        String minutes = String.valueOf(duration.toMinutes() % 60);
        String seconds = String.valueOf(duration.getSeconds() % 60);

        return MessageUtil.format(ConfigUtil.langConfig.durationFormat
                .replaceAll("%s%", seconds)
                .replaceAll("%d%", days)
                .replaceAll("%h%", hours)
                .replaceAll("%m%", minutes)
        );
    }
}

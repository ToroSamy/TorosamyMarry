package net.torosamy.torosamyMarry.commands;

import net.torosamy.torosamyCore.request.RequestManager;
import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyMarry.api.MarryAPI;
import net.torosamy.torosamyMarry.marry.MarryRequest;
import net.torosamy.torosamyMarry.utils.ConfigUtil;
import org.bukkit.command.CommandSender;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.annotations.Permission;

public class AdminCommands {
    @Command(value = "marryadmin reload")
    @Permission("torosamymarry.admin.reload")
    @CommandDescription("重载TorosamyMarry配置文件")
    public void reloadConfig(CommandSender sender) {
        RequestManager.clear(MarryRequest.class);

        ConfigUtil.reloadConfig();

        MarryAPI.load();

        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.reloadMessage));
    }
}

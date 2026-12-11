package net.torosamy.torosamyMarry.commands;

import net.torosamy.torosamyCore.request.RequestManager;
import net.torosamy.torosamyCore.script.type.Message;
import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyMarry.api.MarryAPI;
import net.torosamy.torosamyMarry.marry.MarryRequest;
import net.torosamy.torosamyMarry.utils.ConfigUtil;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotations.Argument;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.Permission;

public class RequestCommands {
    @Command(value = "marry groom <player>")
    @Permission("torosamymarry.use")
    public void groom(Player player, @Argument("player") Player receiver) {
        invite(player, receiver, true);
    }

    @Command(value = "marry bride <player>")
    @Permission("torosamymarry.use")
    public void bride(Player player, @Argument("player") Player receiver) {
        invite(player, receiver, false);
    }


    private void invite(Player sender, Player receiver, boolean groom) {
        if (MarryAPI.isMarried(sender.getName())) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.selfHasMarried));
            return;
        }

        if (MarryAPI.isMarried(receiver.getName())) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.targetHasMarried));
            return;
        }

        RequestManager.sendRequest(new MarryRequest(sender, receiver, groom));
    }

    @Command(value = "marry cancel <player>")
    @Permission("torosamymarry.use")
    public void cancel(Player sender, @Argument("player")Player receiver) {
        if (RequestManager.cancelRequest(receiver.getName(), receiver.getName(), MarryRequest.class)) {
            return;
        }

        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.marryRequestNotFound));
    }

    @Command(value = "marry accept <player>")
    @Permission("torosamymarry.use")
    public void accept(Player receiver, @Argument("player")Player sender) {
        if (MarryAPI.isMarried(sender.getName())) {
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.targetHasMarried));
            return;
        }

        if (MarryAPI.isMarried(receiver.getName())) {
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.selfHasMarried));
            return;
        }

        if (RequestManager.acceptRequest(receiver.getName(), sender.getName(), MarryRequest.class)) {
            return;
        }
        receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.marryRequestNotFound));
    }

    @Command(value = "marry deny <player>")
    @Permission("torosamymarry.use")
    public void deny(Player receiver, @Argument("player")Player sender) {
        if (MarryAPI.isMarried(sender.getName())) {
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.targetHasMarried));
            return;
        }

        if (MarryAPI.isMarried(receiver.getName())) {
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.selfHasMarried));
            return;
        }

        if (RequestManager.denyRequest(receiver.getName(), sender.getName(), MarryRequest.class)) {
            return;
        }

        receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.marryRequestNotFound));
    }
}

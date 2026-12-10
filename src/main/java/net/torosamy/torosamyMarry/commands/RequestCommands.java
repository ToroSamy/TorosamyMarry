package net.torosamy.torosamyMarry.commands;

import net.torosamy.torosamyCore.request.RequestManager;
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
        if (sender.getName().equals(receiver.getName())) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.invalidOperation));
            return;
        }


        if (!receiver.isOnline()) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.playerNotFound));
            return;
        }

        if (MarryAPI.isMarried(sender.getName())) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.selfHasMarried));
            return;
        }

        if (MarryAPI.isMarried(receiver.getName())) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.targetHasMarried));
            return;
        }

        RequestManager.getInstance().sendRequest(new MarryRequest(sender, receiver, groom), MarryRequest.class);
    }

    @Command(value = "marry cancel <player>")
    @Permission("torosamymarry.use")
    public void cancel(Player sender, @Argument("player")Player receiver) {
        RequestManager instance = RequestManager.getInstance();

        MarryRequest request = instance.getRequestByReceiverName(receiver.getName(), MarryRequest.class);

        if (request == null) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.marryNotFound));
            return;
        }

        if (!request.isSender(sender.getName())) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.marryNotFound));
            return;
        }

        instance.cancelRequest(request);
    }

    @Command(value = "marry accept <player>")
    @Permission("torosamymarry.use")
    public void accept(Player receiver, @Argument("player")Player sender) {
        RequestManager instance = RequestManager.getInstance();

        MarryRequest request = instance.getRequestBySenderName(sender.getName(), MarryRequest.class);

        if (request == null) {
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.marryNotFound));
            return;
        }


        if (!request.getReceiver().getName().equals(receiver.getName())) {
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.invalidOperation));
            return;
        }


        if (MarryAPI.isMarried(receiver.getName())) {
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.selfHasMarried));
            return;
        }

        if (MarryAPI.isMarried(sender.getName())) {
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.targetHasMarried));
            return;
        }



        instance.acceptRequest(request);
    }

    @Command(value = "marry deny <player>")
    @Permission("torosamymarry.use")
    public void deny(Player receiver, @Argument("player")Player sender) {
        RequestManager instance = RequestManager.getInstance();

        MarryRequest request = instance.getRequestBySenderName(sender.getName(), MarryRequest.class);

        if (request == null) {
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.marryNotFound));
            return;
        }

        if (!request.getReceiver().getName().equals(receiver.getName())) {
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.invalidOperation));
            return;
        }

        instance.denyRequest(request);
    }
}

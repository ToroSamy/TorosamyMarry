package net.torosamy.torosamyMarry.marry;


import net.kyori.adventure.text.Component;
import net.torosamy.torosamyCore.request.BaseRequest;
import net.torosamy.torosamyCore.request.RequestManager;
import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyMarry.api.MarryAPI;
import net.torosamy.torosamyMarry.utils.ConfigUtil;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.*;

public class MarryRequest extends BaseRequest {
    private final boolean groom;

    public MarryRequest(Player sender, Player receiver, boolean senderIsMan) {
        super(sender, receiver, ConfigUtil.mainConfig.requestExpiredTime);
        this.groom = senderIsMan;
    }
  

    public boolean isGroom() {
        return groom;
    }

    @Override
    public void onSend() {
        String time = String.valueOf(this.timeoutSeconds);

        sender.sendMessage(MessageUtil.component(receiver, ConfigUtil.langConfig.marrySenderRequestMessage.replace("%expired%", time)));
        sender.sendMessage(MessageUtil.component(receiver,
                ConfigUtil.langConfig.marrySenderRequestCancelMessage,
                ConfigUtil.langConfig.marrySenderRequestCancelHover,
                ConfigUtil.langConfig.marrySenderRequestCancelCommand
        ));

        receiver.sendMessage(MessageUtil.component(sender, ConfigUtil.langConfig.marryReceiverRequestMessage.replace("%expired%", time)));
        receiver.sendMessage(MessageUtil.component(sender,
                ConfigUtil.langConfig.marryReceiverRequestAcceptMessage,
                ConfigUtil.langConfig.marryReceiverRequestAcceptHover,
                ConfigUtil.langConfig.marryReceiverRequestAcceptCommand
        ));
        receiver.sendMessage(MessageUtil.component(sender,
                ConfigUtil.langConfig.marryReceiverRequestDenyMessage,
                ConfigUtil.langConfig.marryReceiverRequestDenyHover,
                ConfigUtil.langConfig.marryReceiverRequestDenyCommand
        ));
    }

    @Override
    public void onReverseRequestRefused() {
        return;
    }

    @Override
    public void onDuplicateRequestRefused() {
        return;
    }

    @Override
    public void onSendSelf() {
        sender.sendMessage(MessageUtil.component(MessageUtil.invalidTarget()));
    }

    @Override
    public void onAccept() {
        String manName = groom ? sender.getName() : receiver.getName();
        String womanName = groom ? receiver.getName() : sender.getName();

        Marry marry = new Marry(manName, womanName);

        if (MarryAPI.isMarried(receiver.getName())) {
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.selfHasMarried));
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.targetHasMarried));
            return;
        }

        if (MarryAPI.isMarried(sender.getName())) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.selfHasMarried));
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.targetHasMarried));
            return;
        }



        marry.save();
        MarryAPI.add(marry);


        Component bigTitle = MessageUtil.component(ConfigUtil.langConfig.requestAcceptBigTitle
                .replace("%woman_name%", womanName)
                .replace("%man_name%", manName)
        );

        Component smallTitle = MessageUtil.component(ConfigUtil.langConfig.requestAcceptSmallTitle
                .replace("%woman_name%", womanName)
                .replace("%man_name%", manName)
        );

        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.ENTITY_PLAYER_LEVELUP,1,1);
            onlinePlayer.showTitle(MessageUtil.title(bigTitle, smallTitle));
        }

        sender.sendMessage(MessageUtil.component(receiver, ConfigUtil.langConfig.marrySenderAccept));
        receiver.sendMessage(MessageUtil.component(sender, ConfigUtil.langConfig.marrySenderAccept));

        RequestManager.clearByName(manName, MarryRequest.class);
        RequestManager.clearByName(womanName, MarryRequest.class);
    }

    @Override
    public void onAutoCancel() {
        if (sender.isOnline()) {
            sender.sendMessage(MessageUtil.component(receiver, ConfigUtil.langConfig.marrySenderExpired));
        }

        if (receiver.isOnline()) {
            receiver.sendMessage(MessageUtil.component(sender, ConfigUtil.langConfig.marryReceiverExpired));
        }
    }

    @Override
    public void onManualCancel() {
        if (sender.isOnline()) {
            sender.sendMessage(MessageUtil.component(receiver, ConfigUtil.langConfig.marrySenderCancel));
        }

        if (receiver.isOnline()) {
            receiver.sendMessage(MessageUtil.component(sender, ConfigUtil.langConfig.marryReceiverCancel));
        }
    }

    @Override
    public void onDeny() {
        if (sender.isOnline()) {
            sender.sendMessage(MessageUtil.component(receiver, ConfigUtil.langConfig.marrySenderDeny));
        }

        if (receiver.isOnline()) {
            receiver.sendMessage(MessageUtil.component(sender,ConfigUtil.langConfig.marryReceiverDeny));
        }
    }

}

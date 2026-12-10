package net.torosamy.torosamyMarry.marry;

import net.kyori.adventure.text.Component;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.hover.content.Text;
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
    public void onTryToSendSame() {
        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.marryRepeat));
    }

    @Override
    public void onSend() {
        String time = String.valueOf(this.timeoutSeconds);

        sender.sendMessage(MessageUtil.component(receiver, ConfigUtil.langConfig.marrySenderMessage.replaceAll("%expired%", time)));
        sender.sendMessage(getComponent(
                MessageUtil.format(receiver, ConfigUtil.langConfig.marrySenderCancelMessage),
                MessageUtil.format(receiver, ConfigUtil.langConfig.marrySenderCancelHover),
                MessageUtil.format(receiver, ConfigUtil.langConfig.marrySenderCancelCommand)
        ));

        receiver.sendMessage(MessageUtil.component(sender, ConfigUtil.langConfig.marryReceiverMessage.replaceAll("%expired%", time)));
        receiver.sendMessage(getComponent(
                MessageUtil.format(sender, ConfigUtil.langConfig.marryReceiverAcceptMessage),
                MessageUtil.format(sender, ConfigUtil.langConfig.marryReceiverAcceptHover),
                MessageUtil.format(sender, ConfigUtil.langConfig.marryReceiverAcceptCommand)
        ));
        receiver.sendMessage(getComponent(
                MessageUtil.format(sender, ConfigUtil.langConfig.marryReceiverDenyMessage),
                MessageUtil.format(sender, ConfigUtil.langConfig.marryReceiverDenyHover),
                MessageUtil.format(sender, ConfigUtil.langConfig.marryReceiverDenyCommand)
        ));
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
                .replaceAll("%woman_name%", womanName)
                .replaceAll("%man_name%", manName)
        );

        Component smallTitle = MessageUtil.component(ConfigUtil.langConfig.requestAcceptSmallTitle
                .replaceAll("%woman_name%", womanName)
                .replaceAll("%man_name%", manName)
        );

        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            onlinePlayer.playSound(onlinePlayer.getLocation(), Sound.ENTITY_PLAYER_LEVELUP,1,1);
            onlinePlayer.showTitle(MessageUtil.title(bigTitle, smallTitle));
        }

        RequestManager.getInstance().clearByName(manName, MarryRequest.class);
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
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.marrySenderCancel.replace("%player_name%", receiver.getName())));
        }

        if (receiver.isOnline()) {
            receiver.sendMessage(MessageUtil.component(ConfigUtil.langConfig.marryReceiverCancel.replace("%player_name%", sender.getName())));
        }
    }

    @Override
    public void onDeny() {
        sender.sendMessage(MessageUtil.component(receiver, ConfigUtil.langConfig.marrySenderDeny));
        receiver.sendMessage(MessageUtil.component(sender,ConfigUtil.langConfig.marryReceiverDeny));
    }

    @Override
    public void onSendFailedByRepeat() {
        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.marryRepeat));
    }

    @Override
    public void onSendFailedByReceiverSent() {
        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.marryRepeat));
    }

    private TextComponent getComponent(String message, String hoverMessage, String command) {
        TextComponent textComponent = new TextComponent(message);

        textComponent.setHoverEvent(
                new HoverEvent(HoverEvent.Action.SHOW_TEXT, new Text(hoverMessage))
        );

        textComponent.setClickEvent(
                new ClickEvent(ClickEvent.Action.RUN_COMMAND, command)
        );

        return textComponent;
    }
}

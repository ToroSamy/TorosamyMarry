package net.torosamy.torosamyMarry.config;

import net.torosamy.torosamyCore.config.IConfigManage;

import java.util.List;

public class LangConfig implements IConfigManage {
    public String reloadMessage;
    public String playerNotFound;
    public String invalidOperation;

    public String selfHasMarried;
    public String targetHasMarried;


    public String requestAcceptBigTitle;
    public String requestAcceptSmallTitle;

    public String singleError;
    public String divorceSender;
    public String divorceReceiver;

    public String setHomeSelf;
    public String setHomeOther;


    public String notSetAnyHome;
    public String notNearby;


    public String partnerOfflineMessage;
    public String partnerOnlineMessage;
    public String partnerOnlineBigTitle;
    public String partnerOnlineSmallTitle;

    public String partnerOfflineBigTitle;
    public String partnerOfflineSmallTitle;

    public String kissBigTitle;
    public String kissSmallTitle;

    public String hugBigTitle;
    public String hugSmallTitle;
    public String durationFormat;
    public String lookupStartTime;
    public String placeholderApiMarried;
    public String placeholderApiUnmarried;
    public List<String> help;

    public String marryRequestNotFound;

    public String marryReceiverAccept;
    public String marrySenderAccept;

    public String marryReceiverDeny;
    public String marrySenderDeny;

    public String marrySenderExpired;
    public String marryReceiverExpired;

    public String marrySenderCancel;
    public String marryReceiverCancel;

    public String marrySenderRequestMessage;
    public String marrySenderRequestCancelMessage;
    public String marrySenderRequestCancelHover;
    public String marrySenderRequestCancelCommand;
    public String marryReceiverRequestMessage;
    public String marryReceiverRequestAcceptMessage;
    public String marryReceiverRequestAcceptHover;
    public String marryReceiverRequestAcceptCommand;
    public String marryReceiverRequestDenyMessage;
    public String marryReceiverRequestDenyHover;
    public String marryReceiverRequestDenyCommand;
}

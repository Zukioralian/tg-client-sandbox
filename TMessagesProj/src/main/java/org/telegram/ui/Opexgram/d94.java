package org.telegram.ui.Opexgram;

import android.text.TextUtils;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.messenger.UserObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;

import java.util.ArrayList;
import java.util.Locale;

public abstract class d94 {
    public static long a;
    public static String b;
    public static String c;

    public static String a(boolean z) {
        StringBuilder sb = new StringBuilder(z
                ? "You are a helpful AI assistant in Telegram. "
                : "You are a helpful AI assistant. ");
        sb.append("Always answer in ");
        String lang;
        try {
            Locale locale = LocaleController.getInstance().getCurrentLocale();
            lang = locale == null ? null : locale.getDisplayLanguage(Locale.ENGLISH);
            if (TextUtils.isEmpty(lang)) {
                lang = "English";
            }
        } catch (Throwable unused) {
            lang = "English";
        }
        sb.append(lang);
        sb.append(". ");
        sb.append("Be concise and clear. ");
        if (z) {
            sb.append("You are replying in a Telegram chat. ");
            sb.append("Use the provided chat context to answer accurately.");
        } else {
            sb.append("Summarize or answer based on the provided messages.");
        }
        sb.append(" Do not invent facts.");
        return sb.toString();
    }

    public static int b(ArrayList<MessageObject> list, MessageObject target) {
        if (list == null || list.isEmpty()) {
            return -1;
        }
        int idx = target == null ? -1 : list.indexOf(target);
        if (idx >= 0) {
            return idx;
        }
        for (int i = 0; i < list.size(); i++) {
            MessageObject obj = list.get(i);
            if (obj != null && obj.contentType == 2) {
                return i;
            }
        }
        return -1;
    }

    public static String c(int currentAccount, MessageObject messageObject) {
        if (messageObject.isOut()) {
            return LocaleController.getString(R.string.FromYou);
        }
        long senderId = messageObject.getSenderId();
        MessagesController mc = MessagesController.getInstance(currentAccount);
        if (senderId > 0) {
            TLGen_User user = mc.getUser(senderId);
            String name = user == null ? null : UserObject.getUserName(user);
            if (TextUtils.isEmpty(name)) {
                return "User";
            }
            return name;
        }
        TLGen_Chat chat = mc.getChat(-senderId);
        if (chat != null && !TextUtils.isEmpty(chat.title)) {
            return chat.title;
        }
        return "Chat";
    }

    public static String d(ArrayList<MessageObject> list) {
        if (list != null && !list.isEmpty()) {
            return list.size() + "_" + list.get(list.size() - 1).getId();
        }
        return "";
    }

    public static ArrayList<MessageObject> e(int limit, ArrayList<MessageObject> list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList<>();
        }
        if (list.size() <= limit) {
            return new ArrayList<>(list);
        }
        return new ArrayList<>(list.subList(list.size() - limit, list.size()));
    }

    public static String f(MessageObject messageObject) {
        TLRPC.Message owner = messageObject.messageOwner;
        String text = owner == null ? null : owner.message;
        if (TextUtils.isEmpty(text)) {
            CharSequence cs = messageObject.messageText;
            text = cs == null ? null : cs.toString();
        }
        if (TextUtils.isEmpty(text)) {
            return null;
        }
        String trimmed = text.replace('\n', ' ').trim();
        if (trimmed.length() > 700) {
            return trimmed.substring(0, 700) + "…";
        }
        return trimmed;
    }
}

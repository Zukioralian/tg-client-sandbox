package org.telegram.ui.Opexgram;

import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.MessageObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/** Exports a list of MessageObjects to JSON or plain text. */
public final class OpexgramChatExport {

    public static String toJson(List<MessageObject> messages) {
        try {
            JSONArray arr = new JSONArray();
            for (int i = 0; i < messages.size(); i++) {
                MessageObject msg = messages.get(i);
                if (msg == null || msg.messageOwner == null) {
                    continue;
                }
                JSONObject obj = new JSONObject();
                obj.put("id", msg.getId());
                obj.put("date", msg.messageOwner.date);
                obj.put("from_id", msg.getFromChatId());
                if (msg.messageText != null) {
                    obj.put("text", msg.messageText.toString());
                }
                arr.put(obj);
            }
            return arr.toString(2);
        } catch (Throwable e) {
            return "[]";
        }
    }

    public static String toPlainText(List<MessageObject> messages) {
        StringBuilder sb = new StringBuilder();
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
        for (int i = 0; i < messages.size(); i++) {
            MessageObject msg = messages.get(i);
            if (msg == null || msg.messageOwner == null) {
                continue;
            }
            String dateStr = fmt.format(new Date(msg.messageOwner.date * 1000L));
            sb.append("[").append(dateStr).append("] ");
            if (msg.messageText != null) {
                sb.append(msg.messageText);
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}

package org.telegram.ui.Opexgram;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;

import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.R;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.BulletinFactory;

import java.util.ArrayList;

public final class i74 implements m74 {
    public final Bulletin[] a;
    public final eh4 b;
    public final String c;
    public final wj0 d;
    public final BaseFragment e;
    public final int f;
    public final long h;
    public final MessageObject l;
    public final MessageObject n;
    public final int p;

    public i74(Bulletin[] bulletin, eh4 fx, String question, wj0 restore,
               BaseFragment fragment, int account, long dialogId,
               MessageObject replyMessage, MessageObject replyTopMessage, int answerLimit) {
        this.a = bulletin;
        this.b = fx;
        this.c = question;
        this.d = restore;
        this.e = fragment;
        this.f = account;
        this.h = dialogId;
        this.l = replyMessage;
        this.n = replyTopMessage;
        this.p = answerLimit;
    }

    @Override
    public final void d(String answer, String error) {
        Bulletin bulletin = a[0];
        if (bulletin != null) {
            try {
                bulletin.hide();
            } catch (Throwable t) {
                FileLog.e(t, false);
            }
            a[0] = null;
        }
        String result = null;
        if (!TextUtils.isEmpty(answer)) {
            result = answer.trim();
            String prefix = li7.a(-0x4678721628L);
            while (result.startsWith(prefix)) {
                result = result.substring(1).trim();
            }
            if (result.isEmpty()) {
                result = null;
            }
        }
        if (TextUtils.isEmpty(result)) {
            b.c(true);
            try {
                d.run(c);
            } catch (Throwable t) {
                FileLog.e(t, false);
            }
            String title = LocaleController.getString(R.string.OpexgramAiAskFailed);
            BulletinFactory factory = BulletinFactory.global();
            Bulletin failed = TextUtils.isEmpty(error)
                    ? factory.createSimpleBulletin(R.raw.error, title)
                    : factory.createSimpleBulletin(R.raw.error, title, error);
            failed.show();
            return;
        }
        BaseFragment fragment = e;
        android.view.View enterView = null;
        if (fragment instanceof ChatActivity) {
            enterView = ((ChatActivity) fragment).getChatActivityEnterView();
        }
        b.b(0, enterView);
        if (result.length() > p) {
            int end = Math.max(1, p - 1);
            result = result.substring(0, end).trim() + li7.a(-0x4478721628L);
        }
        try {
            SpannableStringBuilder text = new SpannableStringBuilder(result);
            CharSequence[] textArray = new CharSequence[]{text};
            ArrayList<TLRPC.MessageEntity> entities = MediaDataController.getInstance(f).getEntities(textArray, true);
            if (entities == null) {
                entities = new ArrayList<>();
            }
            MediaDataController.offsetEntities(entities, c.length() + 2);
            TLRPC.TL_messageEntityBold bold = new TLRPC.TL_messageEntityBold();
            bold.offset = 0;
            bold.length = c.length();
            entities.add(0, bold);
            String message = new StringBuilder()
                    .append(c)
                    .append(li7.a(-0x4178721628L))
                    .append(textArray[0])
                    .toString();
            SendMessagesHelper.SendMessageParams params = SendMessagesHelper.SendMessageParams.of(
                    message, h, l, n, null, true, entities, null, null, true, 0, 0, null, false);
            SendMessagesHelper.getInstance(f).sendMessage(params);
        } catch (Throwable t) {
            FileLog.e(t, false);
        }
    }
}

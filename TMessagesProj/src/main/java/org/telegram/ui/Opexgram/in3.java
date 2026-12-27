package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.Emoji;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;

import org.telegram.messenger.UserObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AvatarDrawable;
import org.telegram.ui.Components.AvatarsImageView;
import org.telegram.ui.Components.BackupImageView;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.TextHelper;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;

public final class in3 {
    public final List a;
    public final Theme.ResourcesProvider b;
    public final BottomSheet c;
    public final h31 d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [android.view.View, h31, org.telegram.ui.Stories.recorder.ButtonWithCounterView] */
    public in3(BaseFragment baseFragment, List list, jn3 jn3Var) {
        boolean z;
        boolean z2;
        String formatPluralString;
        this.a = list;
        Theme.ResourcesProvider resourceProvider = baseFragment.getResourceProvider();
        this.b = resourceProvider;
        Activity parentActivity = baseFragment.getParentActivity();
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(AndroidUtilities.dp(16.0f), AndroidUtilities.dp(20.0f), AndroidUtilities.dp(16.0f), AndroidUtilities.dp(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.addView(mn3.c(110, baseFragment), LayoutHelper.createLinear(110, 110, 1));
        TextView makeTextView = TextHelper.makeTextView(parentActivity, 20.0f, Theme.key_dialogTextBlack, true, resourceProvider);
        makeTextView.setGravity(17);
        makeTextView.setText(LocaleController.getString(R.string.OpexgramDeleteMyMessages));
        linearLayout.addView(makeTextView, LayoutHelper.createLinear(-1, -2, 0.0f, 12.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(parentActivity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(AndroidUtilities.dp(2.0f), 0, AndroidUtilities.dp(12.0f), 0);
        linearLayout2.setBackground(Theme.createRoundRectDrawable(AndroidUtilities.dp(14.0f), Theme.getColor(Theme.key_groupcreate_spanBackground, resourceProvider)));
        int currentAccount = baseFragment.getCurrentAccount();
        int i = 24;
        if (list.size() == 1) {
            Long l = (Long) list.get(0);
            long longValue = l.longValue();
            BackupImageView backupImageView = new BackupImageView(parentActivity);
            backupImageView.setRoundRadius(AndroidUtilities.dp(12.0f));
            AvatarDrawable avatarDrawable = new AvatarDrawable();
            MessagesController messagesController = MessagesController.getInstance(currentAccount);
            if (longValue > 0) {
                TLRPC.User user = messagesController.getUser(l);
                if (UserObject.isUserSelf(user)) {
                    avatarDrawable.setAvatarType(1);
                    avatarDrawable.setScaleSize(0.6f);
                    backupImageView.setImageDrawable(avatarDrawable);
                } else {
                    avatarDrawable.setInfo(currentAccount, user);
                    backupImageView.setForUserOrChat(user, avatarDrawable);
                }
                z = true;
            } else {
                z = true;
                TLRPC.Chat chat = messagesController.getChat(Long.valueOf(-longValue));
                avatarDrawable.setInfo(currentAccount, chat);
                backupImageView.setForUserOrChat(chat, avatarDrawable);
                if (ChatObject.isForum(chat)) {
                    backupImageView.setRoundRadius(AndroidUtilities.dp(7.2000003f));
                }
            }
            linearLayout2.addView(backupImageView, LayoutHelper.createLinear(24, 24));
            formatPluralString = UserObject.isUserSelf(MessagesController.getInstance(currentAccount).getUser(l)) ? LocaleController.getString(R.string.SavedMessages) : DialogObject.getName(currentAccount, longValue);
            z2 = false;
        } else {
            z = true;
            int min = Math.min(3, list.size());
            AvatarsImageView avatarsImageView = new AvatarsImageView(parentActivity, false);
            avatarsImageView.setStyle(11);
            MessagesController messagesController2 = MessagesController.getInstance(currentAccount);
            int i2 = 0;
            while (i2 < min) {
                Long l2 = (Long) list.get(i2);
                int i3 = i;
                long longValue2 = l2.longValue();
                avatarsImageView.setObject(i2, currentAccount, longValue2 > 0 ? messagesController2.getUser(l2) : messagesController2.getChat(Long.valueOf(-longValue2)));
                i2++;
                i = i3;
            }
            avatarsImageView.setCount(min);
            z2 = false;
            avatarsImageView.commitTransition(false);
            linearLayout2.addView(avatarsImageView, LayoutHelper.createLinear(((min - 1) * 12) + 24, i));
            formatPluralString = LocaleController.formatPluralString("Chats", list.size(), new Object[0]);
        }
        TextView makeTextView2 = TextHelper.makeTextView(parentActivity, 14.0f, Theme.key_groupcreate_spanText, z2, resourceProvider);
        makeTextView2.setSingleLine(z);
        makeTextView2.setEllipsize(TextUtils.TruncateAt.END);
        makeTextView2.setMaxWidth(AndroidUtilities.dp(220.0f));
        makeTextView2.setText(Emoji.replaceEmoji(formatPluralString, makeTextView2.getPaint().getFontMetricsInt(), z2));
        linearLayout2.addView(makeTextView2, LayoutHelper.createLinear(-2, -2, 16, 8, 0, 0, 0));
        linearLayout.addView(linearLayout2, LayoutHelper.createLinear(-2, 28, 1, 0, 12, 0, 0));
        linearLayout.addView(a(parentActivity, R.drawable.msg_groups, R.string.OpexgramDeleteMyMessagesEveryone), LayoutHelper.createLinear(-1, -2, 8.0f, 20.0f, 8.0f, 0.0f));
        linearLayout.addView(a(parentActivity, R.drawable.msg_block, R.string.OpexgramDeleteMyMessagesForever), LayoutHelper.createLinear(-1, -2, 8.0f, 12.0f, 8.0f, 0.0f));
        h31 h31Var = new h31(parentActivity, Theme.getColor(Theme.key_color_red, this.b), this.b);
        this.d = h31Var;
        h31Var.setText(LocaleController.getString(R.string.Delete), false);
        h31Var.setOnClickListener(new e32(this, jn3Var, (byte) 26));
        linearLayout.addView((View) h31Var, LayoutHelper.createLinear(-1, 48, 0.0f, 24.0f, 0.0f, 0.0f));
        ButtonWithCounterView buttonWithCounterView = new ButtonWithCounterView(parentActivity, false, this.b);
        buttonWithCounterView.setText(LocaleController.getString(R.string.Cancel), false);
        buttonWithCounterView.setOnClickListener(new o72(this, (byte) 25));
        linearLayout.addView((View) buttonWithCounterView, (ViewGroup.LayoutParams) LayoutHelper.createLinear(-1, 48, 0.0f, 4.0f, 0.0f, 0.0f));
        BottomSheet.Builder builder = new BottomSheet.Builder(parentActivity, false, this.b);
        builder.setCustomView(linearLayout);
        BottomSheet create = builder.create();
        this.c = create;
        create.fixNavigationBar(Theme.getColor(Theme.key_dialogBackground, this.b));
    }

    public final LinearLayout a(Activity activity, int i, int i2) {
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(i);
        int i3 = Theme.key_dialogIcon;
        Theme.ResourcesProvider resourcesProvider = this.b;
        imageView.setColorFilter(new PorterDuffColorFilter(Theme.getColor(i3, resourcesProvider), PorterDuff.Mode.SRC_IN));
        linearLayout.addView(imageView, LayoutHelper.createLinear(24, 24));
        TextView makeTextView = TextHelper.makeTextView(activity, 15.0f, Theme.key_dialogTextBlack, false, resourcesProvider);
        makeTextView.setText(LocaleController.getString(i2));
        linearLayout.addView(makeTextView, LayoutHelper.createLinear(-1, -2, 16, 16, 0, 0, 0));
        return linearLayout;
    }
}

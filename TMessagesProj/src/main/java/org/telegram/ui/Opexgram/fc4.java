package org.telegram.ui.Opexgram;

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.UserObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class fc4 extends UniversalFragment implements NotificationCenter.NotificationCenterDelegate {
    public static final int[] b = {R.string.BusinessBotPermissionsMessagesReply, R.string.BusinessBotPermissionsMessagesMarkAsRead, R.string.BusinessBotPermissionsMessagesDeleteSent, R.string.BusinessBotPermissionsMessagesDeleteReceived, R.string.BusinessBotPermissionsProfileName, R.string.BusinessBotPermissionsProfileBio, R.string.BusinessBotPermissionsProfilePicture, R.string.BusinessBotPermissionsProfileUsername, R.string.BusinessBotPermissionsGiftsView, R.string.BusinessBotPermissionsGiftsSell, R.string.BusinessBotPermissionsGiftsSettings, R.string.BusinessBotPermissionsGiftsTransfer, R.string.BusinessBotPermissionsGiftsTransferStars, R.string.BusinessBotPermissionsStories};
    public final ArrayList a = new ArrayList();

    @Override
    public android.view.View createView(android.content.Context context) {
        android.view.View createView = super.createView(context);
        this.listView.setSections();
        return createView;
    }

    @Override
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        UniversalRecyclerView universalRecyclerView;
        if (i != NotificationCenter.botEventsUpdated || (universalRecyclerView = this.listView) == null) {
            return;
        }
        universalRecyclerView.adapter.update(true);
    }

    @Override
    public void fillItems(ArrayList arrayList, UniversalAdapter universalAdapter) {
        String formatString;
        ArrayList arrayList2 = this.a;
        arrayList2.clear();
        for (dc4 dc4Var : ec4.c(this.currentAccount)) {
            TLRPC.User user = getMessagesController().getUser(Long.valueOf(dc4Var.b));
            if (user != null) {
                UItem asProfileCell = UItem.asProfileCell(user);
                asProfileCell.id = arrayList2.size() + 100;
                if (dc4Var.d) {
                    formatString = LocaleController.getString(R.string.OpexgramBotBusinessPaused);
                } else {
                    formatString = LocaleController.formatString(R.string.OpexgramBotBusinessRightsCount, Integer.valueOf(Integer.bitCount(dc4Var.e & 16383)));
                }
                asProfileCell.subtext = formatString;
                arrayList.add(asProfileCell);
                arrayList2.add(dc4Var);
            }
        }
        if (arrayList2.isEmpty()) {
            x93.D(R.string.OpexgramBotBusinessEmpty, -1, arrayList);
        }
        TLRPC.User currentUser = getUserConfig().getCurrentUser();
        w80.q((currentUser == null || !currentUser.bot_business) ? R.string.OpexgramBotBusinessOff : R.string.OpexgramBotBusinessInfo, arrayList);
    }

    @Override
    public void onClick(UItem uItem, View view, int i, float f, float f2) {
        int i2 = uItem.id - 100;
        if (i2 >= 0) {
            ArrayList arrayList = this.a;
            if (i2 >= arrayList.size() || getContext() == null) {
                return;
            }
            dc4 dc4Var = (dc4) arrayList.get(i2);
            TLRPC.User user = getMessagesController().getUser(Long.valueOf(dc4Var.b));
            if (user != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = dc4Var.c;
                if (i3 > 0) {
                    spannableStringBuilder.append(LocaleController.formatString(R.string.OpexgramBotBusinessSince, LocaleController.formatDateAudio(i3, false)));
                }
                if (dc4Var.d) {
                    spannableStringBuilder.append(li7.a(spannableStringBuilder.length() > 0 ? -222928003274280L : -222936593208872L)).append(LocaleController.getString(R.string.OpexgramBotBusinessPaused));
                }
                spannableStringBuilder.append(li7.a(spannableStringBuilder.length() > 0 ? -222940888176168L : -222953773078056L)).append(LocaleController.getString(R.string.BusinessBotPermissionsMessagesRead));
                for (int i4 = 0; i4 < 14; i4++) {
                    if ((dc4Var.e & (1 << i4)) != 0) {
                        spannableStringBuilder.append(li7.a(-222958068045352L)).append(LocaleController.getString(b[i4]));
                    }
                }
                of4.r(R.string.Close, new AlertDialog.Builder(getContext(), getResourceProvider()).setTitle(UserObject.getUserName(user)).setMessage(spannableStringBuilder).setPositiveButton(LocaleController.getString(R.string.SendMessage), new e94(this, dc4Var, (byte) 3)), null);
            }
        }
    }

    @Override
    public boolean onFragmentCreate() {
        getNotificationCenter().addObserver(this, NotificationCenter.botEventsUpdated);
        ec4.d(this.currentAccount);
        return super.onFragmentCreate();
    }

    @Override
    public void onFragmentDestroy() {
        getNotificationCenter().removeObserver(this, NotificationCenter.botEventsUpdated);
        super.onFragmentDestroy();
    }

}

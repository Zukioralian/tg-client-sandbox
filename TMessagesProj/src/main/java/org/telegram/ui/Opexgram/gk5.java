package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.View;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.BottomSheetWithRecyclerListView;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;

import java.util.ArrayList;

public final class gk5 extends BottomSheetWithRecyclerListView implements nm4 {
    public final int a;
    public final om4 b;
    public UniversalAdapter c;

    public gk5(Context context, int i, Theme.ResourcesProvider resourcesProvider) {
        super(context, null, false, false, false, resourcesProvider);
        this.a = i;
        this.b = om4.d(i);
        this.topPadding = 0.25f;
        fixNavigationBar();
        this.recyclerListView.setOnItemClickListener((view, position) -> m0(position, view));
        this.getActionBar().setTitle(LocaleController.getString(R.string.OpexgramScheduledGiftsTitle));
        this.c.update(false);
    }

    @Override
    public final RecyclerListView.SelectionAdapter createAdapter(RecyclerListView recyclerListView) {
        UniversalAdapter universalAdapter = new UniversalAdapter(
                this.recyclerListView,
                getContext(),
                this.a,
                0,
                true,
                new ld5(this, (byte) 6),
                this.resourcesProvider
        );
        this.c = universalAdapter;
        return universalAdapter;
    }

    @Override
    public final void dismiss() {
        this.b.d.remove(this);
        super.dismiss();
    }

    @Override
    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramScheduledGiftsTitle);
    }

    public final void l0(String str) {
        new AlertDialog.Builder(getContext(), this.resourcesProvider)
                .setTitle(LocaleController.getString(R.string.OpexgramScheduledGiftCancelTitle))
                .setMessage(LocaleController.getString(R.string.OpexgramScheduledGiftCancelMessage))
                .setPositiveButton(LocaleController.getString(R.string.OpexgramScheduledGiftCancel), new a25(this, str, (byte) 14))
                .setNegativeButton(LocaleController.getString(R.string.Back), null)
                .makeRed(-1)
                .show();
    }

    public final void m0(int i, View view) {
        UItem item = this.c.getItem(i - 1);
        if (item != null && (item.object instanceof mm4)) {
            mm4 mm4Var = (mm4) item.object;
            if (mm4Var.l == 1) {
                BulletinFactory.of(this.container, this.resourcesProvider)
                        .createSimpleBulletin(R.raw.chats_infotip, LocaleController.getString(R.string.OpexgramScheduledGiftSending))
                        .show();
                return;
            }
            String str = mm4Var.a;
            ItemOptions.makeOptions(this.container, this.resourcesProvider, view)
                    .setDrawScrim(false)
                    .add(R.drawable.msg_send, LocaleController.getString(R.string.OpexgramScheduledGiftSendNow), new dk5(this, str, (byte) 0))
                    .add(R.drawable.msg_calendar2, LocaleController.getString(R.string.OpexgramScheduledGiftChangeTime), new dk5(this, str, (byte) 1))
                    .add(R.drawable.msg_delete, LocaleController.getString(R.string.OpexgramScheduledGiftCancel), true, new dk5(this, str, (byte) 2))
                    .show();
        }
    }

    public final void n0(String str, Integer num) {
        int intValue = num.intValue();
        om4 om4Var = this.b;
        mm4 e = om4Var.e(str);
        if (e != null && e.l != 1) {
            int currentTime = ConnectionsManager.getInstance(om4Var.a).getCurrentTime();
            e.l = 0;
            e.k = 0;
            e.n = null;
            boolean z = intValue == 2147483646 && e.b > 0;
            e.h = z;
            if (intValue != 2147483646) {
                currentTime = Math.max(currentTime + 1, intValue);
            }
            e.i = currentTime;
            e.j = currentTime;
            om4Var.k(false);
            om4Var.h();
            om4Var.j();
        }
        mm4 e2 = om4Var.e(str);
        String string;
        if (e2 != null && e2.h) {
            string = LocaleController.getString(R.string.OpexgramScheduledGiftMovedOnline);
        } else {
            string = LocaleController.formatString(R.string.OpexgramScheduledGiftMoved, LocaleController.formatShortDateTime(num.intValue()));
        }
        BulletinFactory.of(this.container, this.resourcesProvider)
                .createSimpleBulletin(R.raw.chats_infotip, string)
                .show();
    }

    public final void o0(String str) {
        mm4 e = this.b.e(str);
        if (e == null) {
            return;
        }
        AlertsCreator.createScheduleDatePickerDialog(
                getContext(),
                LocaleController.getString(R.string.OpexgramScheduledGiftPickerTitle),
                e.b,
                e.i,
                0,
                true,
                (notify, scheduleDate, scheduleRepeatPeriod) -> n0(str, scheduleDate),
                null,
                new AlertsCreator.ScheduleDatePickerColors(this.resourcesProvider),
                this.resourcesProvider
        );
    }

    @Override
    public final void show() {
        ArrayList arrayList = this.b.d;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        super.show();
    }
}

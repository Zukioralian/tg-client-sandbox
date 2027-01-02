package org.telegram.ui.Opexgram;
import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import org.telegram.messenger.LocationController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Cells.ManageChatUserCell;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.Components.TopicsTabsView;
import org.telegram.ui.Components.VideoPlayer;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocationActivity;
import org.telegram.ui.NewsHiddenChannelsActivity;

public final /* synthetic */ class pk0 implements AlertsCreator.ScheduleDatePickerDelegate, AlertDialog.OnButtonClickListener, LocationActivity.LocationActivityDelegate, ok3, ManageChatUserCell.ManageChatUserCellDelegate, li5, MessagesStorage.BooleanCallback, q81 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pk0(long j, zr zrVar) {
        this.a = (byte) 6;
        this.b = j;
        this.c = zrVar;
    }

    @Override // li5
    public final Object apply(Object obj) {
        zr zrVar = (zr) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.b));
        String str = zrVar.a;
        o05 o05Var = zrVar.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(p05.a(o05Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(p05.a(o05Var)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // q81
    public final s81 createDataSource() {
        s81 opex_lambda$mediaSourceFromUri$0;
        opex_lambda$mediaSourceFromUri$0 = ((VideoPlayer) this.c).opex_lambda$mediaSourceFromUri$0(this.b);
        return opex_lambda$mediaSourceFromUri$0;
    }

    public final void didSelectDate(boolean z, int i, int i2) {
        ChatAttachAlert.e0((ChatAttachAlert) this.c, this.b, z, i, i2);
    }

    public final void didSelectLocation(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 2:
                FragmentContextView.d((LocationController.SharingLocationInfo) obj, this.b, messageMedia, i, z, i2, j);
                break;
            default:
                LaunchActivity.n((int[]) obj, this.b, messageMedia, i, z, i2, j);
                break;
        }
    }

    @Override // ok3
    public final Object e(wi3 wi3Var, rh3 rh3Var, int i) {
        try {
            return wi3Var.o(rh3Var, sj2.u(zd3.a(rh3Var.c, (Bundle) this.c)), 0, this.b);
        } catch (RuntimeException e) {
            ak7.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return lo8.b(e);
        }
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        DialogsActivity.N0((DialogsActivity) this.c, this.b, alertDialog, i);
    }

    public final boolean onOptionsButtonCheck(ManageChatUserCell manageChatUserCell, boolean z) {
        return NewsHiddenChannelsActivity.ChannelRow.a((Utilities.Callback2) this.c, this.b, manageChatUserCell, z);
    }

    @Override // org.telegram.messenger.MessagesStorage.BooleanCallback
    public final void run(boolean z) {
        TopicsTabsView.a((TopicsTabsView) this.c, this.b, z);
    }

    public /* synthetic */ pk0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}

package org.telegram.ui.Opexgram;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.utils.PhotoUtilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Cells.CheckBoxCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.ImageUpdater;
import org.telegram.ui.Components.NumberPicker;
import org.telegram.ui.Components.ScrimOptions;
import org.telegram.ui.Gifts.GiftMessageBottomSheet;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.NewsLinks;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stories.recorder.PreviewView;
import org.telegram.ui.Stories.recorder.StoryEntry;
import org.telegram.ui.TON.GramEarningsWithdraw;
import org.telegram.ui.TwoStepVerificationActivity;

public final /* synthetic */ class tb implements NumberPicker.OnValueChangeListener, AlertsCreator.ScheduleDatePickerDelegate, df1, TwoStepVerificationActivity.TwoStepVerificationActivityDelegate, AlertDialog.OnButtonClickListener, ImageUpdater.ImageUpdaterDelegate, StoryEntry.DecodeBitmap, GiftMessageBottomSheet.Callback, xb6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tb(long j, NumberPicker numberPicker, NumberPicker numberPicker2, NumberPicker numberPicker3) {
        this.a = (byte) 0;
        this.b = j;
        this.c = numberPicker;
        this.d = numberPicker2;
        this.e = numberPicker3;
    }

    public final ScheduledFuture a(final j53 j53Var) {
        byte b = this.a;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        final cf1 cf1Var = (cf1) this.c;
        switch (b) {
            case 2:
                return cf1Var.b.schedule((Runnable) new af1(cf1Var, (Runnable) obj2, j53Var, (byte) 1), j, (TimeUnit) obj);
            default:
                final Callable callable = (Callable) obj2;
                return cf1Var.b.schedule(new Callable() { // from class: bf1
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return cf1Var.a.submit((Runnable) new i51(callable, j53Var, (byte) 11));
                    }
                }, j, (TimeUnit) obj);
        }
    }

    public final Object b() {
        bp0 bp0Var = (bp0) this.c;
        Iterable iterable = (Iterable) this.d;
        zr zrVar = (zr) this.e;
        ni5 ni5Var = (ni5) bp0Var.c;
        ni5Var.getClass();
        if (iterable.iterator().hasNext()) {
            String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(ni5.g(iterable));
            SQLiteDatabase a = ni5Var.a();
            a.beginTransaction();
            try {
                a.compileStatement(concat).execute();
                Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (rawQuery.moveToNext()) {
                    try {
                        ni5Var.e(rawQuery.getInt(0), r03.MAX_RETRIES_REACHED, rawQuery.getString(1));
                    } catch (Throwable th) {
                        rawQuery.close();
                        throw th;
                    }
                }
                rawQuery.close();
                a.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                a.setTransactionSuccessful();
            } finally {
                a.endTransaction();
            }
        }
        ni5Var.c(new pk0(((pu0) bp0Var.g).f() + this.b, zrVar));
        return null;
    }

    public final boolean canFinishFragment() {
        return true;
    }

    @Override // org.telegram.ui.Stories.recorder.StoryEntry.DecodeBitmap
    public final Bitmap decode(BitmapFactory.Options options) {
        Bitmap opex_lambda$setupImage$3;
        opex_lambda$setupImage$3 = ((PreviewView) this.c).opex_lambda$setupImage$3((StoryEntry) this.d, this.b, (String) this.e, options);
        return opex_lambda$setupImage$3;
    }

    public final void didEnterPassword(TLGen_InputCheckPasswordSRP inputCheckPasswordSRP) {
        GramEarningsWithdraw.withdraw((BaseFragment) this.c, this.b, inputCheckPasswordSRP, (TwoStepVerificationActivity) this.d, (Utilities.Callback2) this.e, null);
    }

    public final void didSelectDate(boolean z, int i, int i2) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 1:
                ChatActivity.l((ChatActivity) obj3, (ArrayList) obj2, this.b, (ScrimOptions) obj, z, i, i2);
                break;
            default:
                NewsLinks.m((NewsLinks) obj3, (ArrayList) obj2, this.b, (ScrimOptions) obj, z, i, i2);
                break;
        }
    }

    public final void didStartUpload(boolean z, boolean z2) {
    }

    public final void didUploadFailed() {
    }

    public final void didUploadPhoto(TLGen_InputFile inputFile, TLGen_InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        PhotoUtilities.b((ChatActivity) this.c, (TLRPC.FileLocation[]) this.d, (TLRPC.FileLocation[]) this.e, this.b, inputFile, inputFile2, d, str, photoSize, photoSize2, z, videoSize);
    }

    public final PhotoViewer.PlaceProviderObject getCloseIntoObject() {
        return null;
    }

    public final String getInitialSearchString() {
        return null;
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        GroupCallActivity.x0((ChatObject.Call) this.c, (CheckBoxCell[]) this.d, this.b, (Runnable) this.e, alertDialog, i);
    }

    public final void onUploadProgressChanged(float f) {
    }

    public final void onValueChange(NumberPicker numberPicker, int i, int i2) {
        AlertsCreator.t0(this.b, (NumberPicker) this.c, (NumberPicker) this.d, (NumberPicker) this.e, numberPicker, i, i2);
    }

    public final void performSend(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        ((StarGiftSheet) this.c).opex_lambda$onBuyPressed$219((GiftMessageBottomSheet) this.d, (TL_stars.TL_starGiftUnique) this.e, this.b, tL_textWithEntities, z);
    }

    public final boolean supportsBulletin() {
        return false;
    }

    public /* synthetic */ tb(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ tb(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public /* synthetic */ tb(BaseFragment baseFragment, long j, TwoStepVerificationActivity twoStepVerificationActivity, Utilities.Callback2 callback2) {
        this.a = (byte) 4;
        this.c = baseFragment;
        this.b = j;
        this.d = twoStepVerificationActivity;
        this.e = callback2;
    }
}

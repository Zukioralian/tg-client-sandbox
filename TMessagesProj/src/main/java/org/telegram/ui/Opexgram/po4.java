package org.telegram.ui.Opexgram;
import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.BulletinFactory;

public final class po4 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public final TLRPC.TL_messages_stickerSet c;
    public final String d;
    public final BulletinFactory e;
    public final AlertDialog f;
    public boolean g;
    public boolean h;
    public oo4 i;
    public int j;
    public int k;

    public po4(Context context, int i, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, BulletinFactory bulletinFactory) {
        TLRPC.StickerSet stickerSet;
        this.a = i;
        this.c = tL_messages_stickerSet;
        this.e = bulletinFactory;
        TLRPC.StickerSet stickerSet2 = ((TLRPC.messages_StickerSet) tL_messages_stickerSet).set;
        String str = stickerSet2 == null ? null : stickerSet2.short_name;
        if (TextUtils.isEmpty(str) && (stickerSet = ((TLRPC.messages_StickerSet) tL_messages_stickerSet).set) != null) {
            str = stickerSet.title;
        }
        str = TextUtils.isEmpty(str) ? "pack" : str;
        StringBuilder sb = new StringBuilder(str.length());
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (!Character.isLetterOrDigit(charAt) && charAt != '_' && charAt != '-') {
                charAt = '_';
            }
            sb.append(charAt);
        }
        this.d = sb.length() > 64 ? sb.substring(0, 64) : sb.toString();
        this.b.addAll(((TLRPC.messages_StickerSet) tL_messages_stickerSet).documents);
        AlertDialog alertDialog = new AlertDialog(context, 2);
        this.f = alertDialog;
        alertDialog.setMessage(LocaleController.getString(R.string.Loading));
        alertDialog.setCanceledOnTouchOutside(false);
        alertDialog.setCancelable(true);
        alertDialog.setOnCancelListener(new n10(this, (byte) 12));
    }

    public final void a() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.i = null;
        try {
            this.f.dismiss();
        } catch (Throwable unused) {
        }
        BulletinFactory bulletinFactory = this.e;
        if (bulletinFactory != null) {
            if (this.g && this.k == 0) {
                return;
            }
            if (this.k == 0) {
                ro4.f(bulletinFactory);
            } else {
                bulletinFactory.createSimpleBulletin(R.raw.ic_download, LocaleController.formatPluralString("OpexgramStickerSavedCount", this.k, new Object[0]), ro4.h(1, this.d)).show();
            }
        }
    }

    public final void b() {
        if (!this.g) {
            int i = this.j;
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                TLRPC.Document document = (TLRPC.Document) arrayList.get(this.j);
                String format = String.format(Locale.US, "%03d", Integer.valueOf(this.j + 1));
                int i2 = this.j + 1;
                this.j = i2;
                try {
                    this.f.setProgress((int) ((i2 * 100.0f) / arrayList.size()));
                } catch (Throwable unused) {
                }
                oo4 d = ro4.d(this.a, document, this.c, new gj(this, document, format, (byte) 28));
                if (d != null) {
                    this.i = d;
                    return;
                }
                return;
            }
        }
        a();
    }
}

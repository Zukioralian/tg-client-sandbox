package org.telegram.ui.Opexgram;
import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.BulletinFactory;

public final class n35 {
    public final Context a;
    public final Theme.ResourcesProvider b;
    public final int c;
    public final MessagesController.SavedMusicList d;
    public final mn e;
    public final ArrayList f = new ArrayList();
    public final HashSet g = new HashSet();
    public final HashSet h = new HashSet();
    public AlertDialog i;
    public int j;
    public int k;
    public int l;
    public boolean m;

    public n35(Context context, Theme.ResourcesProvider resourcesProvider, int i, MessagesController.SavedMusicList savedMusicList, int i2, mn mnVar) {
        this.a = context;
        this.b = resourcesProvider;
        this.c = i;
        this.d = savedMusicList;
        this.j = i2;
        this.e = mnVar;
    }

    public final void a() {
        ArrayList arrayList;
        AlertDialog alertDialog = this.i;
        if (alertDialog != null) {
            try {
                alertDialog.dismiss();
            } catch (Throwable unused) {
            }
            this.i = null;
        }
        boolean z = this.m || this.l > 0;
        MessagesController.SavedMusicList savedMusicList = this.d;
        if (z) {
            int size = savedMusicList.list.size() - 1;
            while (true) {
                arrayList = savedMusicList.list;
                if (size < 0) {
                    break;
                }
                MessageObject messageObject = (MessageObject) arrayList.get(size);
                TLRPC.Document document = messageObject == null ? null : messageObject.getDocument();
                if (document != null) {
                    if (this.h.contains(Long.valueOf(document.id))) {
                        savedMusicList.list.remove(size);
                    }
                }
                size--;
            }
            savedMusicList.totalCount = Math.max(arrayList.size(), savedMusicList.totalCount - this.k);
            savedMusicList.endReached = savedMusicList.list.size() >= savedMusicList.totalCount;
        } else {
            savedMusicList.list.clear();
            savedMusicList.totalCount = 0;
            savedMusicList.endReached = true;
        }
        savedMusicList.updateFirstMusic();
        if (z) {
            int i = this.c;
            TLGen_User user = MessagesController.getInstance(i).getUser(Long.valueOf(savedMusicList.dialogId));
            if (user != null) {
                MessagesController.getInstance(i).loadFullUser(user, 0, true);
            }
        }
        if (!z || this.k > 0) {
            this.e.run();
        }
        try {
            if (z) {
                BulletinFactory.global().createErrorBulletin(LocaleController.getString(R.string.OpexgramPlaylistDeleteAllFailed)).show();
            } else if (this.k > 0) {
                BulletinFactory.global().createSimpleBulletin(R.raw.ic_delete, LocaleController.getString(R.string.OpexgramPlaylistDeleteAllDone)).show();
            }
        } catch (Throwable unused2) {
        }
    }

    public final void b() {
        ArrayList arrayList = this.f;
        boolean isEmpty = arrayList.isEmpty();
        int i = this.c;
        if (isEmpty) {
            TLObject tL_getSavedMusic = new TLMethod_users_getSavedMusic();
            ((TLMethod_users_getSavedMusic) tL_getSavedMusic).id = MessagesController.getInstance(i).getInputUser(this.d.dialogId);
            ((TLMethod_users_getSavedMusic) tL_getSavedMusic).offset = 0;
            ((TLMethod_users_getSavedMusic) tL_getSavedMusic).limit = 100;
            ConnectionsManager.getInstance(i).sendRequest(tL_getSavedMusic, new gn3(this, (byte) 17));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) arrayList.remove(0);
        this.g.add(Long.valueOf(document.id));
        TLMethod_account_saveMusic tLRPC$TL_account_saveMusic = new TLMethod_account_saveMusic();
        tLRPC$TL_account_saveMusic.unsave = true;
        TLGen_InputDocument_inputDocument tL_inputDocument = new TLGen_InputDocument_inputDocument();
        tLRPC$TL_account_saveMusic.id = tL_inputDocument;
        ((TLGen_InputDocument) tL_inputDocument).id = document.id;
        ((TLGen_InputDocument) tL_inputDocument).access_hash = document.access_hash;
        byte[] bArr = document.file_reference;
        if (bArr == null) {
            bArr = new byte[0];
        }
        ((TLGen_InputDocument) tL_inputDocument).file_reference = bArr;
        ConnectionsManager.getInstance(i).sendRequest(tLRPC$TL_account_saveMusic, new w15(this, document, (byte) 4));
    }

    public final void c() {
        if (this.i == null) {
            return;
        }
        int max = Math.max(this.j, 1);
        this.i.setMessage(LocaleController.formatString(R.string.OpexgramPlaylistDeleteAllProgress, Integer.valueOf(Math.min(this.k + this.l + 1, max)), Integer.valueOf(max)));
        this.i.setProgress((int) (((this.k + this.l) * 100) / max));
    }
}

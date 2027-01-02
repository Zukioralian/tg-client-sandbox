package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.BaseController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.TopicsController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NewsSettings;

/* loaded from: classes.dex */
public final /* synthetic */ class fj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fj1(TLRPC.TL_error tL_error, boolean z, int i, long j, Utilities.Callback callback) {
        this.a = (byte) 3;
        this.e = tL_error;
        this.d = z;
        this.b = i;
        this.c = j;
        this.f = callback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                DictationLid.c((DictationLid.Result) obj2, this.d, (float[]) obj, this.c, this.b);
                break;
            case 1:
                ((LaunchActivity) obj2).opex_lambda$openStory$185((TLObject) obj, this.b, this.c, this.d);
                break;
            case 2:
                ((MessagesStorage) obj2).opex_lambda$saveTopics$64(this.c, (List) obj, this.d, this.b);
                break;
            case 3:
                NewsSettings.opex_lambda$setChannelHidden$7((TLRPC.TL_error) obj2, this.d, this.b, this.c, (Utilities.Callback) obj);
                break;
            default:
                boolean z = this.d;
                int i = this.b;
                ((TopicsController) obj2).opex_lambda$loadTopics$0(this.c, (ArrayList) obj, z, i);
                break;
        }
    }

    public /* synthetic */ fj1(BaseController baseController, long j, List list, boolean z, int i, byte b) {
        this.a = b;
        this.e = baseController;
        this.c = j;
        this.f = list;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ fj1(DictationLid.Result result, boolean z, float[] fArr, long j, int i) {
        this.a = (byte) 0;
        this.e = result;
        this.d = z;
        this.f = fArr;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ fj1(LaunchActivity launchActivity, TLObject tLObject, int i, long j, boolean z) {
        this.a = (byte) 1;
        this.e = launchActivity;
        this.f = tLObject;
        this.b = i;
        this.c = j;
        this.d = z;
    }
}

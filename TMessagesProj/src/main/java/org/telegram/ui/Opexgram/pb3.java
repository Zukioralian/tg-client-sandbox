package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.messenger.MediaDataController;
import org.telegram.tgnet.TLRPC;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public final /* synthetic */ class pb3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MediaDataController b;
    public final /* synthetic */ TLRPC.messages_Messages c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int h;
    public final /* synthetic */ int l;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ int p;
    public final /* synthetic */ int r;

    public /* synthetic */ pb3(MediaDataController mediaDataController, TLRPC.messages_Messages messages_messages, int i, long j, ArrayList arrayList, int i2, int i3, boolean z, int i4, int i5, byte b) {
        this.a = b;
        this.b = mediaDataController;
        this.c = messages_messages;
        this.d = i;
        this.e = j;
        this.f = arrayList;
        this.h = i2;
        this.l = i3;
        this.n = z;
        this.p = i4;
        this.r = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.opex_lambda$processLoadedMedia$134(this.c, this.d, this.e, this.f, this.h, this.l, this.n, this.p, this.r);
                break;
            default:
                this.b.opex_lambda$processLoadedMedia$133(this.c, this.d, this.e, this.f, this.h, this.l, this.n, this.p, this.r);
                break;
        }
    }
}

package org.telegram.ui.Opexgram;
import java.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.UUID;
import org.telegram.tgnet.ConnectionsManager;

public final class l55 {
    public final short a;
    public final byte[] b;
    public final Object c;
    public final Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public l55(int i, String str, int i2, ArrayList arrayList, byte[] bArr) {
        this.c = str;
        this.a = i2;
        this.d = arrayList == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList);
        this.b = bArr;
    }

    public final int a() {
        short s = this.a;
        if (s == 2) {
            return ConnectionsManager.RequestFlagListenAfterCancel;
        }
        if (s != 3) {
            return 0;
        }
        return t90.AUDIO_CONTENT_BUFFER_SIZE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l55(UUID uuid, int i, byte[] bArr, UUID[] uuidArr) {
        this.c = uuid;
        this.a = i;
        this.b = bArr;
        this.d = uuidArr;
    }
}

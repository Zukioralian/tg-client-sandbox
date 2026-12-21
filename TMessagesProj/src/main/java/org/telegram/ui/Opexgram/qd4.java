package org.telegram.ui.Opexgram;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public final class qd4 extends TLObject {
    public int a;
    public boolean b;
    public String c;
    public long d;
    public int e;
    public rd4 f;

    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.a = readInt32;
        this.b = (readInt32 & 2) != 0;
        this.c = inputSerializedData.readString(z);
        this.d = inputSerializedData.readInt64(z);
        inputSerializedData.readInt32(z);
        this.e = inputSerializedData.readInt32(z);
        if ((this.a & 4) != 0) {
            int readInt322 = inputSerializedData.readInt32(z);
            this.f = (rd4) TLObject.TLdeserialize(rd4.class, -1604170505 != readInt322 ? null : new rd4(), inputSerializedData, readInt322, z);
        }
    }
}

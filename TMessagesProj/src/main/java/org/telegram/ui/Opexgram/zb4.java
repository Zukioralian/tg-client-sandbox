package org.telegram.ui.Opexgram;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tlgen.*;

public final class zb4 extends TLObject {
    public int a;
    public String b;
    public String c;
    public String d;
    public String e;

    public final TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject<TLGen_Bool>.TLdeserialize(inputSerializedData, i, z);
    }

    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(282013987);
        outputSerializedData.writeInt32(this.a);
        outputSerializedData.writeString(this.b);
        if ((this.a & 8) != 0) {
            outputSerializedData.writeString(this.c);
        }
        if ((this.a & 1) != 0) {
            outputSerializedData.writeString(this.d);
        }
        if ((this.a & 2) != 0) {
            outputSerializedData.writeString(this.e);
        }
    }
}

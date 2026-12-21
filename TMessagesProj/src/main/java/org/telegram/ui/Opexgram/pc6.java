package org.telegram.ui.Opexgram;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final class pc6 extends TLObject {
    public int a;
    public String b;
    public String c;

    public final TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.auth_Authorization.TLdeserialize(inputSerializedData, i, z);
    }

    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1738800940);
        outputSerializedData.writeInt32(0);
        outputSerializedData.writeInt32(this.a);
        outputSerializedData.writeString(this.b);
        outputSerializedData.writeString(this.c);
    }
}

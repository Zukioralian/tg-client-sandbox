package org.telegram.ui.Opexgram;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final class ud4 extends TLRPC.Update {
    public qd4 a;

    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.a = TLObject.TLdeserialize(qd4.class, -1892371723 != readInt32 ? null : new qd4(), inputSerializedData, readInt32, z);
        inputSerializedData.readInt32(z);
    }
}

package org.telegram.ui.Opexgram;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

public final class tb4 extends TLObject {
    public TLObject a = new rb4((byte) 2);
    public String b = "";

    public final TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new gk3((byte) 29));
    }

    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-481554986);
        this.a.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.b);
    }
}

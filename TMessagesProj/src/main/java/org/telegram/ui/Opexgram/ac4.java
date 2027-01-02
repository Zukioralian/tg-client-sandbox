package org.telegram.ui.Opexgram;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tlgen.*;

public final class ac4 extends TLObject {
    public TLGen_InputUser a;
    public String b;

    public final TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject<TLGen_Bool>.TLdeserialize(inputSerializedData, i, z);
    }

    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1845102114);
        outputSerializedData.writeInt32(0);
        this.a.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.b);
    }
}

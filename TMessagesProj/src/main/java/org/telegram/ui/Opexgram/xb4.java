package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tlgen.*;

public final class xb4 extends TLObject {
    public TLObject a = new rb4((byte) 2);
    public String b = "";
    public final ArrayList c = new ArrayList();

    public final TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject<TLGen_Bool>.TLdeserialize(inputSerializedData, i, z);
    }

    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(85399130);
        this.a.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.b);
        Vector.serialize(outputSerializedData, this.c);
    }
}

package org.telegram.ui.Opexgram;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tlgen.*;

public final class bc4 extends TLObject {
    public TLGen_InputUser a;
    public String b;

    public final TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLGen_Updates.TLdeserialize(inputSerializedData, i, z);
    }

    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(632196938);
        this.a.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.b);
    }
}

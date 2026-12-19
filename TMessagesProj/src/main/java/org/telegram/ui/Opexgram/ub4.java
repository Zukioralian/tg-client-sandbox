package org.telegram.ui.Opexgram;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class ub4 extends TLObject {
    public String a = "";

    public final TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
        if (-391678544 != i) {
            if (z) {
                throw new RuntimeException(String.format("can't parse magic %x in bots_BotInfo", Integer.valueOf(i)));
            }
            return null;
        }
        sb4 sb4Var = new sb4();
        sb4Var.readParams(inputSerializedData, z);
        return sb4Var;
    }

    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-589753091);
        outputSerializedData.writeInt32(0);
        outputSerializedData.writeString(this.a);
    }
}

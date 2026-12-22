package org.telegram.ui.Opexgram;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public final class rd4 extends TLObject {
    public int a;

    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.a = inputSerializedData.readInt32(z);
    }
}

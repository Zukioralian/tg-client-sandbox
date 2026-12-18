package org.telegram.ui.Opexgram;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public final class sb4 extends TLObject {
    public String a;
    public String b;
    public String c;

    @Override
    public final void readParams(InputSerializedData stream, boolean exception) {
        this.a = stream.readString(exception);
        this.b = stream.readString(exception);
        this.c = stream.readString(exception);
    }
}

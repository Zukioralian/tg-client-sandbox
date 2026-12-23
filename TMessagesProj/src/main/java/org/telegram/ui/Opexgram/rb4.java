package org.telegram.ui.Opexgram;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class rb4 extends TLObject {
    public final /* synthetic */ byte a;

    public rb4(byte discriminator) {
        this.a = discriminator;
    }

    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-1180016534);
                break;
            case 1:
                outputSerializedData.writeInt32(1877059713);
                break;
            case 2:
                outputSerializedData.writeInt32(795652779);
                break;
            default:
                outputSerializedData.writeInt32(1011811544);
                break;
        }
    }
}

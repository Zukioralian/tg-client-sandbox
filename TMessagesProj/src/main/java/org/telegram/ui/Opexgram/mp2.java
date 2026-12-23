package org.telegram.ui.Opexgram;
import java.util.Map;

public final /* synthetic */ class mp2 implements l44 {
    public final /* synthetic */ byte a;

    public mp2(byte discriminator) {
        this.a = discriminator;
    }

    @Override // jp1
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new mp1("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                m44 m44Var = (m44) obj2;
                m44Var.a(w45.f, entry.getKey());
                m44Var.a(w45.g, entry.getValue());
                return;
            default:
                throw new mp1("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}

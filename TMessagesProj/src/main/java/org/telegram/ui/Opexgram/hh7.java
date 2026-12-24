package org.telegram.ui.Opexgram;
import java.util.Map;

public final /* synthetic */ class hh7 implements l44 {
    public static final /* synthetic */ hh7 b = new hh7((byte) 0);
    public static final /* synthetic */ hh7 c = new hh7((byte) 1);
    public static final /* synthetic */ hh7 d = new hh7((byte) 2);
    public static final /* synthetic */ hh7 e = new hh7((byte) 3);
    public static final /* synthetic */ hh7 f = new hh7((byte) 4);
    public static final /* synthetic */ hh7 g = new hh7((byte) 5);
    public static final /* synthetic */ hh7 h = new hh7((byte) 6);
    public static final /* synthetic */ hh7 i = new hh7((byte) 7);
    public final /* synthetic */ byte a;

    public /* synthetic */ hh7(byte b2) {
        this.a = b2;
    }

    @Override // jp1
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                m44 m44Var = (m44) obj2;
                m44Var.a(nh7.f, entry.getKey());
                m44Var.a(nh7.g, entry.getValue());
                return;
            case 1:
                throw new mp1("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                m44 m44Var2 = (m44) obj2;
                m44Var2.a(ei7.f, entry2.getKey());
                m44Var2.a(ei7.g, entry2.getValue());
                return;
            case 3:
                throw new mp1("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                m44 m44Var3 = (m44) obj2;
                m44Var3.a(ds7.f, entry3.getKey());
                m44Var3.a(ds7.g, entry3.getValue());
                return;
            case 5:
                throw new mp1("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                m44 m44Var4 = (m44) obj2;
                m44Var4.a(hu7.f, entry4.getKey());
                m44Var4.a(hu7.g, entry4.getValue());
                return;
            default:
                throw new mp1("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}

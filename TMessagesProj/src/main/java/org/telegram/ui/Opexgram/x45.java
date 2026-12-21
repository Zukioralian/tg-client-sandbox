package org.telegram.ui.Opexgram;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;

public final class x45 implements kp1 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public x45(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            case 3:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            case 4:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            default:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
        }
    }

    @Override // kp1
    public final /* bridge */ /* synthetic */ kp1 a(Class cls, l44 l44Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 1:
                hashMap2.put(cls, l44Var);
                hashMap.remove(cls);
                break;
            case 2:
                hashMap2.put(cls, l44Var);
                hashMap.remove(cls);
                break;
            case 3:
                hashMap2.put(cls, l44Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, l44Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        w45 w45Var = new w45(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        l44 l44Var = (l44) hashMap2.get(obj.getClass());
        if (l44Var != null) {
            l44Var.a(obj, w45Var);
            return;
        }
        throw new mp1("No encoder for " + obj.getClass());
    }

    public x45(HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 0;
        this.b = hashMap;
        this.c = hashMap2;
    }
}

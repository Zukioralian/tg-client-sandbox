package org.telegram.ui.Opexgram;
import android.media.MediaCodec;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

public final class zk implements n83, pb5 {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;
    public Object d;

    public zk() {
        this.a = 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zk(ag agVar, int i) {
        this.a = (byte) 5;
        this.d = new i29();
        this.c = agVar;
        kf9.q();
        this.b = i != 0;
    }

    @Override // pb5
    public final void accept(Object obj, Object obj2) {
        ix2 ix2Var;
        boolean z;
        gx7 gx7Var = (gx7) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            ix2Var = ((kx2) this.c).b;
            z = this.b;
            ((kx2) this.c).b = null;
        }
        if (ix2Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            b99.o(gx7Var, ix2Var, z, taskCompletionSource);
        }
    }

    @Override // n83
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final al a(m83 m83Var) {
        try {
        MediaCodec mediaCodec;
        q83 dlVar;
        int i;
        al alVar;
        String str = m83Var.a.a;
        o83 o83Var = null;
        Trace.beginSection("createCodec:" + str);
        mediaCodec = MediaCodec.createByCodecName(str);
        if (!this.b || Build.VERSION.SDK_INT < 36) {
            dlVar = new dl(mediaCodec, (HandlerThread) ((yk) this.d).get());
            i = 0;
        } else {
            i = 4;
            dlVar = new vn5((Object) mediaCodec, (byte) 4);
        }
        alVar = new al(mediaCodec, (HandlerThread) ((yk) this.c).get(), dlVar, m83Var.f);
        try {
            Trace.endSection();
            Surface surface = m83Var.d;
            if (surface == null && m83Var.a.h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            alVar.p(m83Var.b, surface, m83Var.e, i);
            return alVar;
        } catch (Exception e3) {
            o83Var = alVar;
            if (o83Var != null) {
                o83Var.release();
            } else if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e3;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final synchronized kx2 c() {
        return (kx2) this.c;
    }

    public final byte[] d() {
        ei7 ei7Var = null;
        l44 l44Var = null;
        hu7 hu7Var = null;
        l44 l44Var2 = null;
        ds7 ds7Var = null;
        l44 l44Var3 = null;
        switch (this.a) {
            case 4:
                ke2 ke2Var = ke2.f;
                ir5 ir5Var = (ir5) this.c;
                ((i29) this.d).h = false;
                i29 i29Var = (i29) this.d;
                i29Var.f = Boolean.FALSE;
                ir5Var.b = new u29(i29Var);
                try { if (false) OpexgramThrow.declare(UnsupportedEncodingException.class);
                    b99.n();
                    bs8 bs8Var = new bs8(ir5Var);
                    x45 x45Var = new x45((byte) 2);
                    ke2Var.d(x45Var);
                    HashMap hashMap = new HashMap(x45Var.b);
                    HashMap hashMap2 = new HashMap(x45Var.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try { if (false) OpexgramThrow.declare(IOException.class);
                        ei7Var = new ei7(byteArrayOutputStream, hashMap, hashMap2);
                        l44Var = (l44) hashMap.get(bs8.class);
                    } catch (IOException unused) {
                    }
                    if (l44Var == null) {
                        throw new mp1("No encoder for ".concat(String.valueOf(bs8.class)));
                    }
                    l44Var.a(bs8Var, ei7Var);
                    return byteArrayOutputStream.toByteArray();
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 5:
                do9 do9Var = do9.l;
                ag agVar = (ag) this.c;
                ((i29) this.d).h = false;
                i29 i29Var2 = (i29) this.d;
                i29Var2.f = Boolean.FALSE;
                agVar.a = new xa9(i29Var2);
                try { if (false) OpexgramThrow.declare(UnsupportedEncodingException.class);
                    kf9.q();
                    i39 i39Var = new i39(agVar);
                    x45 x45Var2 = new x45((byte) 4);
                    do9Var.m(x45Var2);
                    HashMap hashMap3 = new HashMap(x45Var2.b);
                    HashMap hashMap4 = new HashMap(x45Var2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try { if (false) OpexgramThrow.declare(IOException.class);
                        hu7Var = new hu7(byteArrayOutputStream2, hashMap3, hashMap4);
                        l44Var2 = (l44) hashMap3.get(i39.class);
                    } catch (IOException unused2) {
                    }
                    if (l44Var2 == null) {
                        throw new mp1("No encoder for ".concat(String.valueOf(i39.class)));
                    }
                    l44Var2.a(i39Var, hu7Var);
                    return byteArrayOutputStream2.toByteArray();
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                dc9 dc9Var = dc9.s;
                sk6 sk6Var = (sk6) this.c;
                ((i29) this.d).h = false;
                i29 i29Var3 = (i29) this.d;
                i29Var3.f = Boolean.FALSE;
                sk6Var.a = new an9(i29Var3);
                try { if (false) OpexgramThrow.declare(UnsupportedEncodingException.class);
                    cp9.c();
                    nf9 nf9Var = new nf9(sk6Var);
                    x45 x45Var3 = new x45((byte) 3);
                    dc9Var.e(x45Var3);
                    HashMap hashMap5 = new HashMap(x45Var3.b);
                    HashMap hashMap6 = new HashMap(x45Var3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try { if (false) OpexgramThrow.declare(IOException.class);
                        ds7Var = new ds7(byteArrayOutputStream3, hashMap5, hashMap6);
                        l44Var3 = (l44) hashMap5.get(nf9.class);
                    } catch (IOException unused3) {
                    }
                    if (l44Var3 == null) {
                        throw new mp1("No encoder for ".concat(String.valueOf(nf9.class)));
                    }
                    l44Var3.a(nf9Var, ds7Var);
                    return byteArrayOutputStream3.toByteArray();
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    public zk(wt1 wt1Var, kx2 kx2Var) {
        this.a = (byte) 3;
        this.d = wt1Var;
        this.b = true;
        this.c = kx2Var;
    }

    public zk(String str, String str2, boolean z) {
        this.a = (byte) 6;
        this.d = str;
        this.c = str2;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zk(ir5 ir5Var, int i) {
        this.a = (byte) 4;
        this.d = new i29();
        this.c = ir5Var;
        b99.n();
        this.b = i != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zk(sk6 sk6Var, int i) {
        this.a = (byte) 7;
        this.d = new i29();
        this.c = sk6Var;
        cp9.c();
        this.b = i != 0;
    }

    public zk(wk3 wk3Var) {
        this.a = (byte) 1;
        wk3Var.getClass();
        this.c = wk3Var;
        this.d = new nd3();
    }

    public zk(yk ykVar, yk ykVar2) {
        this.a = (byte) 0;
        this.c = ykVar;
        this.d = ykVar2;
        this.b = true;
    }
}

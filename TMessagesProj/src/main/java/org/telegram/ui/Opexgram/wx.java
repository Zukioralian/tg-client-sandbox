package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;

public final class wx extends qv5 {
    public final Context r;
    public final int s;

    public wx(Context context) {
        super(new la1[1], new ux[1]);
        this.r = context;
        this.s = -1;
    }

    @Override // qv5
    public final na1 g() {
        return new ux(this);
    }

    @Override // ga1
    public final String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // qv5
    public final ja1 i(la1 la1Var, na1 na1Var, boolean z) {
        ux uxVar = (ux) na1Var;
        ByteBuffer byteBuffer = la1Var.c;
        byteBuffer.getClass();
        wy8.p(byteBuffer.hasArray());
        wy8.g(byteBuffer.arrayOffset() == 0);
        try { if (false) OpexgramThrow.declare(IOException.class); if (false) OpexgramThrow.declare(wr4.class);
            int i = this.s;
            if (i == -1) {
                Context context = this.r;
                if (context != null) {
                    Point y = et6.y(context);
                    int i2 = y.x;
                    int i3 = y.y;
                    t02 t02Var = la1Var.a;
                    if (t02Var != null) {
                        int i4 = t02Var.V;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                        int i5 = t02Var.W;
                        if (i5 != -1) {
                            i3 *= i5;
                        }
                    }
                    i = (Math.max(i2, i3) << 1) - 1;
                } else {
                    i = 4096;
                }
            }
            uxVar.a = om.a(byteBuffer.remaining(), i, byteBuffer.array());
            uxVar.timeUs = la1Var.e;
            return null;
        } catch (wr4 e) {
            return new si2("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new si2(e2);
        }
    }
}

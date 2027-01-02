package org.telegram.ui.Opexgram;
import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

public final /* synthetic */ class fc1 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gc1 b;

    public /* synthetic */ fc1(gc1 gc1Var, byte b) {
        this.a = b;
        this.b = gc1Var;
    }

    private final Object a() {
        try {
        String byteArrayOutputStream;
        gc1 gc1Var = this.b;
        synchronized (gc1Var) {
            oe2 oe2Var = (oe2) gc1Var.a.get();
            ArrayList b = oe2Var.b();
            oe2Var.a();
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < b.size(); i++) {
                jr jrVar = (jr) b.get(i);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("agent", jrVar.a);
                jSONObject.put("dates", new JSONArray((Collection) jrVar.b));
                jSONArray.put(jSONObject);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("heartbeats", jSONArray);
            jSONObject2.put("version", "2");
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream2, 11);
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                try {
                    gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                    gZIPOutputStream.close();
                    base64OutputStream.close();
                    byteArrayOutputStream = byteArrayOutputStream2.toString("UTF-8");
                } finally {
                }
            } finally {
            }
        }
        return byteArrayOutputStream;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                return a();
            default:
                gc1 gc1Var = this.b;
                synchronized (gc1Var) {
                    ((oe2) gc1Var.a.get()).i(System.currentTimeMillis(), ((pe1) gc1Var.c.get()).a());
                }
                return null;
        }
    }
}

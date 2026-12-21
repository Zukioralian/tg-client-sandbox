package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;

public abstract class xp4 {
    public static final nt1[] a = new nt1[0];
    public static final nt1 b;
    public static final nt1 c;
    public static final ki7 d;

    static {
        nt1 nt1Var = new nt1("vision.barcode", 1L);
        nt1 nt1Var2 = new nt1("vision.custom.ica", 1L);
        nt1 nt1Var3 = new nt1("vision.face", 1L);
        nt1 nt1Var4 = new nt1("vision.ica", 1L);
        nt1 nt1Var5 = new nt1("vision.ocr", 1L);
        nt1 nt1Var6 = new nt1("mlkit.langid", 1L);
        b = nt1Var6;
        nt1 nt1Var7 = new nt1("mlkit.nlclassifier", 1L);
        nt1 nt1Var8 = new nt1("tflite_dynamite", 1L);
        nt1 nt1Var9 = new nt1("mlkit.barcode.ui", 1L);
        nt1 nt1Var10 = new nt1("mlkit.smartreply", 1L);
        c = new nt1("mlkit.segmentation.subject", 1L);
        gg ggVar = new gg();
        ggVar.x("barcode", nt1Var);
        ggVar.x("custom_ica", nt1Var2);
        ggVar.x("face", nt1Var3);
        ggVar.x("ica", nt1Var4);
        ggVar.x("ocr", nt1Var5);
        ggVar.x("langid", nt1Var6);
        ggVar.x("nlclassifier", nt1Var7);
        ggVar.x("tflite_dynamite", nt1Var8);
        ggVar.x("barcode_ui", nt1Var9);
        ggVar.x("smart_reply", nt1Var10);
        jg7 jg7Var = (jg7) ggVar.d;
        if (jg7Var != null) {
            throw jg7Var.a();
        }
        ki7 b2 = ki7.b(ggVar.b, (Object[]) ggVar.c, ggVar);
        jg7 jg7Var2 = (jg7) ggVar.d;
        if (jg7Var2 != null) {
            throw jg7Var2.a();
        }
        d = b2;
        gg ggVar2 = new gg();
        ggVar2.x("com.google.android.gms.vision.barcode", nt1Var);
        ggVar2.x("com.google.android.gms.vision.custom.ica", nt1Var2);
        ggVar2.x("com.google.android.gms.vision.face", nt1Var3);
        ggVar2.x("com.google.android.gms.vision.ica", nt1Var4);
        ggVar2.x("com.google.android.gms.vision.ocr", nt1Var5);
        ggVar2.x("com.google.android.gms.mlkit.langid", nt1Var6);
        ggVar2.x("com.google.android.gms.mlkit.nlclassifier", nt1Var7);
        ggVar2.x("com.google.android.gms.tflite_dynamite", nt1Var8);
        ggVar2.x("com.google.android.gms.mlkit_smartreply", nt1Var10);
        jg7 jg7Var3 = (jg7) ggVar2.d;
        if (jg7Var3 != null) {
            throw jg7Var3.a();
        }
        ki7.b(ggVar2.b, (Object[]) ggVar2.c, ggVar2);
        jg7 jg7Var4 = (jg7) ggVar2.d;
        if (jg7Var4 != null) {
            throw jg7Var4.a();
        }
    }

    public static void a(Context context) {
        rf7 rf7Var = fg7.l;
        Object[] objArr = {"ica"};
        n49.a(1, objArr);
        rh7 rh7Var = new rh7(1, objArr);
        k82.b.getClass();
        if (w82.a(context) < 221500000) {
            Intent intent = new Intent();
            intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
            intent.setAction("com.google.android.gms.vision.DEPENDENCY");
            intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", rh7Var));
            intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
            context.sendBroadcast(intent);
            return;
        }
        int i = rh7Var.p;
        nt1[] nt1VarArr = new nt1[i];
        for (int i2 = 0; i2 < i; i2++) {
            nt1 nt1Var = (nt1) d.get(rh7Var.get(i2));
            vy8.h(nt1Var);
            nt1VarArr[i2] = nt1Var;
        }
        b(context, nt1VarArr);
    }

    public static void b(Context context, nt1[] nt1VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        byte b2 = 0;
        arrayList.add(new ze9(nt1VarArr, (byte) 0));
        vy8.a("APIs must not be empty.", !arrayList.isEmpty());
        wt1 wt1Var = new wt1(context, wt1.p, te.g, h82.c);
        af b3 = af.b(arrayList, true);
        if (b3.a.isEmpty()) {
            e = Tasks.forResult(new cw3(0, false));
        } else {
            rd6 b4 = sd6.b();
            b4.c = new nt1[]{en7.a};
            b4.b = true;
            b4.d = (char) 27304;
            b4.a = new vc7(wt1Var, b3, b2);
            e = wt1Var.e(0, b4.a());
        }
        e.addOnFailureListener(new kf9((byte) 28));
    }
}

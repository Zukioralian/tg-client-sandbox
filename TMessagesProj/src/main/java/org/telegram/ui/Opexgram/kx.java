package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.concurrent.TimeoutException;

public final class kx {
    public Object a;
    public Object b;
    public byte c;
    public Object d;

    public kx(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.c = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        if (bitmap.isRecycled()) {
            bq2.j("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(ir5.p);
        this.a = bitmap;
        arrayList.add(pd6.d);
        arrayList.add(pd6.e);
        arrayList.add(pd6.f);
        arrayList.add(pd6.g);
        arrayList.add(pd6.h);
        arrayList.add(pd6.i);
    }

    public final kx a() {
        if (TextUtils.isEmpty((String) this.a)) {
            bq2.j("Title must be set and non-empty.");
            return null;
        }
        if (!rv7.c(this.c)) {
            StringBuilder sb = new StringBuilder("Authenticator combination is unsupported on API ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append(": ");
            byte b = this.c;
            sb.append(b != 15 ? b != 255 ? b != 32768 ? b != 32783 ? b != 33023 ? String.valueOf((int) b) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL" : "BIOMETRIC_STRONG | DEVICE_CREDENTIAL" : "DEVICE_CREDENTIAL" : "BIOMETRIC_WEAK" : "BIOMETRIC_STRONG");
            throw new IllegalArgumentException(sb.toString());
        }
        byte b2 = this.c;
        boolean b3 = b2 != 0 ? rv7.b(b2) : false;
        if (TextUtils.isEmpty((String) this.d) && !b3) {
            bq2.j("Negative text must be set and non-empty.");
            return null;
        }
        if (!TextUtils.isEmpty((String) this.d) && b3) {
            bq2.j("Negative text must not be set if device credential authentication is allowed.");
            return null;
        }
        String str = (String) this.a;
        String str2 = (String) this.b;
        String str3 = (String) this.d;
        byte b4 = this.c;
        kx kxVar = new kx();
        kxVar.d = str;
        kxVar.a = str2;
        kxVar.b = str3;
        kxVar.c = b4;
        return kxVar;
    }

    public final ir5 b() {
        int i;
        char c;
        vv0 vv0Var;
        ArrayList arrayList;
        ir5 ir5Var;
        int i2;
        ArrayList arrayList2 = (ArrayList) this.d;
        Bitmap bitmap = (Bitmap) this.a;
        int height = bitmap.getHeight() * bitmap.getWidth();
        double sqrt = height > 12544 ? Math.sqrt(12544.0d / height) : -1.0d;
        Bitmap createScaledBitmap = sqrt <= 0.0d ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * sqrt), (int) Math.ceil(bitmap.getHeight() * sqrt), false);
        int width = createScaledBitmap.getWidth();
        int height2 = createScaledBitmap.getHeight();
        int[] iArr = new int[width * height2];
        createScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height2);
        byte b = this.c;
        ir4[] ir4VarArr = arrayList2.isEmpty() ? null : (ir4[]) arrayList2.toArray(new ir4[arrayList2.size()]);
        wv0 wv0Var = new wv0();
        wv0Var.e = new float[3];
        wv0Var.d = ir4VarArr;
        int[] iArr2 = new int[32768];
        wv0Var.b = iArr2;
        int i3 = 0;
        while (true) {
            i = 1;
            if (i3 >= iArr.length) {
                break;
            }
            int i4 = iArr[i3];
            int j = (wv0.j(Color.red(i4), 8, 5) << 10) | (wv0.j(Color.green(i4), 8, 5) << 5) | wv0.j(Color.blue(i4), 8, 5);
            iArr[i3] = j;
            iArr2[j] = iArr2[j] + 1;
            i3++;
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < 32768) {
            if (iArr2[i5] > 0) {
                int rgb = Color.rgb(wv0.j((i5 >> 10) & 31, 5, 8), wv0.j((i5 >> 5) & 31, 5, 8), wv0.j(i5 & 31, 5, 8));
                float[] fArr = (float[]) wv0Var.e;
                i2 = i;
                cw0.c(Color.red(rgb), fArr, Color.green(rgb), Color.blue(rgb));
                if (wv0Var.o(fArr)) {
                    iArr2[i5] = 0;
                }
            } else {
                i2 = i;
            }
            if (iArr2[i5] > 0) {
                i6++;
            }
            i5++;
            i = i2;
        }
        int i7 = i;
        int[] iArr3 = new int[i6];
        wv0Var.a = iArr3;
        int i8 = 0;
        for (int i9 = 0; i9 < 32768; i9++) {
            if (iArr2[i9] > 0) {
                iArr3[i8] = i9;
                i8++;
            }
        }
        if (i6 <= b) {
            wv0Var.c = new ArrayList();
            for (int i10 = 0; i10 < i6; i10++) {
                int i11 = iArr3[i10];
                ((ArrayList) wv0Var.c).add(new jr4(Color.rgb(wv0.j((i11 >> 10) & 31, 5, 8), wv0.j((i11 >> 5) & 31, 5, 8), wv0.j(i11 & 31, 5, 8)), iArr2[i11]));
            }
            c = 2;
        } else {
            c = 2;
            PriorityQueue priorityQueue = new PriorityQueue(b, wv0.f);
            priorityQueue.offer(new vv0(wv0Var, 0, ((int[]) wv0Var.a).length - 1));
            while (priorityQueue.size() < b && (vv0Var = (vv0) priorityQueue.poll()) != null) {
                int i12 = vv0Var.b;
                int i13 = vv0Var.a;
                int i14 = i7;
                if ((i12 + 1) - i13 <= i14) {
                    break;
                }
                wv0 wv0Var2 = vv0Var.j;
                if ((i12 + 1) - i13 <= i14) {
                    le6.f("Can not split a box with only 1 color");
                    throw null;
                }
                int i15 = vv0Var.e - vv0Var.d;
                int i16 = vv0Var.g - vv0Var.f;
                int i17 = vv0Var.i - vv0Var.h;
                int i18 = (i15 < i16 || i15 < i17) ? (i16 < i15 || i16 < i17) ? -1 : -2 : -3;
                int[] iArr4 = (int[]) wv0Var2.a;
                int[] iArr5 = (int[]) wv0Var2.b;
                wv0.i(iArr4, i18, i13, i12);
                Arrays.sort(iArr4, i13, vv0Var.b + 1);
                wv0.i(iArr4, i18, i13, vv0Var.b);
                int i19 = vv0Var.c / 2;
                int i20 = i13;
                int i21 = 0;
                while (true) {
                    int i22 = vv0Var.b;
                    if (i20 > i22) {
                        break;
                    }
                    i21 += iArr5[iArr4[i20]];
                    if (i21 >= i19) {
                        i13 = Math.min(i22 - 1, i20);
                        break;
                    }
                    i20++;
                }
                vv0 vv0Var2 = new vv0(wv0Var2, i13 + 1, vv0Var.b);
                vv0Var.b = i13;
                vv0Var.a();
                priorityQueue.offer(vv0Var2);
                priorityQueue.offer(vv0Var);
                i7 = 1;
            }
            ArrayList arrayList3 = new ArrayList(priorityQueue.size());
            Iterator it = priorityQueue.iterator();
            while (it.hasNext()) {
                vv0 vv0Var3 = (vv0) it.next();
                wv0 wv0Var3 = vv0Var3.j;
                int[] iArr6 = (int[]) wv0Var3.a;
                int[] iArr7 = (int[]) wv0Var3.b;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                for (int i27 = vv0Var3.a; i27 <= vv0Var3.b; i27++) {
                    int i28 = iArr6[i27];
                    int i29 = iArr7[i28];
                    i24 += i29;
                    i23 = (((i28 >> 10) & 31) * i29) + i23;
                    i25 = (((i28 >> 5) & 31) * i29) + i25;
                    i26 = (i29 * (i28 & 31)) + i26;
                }
                float f = i24;
                jr4 jr4Var = new jr4(Color.rgb(wv0.j(Math.round(i23 / f), 5, 8), wv0.j(Math.round(i25 / f), 5, 8), wv0.j(Math.round(i26 / f), 5, 8)), i24);
                if (!wv0Var.o(jr4Var.b())) {
                    arrayList3.add(jr4Var);
                }
            }
            wv0Var.c = arrayList3;
        }
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList4 = (ArrayList) wv0Var.c;
        ArrayList arrayList5 = (ArrayList) this.b;
        ir5 ir5Var2 = new ir5(arrayList4, arrayList5);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) ir5Var2.d;
        int size = arrayList5.size();
        int i30 = 0;
        while (i30 < size) {
            pd6 pd6Var = (pd6) arrayList5.get(i30);
            float[] fArr2 = pd6Var.c;
            float[] fArr3 = pd6Var.a;
            float f2 = 0.0f;
            float f3 = 0.0f;
            for (float f4 : fArr2) {
                if (f4 > 0.0f) {
                    f3 += f4;
                }
            }
            if (f3 != 0.0f) {
                int length = fArr2.length;
                for (int i31 = 0; i31 < length; i31++) {
                    float f5 = fArr2[i31];
                    if (f5 > 0.0f) {
                        fArr2[i31] = f5 / f3;
                    }
                }
            }
            qi qiVar = (qi) ir5Var2.c;
            ArrayList arrayList6 = (ArrayList) ir5Var2.b;
            int size2 = arrayList6.size();
            float f6 = 0.0f;
            jr4 jr4Var2 = null;
            int i32 = 0;
            while (i32 < size2) {
                jr4 jr4Var3 = (jr4) arrayList6.get(i32);
                float[] b2 = jr4Var3.b();
                float f7 = b2[1];
                float f8 = f2;
                float[] fArr4 = pd6Var.b;
                if (f7 >= fArr3[0] && f7 <= fArr3[c]) {
                    float f9 = b2[c];
                    if (f9 >= fArr4[0] && f9 <= fArr4[c] && !sparseBooleanArray.get(jr4Var3.d)) {
                        float[] b3 = jr4Var3.b();
                        arrayList = arrayList5;
                        jr4 jr4Var4 = (jr4) ir5Var2.e;
                        int i33 = jr4Var4 != null ? jr4Var4.e : 1;
                        ir5Var = ir5Var2;
                        float[] fArr5 = pd6Var.c;
                        float f10 = fArr5[0];
                        float abs = f10 > f8 ? (1.0f - Math.abs(b3[1] - fArr3[1])) * f10 : f8;
                        float f11 = fArr5[1];
                        float abs2 = f11 > f8 ? (1.0f - Math.abs(b3[c] - fArr4[1])) * f11 : f8;
                        float f12 = fArr5[c];
                        float f13 = abs + abs2 + (f12 > f8 ? (jr4Var3.e / i33) * f12 : f8);
                        if (jr4Var2 == null || f13 > f6) {
                            jr4Var2 = jr4Var3;
                            f6 = f13;
                        }
                        i32++;
                        f2 = f8;
                        arrayList5 = arrayList;
                        ir5Var2 = ir5Var;
                    }
                }
                arrayList = arrayList5;
                ir5Var = ir5Var2;
                i32++;
                f2 = f8;
                arrayList5 = arrayList;
                ir5Var2 = ir5Var;
            }
            ArrayList arrayList7 = arrayList5;
            ir5 ir5Var3 = ir5Var2;
            if (jr4Var2 != null) {
                sparseBooleanArray.append(jr4Var2.d, true);
            }
            qiVar.put(pd6Var, jr4Var2);
            i30++;
            arrayList5 = arrayList7;
            ir5Var2 = ir5Var3;
        }
        ir5 ir5Var4 = ir5Var2;
        sparseBooleanArray.clear();
        return ir5Var4;
    }

    public final void c(Throwable th) {
        boolean z = th instanceof TimeoutException;
        zr7 zr7Var = (zr7) this.d;
        if (z) {
            zr7Var.E(102, 28, et7.p);
            kq7.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            zr7Var.E(95, 28, et7.p);
            kq7.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.b).run();
    }

    public kx() {
        this.a = null;
        this.b = null;
        this.d = null;
        this.c = (byte) 0;
    }
}

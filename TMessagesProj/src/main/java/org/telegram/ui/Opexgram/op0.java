package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.NotificationCenter;

public final /* synthetic */ class op0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sp0 b;

    public /* synthetic */ op0(sp0 sp0Var, byte b) {
        this.a = b;
        this.b = sp0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        sp0 sp0Var = this.b;
        switch (b) {
            case 0:
                sp0Var.t = true;
                sp0Var.y = SystemClock.elapsedRealtime();
                sp0Var.i();
                break;
            case 1:
                int i2 = sp0Var.a;
                NotificationCenter.getInstance(i2).addObserver(sp0Var, NotificationCenter.fileLoaded);
                NotificationCenter.getInstance(i2).addObserver(sp0Var, NotificationCenter.fileLoadFailed);
                NotificationCenter.getInstance(i2).addObserver(sp0Var, NotificationCenter.fileLoadProgressChanged);
                break;
            case 2:
                sp0Var.e.clear();
                HashMap hashMap = sp0Var.f;
                ArrayList arrayList = new ArrayList(hashMap.keySet());
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    AndroidUtilities.runOnUIThread(new pp0(sp0Var, (String) obj, objArr == true ? 1 : 0));
                }
                hashMap.clear();
                sp0Var.h.clear();
                if (sp0Var.w) {
                    sp0Var.w = false;
                    AndroidUtilities.runOnUIThread(new op0(sp0Var, (byte) 3));
                }
                if (!sp0Var.E) {
                    sp0Var.E = true;
                    sp0Var.c.recycle();
                    break;
                }
                break;
            case 3:
                int i4 = sp0Var.a;
                NotificationCenter.getInstance(i4).removeObserver(sp0Var, NotificationCenter.fileLoaded);
                NotificationCenter.getInstance(i4).removeObserver(sp0Var, NotificationCenter.fileLoadFailed);
                NotificationCenter.getInstance(i4).removeObserver(sp0Var, NotificationCenter.fileLoadProgressChanged);
                break;
            default:
                sp0Var.x = false;
                if (!sp0Var.z && !sp0Var.v && !sp0Var.f.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    FileLoader fileLoader = FileLoader.getInstance(sp0Var.a);
                    ArrayList arrayList2 = new ArrayList();
                    for (Map.Entry entry : ((Map<?, ?>) sp0Var.h).entrySet()) {
                        if (elapsedRealtime - ((Long) entry.getValue()).longValue() >= 5000 && !fileLoader.isLoadingFile((String) entry.getKey())) {
                            FileLog.e("ChatExport: FileLoader is no longer loading " + ((String) entry.getKey()) + " and never said so; resolving it from disk");
                            arrayList2.add((String) entry.getKey());
                        }
                    }
                    if (arrayList2.isEmpty() && elapsedRealtime - sp0Var.y > 180000) {
                        arrayList2.addAll(sp0Var.f.keySet());
                        FileLog.e("ChatExport: no download activity for 180s, giving up on " + arrayList2.size() + " attachment(s)");
                        int size2 = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj2 = arrayList2.get(i5);
                            i5++;
                            AndroidUtilities.runOnUIThread(new pp0(sp0Var, (String) obj2, objArr2 == true ? 1 : 0));
                        }
                    }
                    int size3 = arrayList2.size();
                    while (i < size3) {
                        Object obj3 = arrayList2.get(i);
                        i++;
                        sp0Var.f(null, (String) obj3);
                    }
                    sp0Var.l();
                    break;
                }
                break;
        }
    }
}

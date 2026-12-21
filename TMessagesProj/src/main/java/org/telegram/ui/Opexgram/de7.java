package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

public final class de7 extends Fragment implements ou2 {
    public static final WeakHashMap b = new WeakHashMap();
    public final uq7 a = new uq7();

    @Override // ou2
    public final void a(String str, ku2 ku2Var) {
        this.a.a(str, ku2Var);
    }

    @Override // ou2
    public final ku2 b(Class cls, String str) {
        return (ku2) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // ou2
    public final Activity c() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((ku2) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((ku2) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.a.b(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        uq7 uq7Var = this.a;
        uq7Var.a = (byte) 5;
        Iterator it = ((Map) uq7Var.b).values().iterator();
        while (it.hasNext()) {
            ((ku2) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        uq7 uq7Var = this.a;
        uq7Var.a = (byte) 3;
        Iterator it = ((Map) uq7Var.b).values().iterator();
        while (it.hasNext()) {
            ((ku2) it.next()).onResume();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.a.c(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        uq7 uq7Var = this.a;
        uq7Var.a = (byte) 2;
        Iterator it = ((Map) uq7Var.b).values().iterator();
        while (it.hasNext()) {
            ((ku2) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        uq7 uq7Var = this.a;
        uq7Var.a = (byte) 4;
        Iterator it = ((Map) uq7Var.b).values().iterator();
        while (it.hasNext()) {
            ((ku2) it.next()).onStop();
        }
    }
}

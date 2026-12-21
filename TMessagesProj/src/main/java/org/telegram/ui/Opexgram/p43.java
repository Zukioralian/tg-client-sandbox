package org.telegram.ui.Opexgram;
import android.view.View;

public final /* synthetic */ class p43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;
    public final /* synthetic */ int c;

    public /* synthetic */ p43(View view, int i, byte b) {
        this.a = b;
        this.b = view;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        View view = this.b;
        switch (b) {
            case 0:
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), i, view.getPaddingBottom());
                break;
            default:
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), i, view.getPaddingBottom());
                break;
        }
    }
}

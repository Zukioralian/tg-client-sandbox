package org.telegram.ui.Opexgram;

import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.AlertsCreator;

/* loaded from: classes2.dex */
public final /* synthetic */ class k9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AlertsCreator.ThemedCursorEditText b;
    public final /* synthetic */ AlertDialog c;
    public final /* synthetic */ BaseFragment d;

    public /* synthetic */ k9(AlertsCreator.ThemedCursorEditText themedCursorEditText, AlertDialog alertDialog, BaseFragment baseFragment, byte b) {
        this.a = b;
        this.b = themedCursorEditText;
        this.c = alertDialog;
        this.d = baseFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        BaseFragment baseFragment = this.d;
        AlertDialog alertDialog = this.c;
        AlertsCreator.ThemedCursorEditText themedCursorEditText = this.b;
        switch (b) {
            case 0:
                AlertsCreator.lambda$createThemeCreateDialog$241(themedCursorEditText, alertDialog, baseFragment);
                break;
            default:
                AlertsCreator.processCreate(themedCursorEditText, alertDialog, baseFragment);
                break;
        }
    }
}

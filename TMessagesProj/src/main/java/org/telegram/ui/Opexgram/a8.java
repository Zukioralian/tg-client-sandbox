package org.telegram.ui.Opexgram;

import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundProviderBuilder;

/* loaded from: classes3.dex */
public final /* synthetic */ class a8 implements AlertDialog.OnButtonClickListener, BlurredBackgroundProviderBuilder.ColorProvider {
    public final /* synthetic */ AlertDialog a;

    public /* synthetic */ a8(AlertDialog alertDialog) {
        this.a = alertDialog;
    }

    @Override // org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundProviderBuilder.ColorProvider
    public final int getColor(Theme.ResourcesProvider resourcesProvider, boolean z) {
        return AlertDialog.c(this.a, resourcesProvider, z);
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        AlertDialog.e(this.a, alertDialog, i);
    }
}

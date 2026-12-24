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
        int lambda$prepareBlurSnapshot$8;
        lambda$prepareBlurSnapshot$8 = this.a.lambda$prepareBlurSnapshot$8(resourcesProvider, z);
        return lambda$prepareBlurSnapshot$8;
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        this.a.lambda$showCancelAlert$12(alertDialog, i);
    }
}

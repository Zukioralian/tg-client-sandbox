package org.telegram.ui.Opexgram;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.TextView;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetails;
import org.telegram.messenger.BillingController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.SecureDocument;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.NumberPicker;
import org.telegram.ui.Components.Paint.Views.StickerMakerView;
import org.telegram.ui.Components.SuggestEmojiView;
import org.telegram.ui.Gifts.ProfileGiftsContainer;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.PassportActivity;
import org.telegram.ui.Stars.StarGiftSheet;

/* loaded from: classes2.dex */
public final /* synthetic */ class cb implements NumberPicker.OnValueChangeListener, BillingController.ProductDetailsResponseListenerLegacy, AlertDialog.OnButtonClickListener, Utilities.Callback2Return, OnFailureListener, MediaDataController.KeywordResultCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ cb(int i, NumberPicker numberPicker, NumberPicker numberPicker2, NumberPicker numberPicker3, TextView textView) {
        this.a = (byte) 0;
        this.b = i;
        this.c = numberPicker;
        this.d = numberPicker2;
        this.e = numberPicker3;
        this.f = textView;
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 2:
                ((PassportActivity) obj4).lambda$addDocumentView$56((SecureDocument) obj3, this.b, (PassportActivity.SecureDocumentCell) obj2, (String) obj, alertDialog, i);
                break;
            default:
                ((StarGiftSheet.ResaleBuyTransferAlert) obj4).lambda$new$1(this.b, (Context) obj3, (Theme.ResourcesProvider) obj2, (Utilities.Callback2) obj, alertDialog, i);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ((StickerMakerView) this.c).lambda$segment$9((Bitmap) this.d, this.b, (Utilities.Callback) this.e, (Utilities.Callback) this.f, exc);
    }

    @Override // org.telegram.messenger.BillingController.ProductDetailsResponseListenerLegacy
    public final void onProductDetailsResponse(BillingResult billingResult, List<ProductDetails> productDetails) {
        kw kwVar = new kw();
        kwVar.a = billingResult.getResponseCode();
        kwVar.b = billingResult.getOnPurchasesUpdatedSubResponseCode();
        kwVar.c = billingResult.getDebugMessage();
        ((LoginActivity.LoginPayView) this.c).lambda$setParams$29((String) this.d, (String) this.e, (String) this.f, this.b, kwVar, productDetails);
    }

    @Override // org.telegram.ui.Components.NumberPicker.OnValueChangeListener
    public final void onValueChange(NumberPicker numberPicker, int i, int i2) {
        AlertsCreator.lambda$createPollCloseDatePickerDialog$168(this.b, (NumberPicker) this.c, (NumberPicker) this.d, (NumberPicker) this.e, (TextView) this.f, numberPicker, i, i2);
    }

    @Override // org.telegram.messenger.Utilities.Callback2Return
    public final Object run(Object obj, Object obj2) {
        Boolean lambda$new$7;
        lambda$new$7 = ((ProfileGiftsContainer) this.c).lambda$new$7(this.b, (BaseFragment) this.d, (Context) this.e, (Theme.ResourcesProvider) this.f, (Integer) obj, (View) obj2);
        return lambda$new$7;
    }

    public /* synthetic */ cb(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    @Override // org.telegram.messenger.MediaDataController.KeywordResultCallback
    public final void run(ArrayList arrayList, String str) {
        ((SuggestEmojiView) this.c).lambda$searchKeywords$3(this.b, (String) this.d, (HashSet) this.e, (ArrayList) this.f, arrayList, str);
    }

    public /* synthetic */ cb(NotificationCenter.NotificationCenterDelegate notificationCenterDelegate, Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = notificationCenterDelegate;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ cb(LoginActivity.LoginPayView loginPayView, String str, String str2, String str3, int i) {
        this.a = (byte) 1;
        this.c = loginPayView;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }
}

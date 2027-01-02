package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.Premium.PremiumFeatureBottomSheet;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.NewsLanguageMenu;
import org.telegram.ui.PassportActivity;
import org.telegram.ui.PaymentFormActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;

public final /* synthetic */ class p81 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ p81(ArrayList arrayList, TLGen_SecureRequiredType_secureRequiredType tL_secureRequiredType, PassportActivity passportActivity, boolean z) {
        this.a = (byte) 3;
        this.d = passportActivity;
        this.c = arrayList;
        this.e = tL_secureRequiredType;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.e;
        boolean z = this.b;
        Object obj2 = this.c;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((DataSettingsActivity) obj3).opex_lambda$createView$5((String) obj2, z, (AlertDialog.Builder) obj, view);
                break;
            case 1:
                NewsLanguageMenu.opex_lambda$addItem$6((ItemOptions) obj3, z, (Utilities.Callback) obj, (String) obj2, view);
                break;
            case 2:
                BottomSheet[] bottomSheetArr = (BottomSheet[]) obj3;
                ButtonWithCounterView buttonWithCounterView = (ButtonWithCounterView) obj2;
                Context context = (Context) obj;
                if (!z) {
                    bottomSheetArr[0].dismiss();
                    break;
                } else if (!buttonWithCounterView.isLoading()) {
                    buttonWithCounterView.setLoading(true);
                    lb4.d(1, new gj(buttonWithCounterView, context, bottomSheetArr, (byte) 27), new zy((byte) 25));
                    break;
                }
                break;
            case 3:
                ((PassportActivity) obj3).opex_lambda$addField$64((ArrayList) obj2, (TLGen_SecureRequiredType_secureRequiredType) obj, z, view);
                break;
            case 4:
                ((PaymentFormActivity) obj3).opex_lambda$sendData$64((Bulletin) obj2, z, (TLRPC.Message) obj, view);
                break;
            case 5:
                ((PaymentFormActivity) obj3).opex_lambda$sendData$59((Bulletin) obj2, z, (TLRPC.Message[]) obj, view);
                break;
            default:
                PremiumFeatureBottomSheet.k0((PremiumFeatureBottomSheet) obj3, (BaseFragment) obj2, z, (PremiumPreviewFragment.PremiumFeatureData) obj, view);
                break;
        }
    }

    public /* synthetic */ p81(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ p81(ItemOptions itemOptions, boolean z, Utilities.Callback callback, String str) {
        this.a = (byte) 1;
        this.d = itemOptions;
        this.b = z;
        this.e = callback;
        this.c = str;
    }

    public /* synthetic */ p81(boolean z, BottomSheet[] bottomSheetArr, ButtonWithCounterView buttonWithCounterView, Context context) {
        this.a = (byte) 2;
        this.b = z;
        this.d = bottomSheetArr;
        this.c = buttonWithCounterView;
        this.e = context;
    }
}

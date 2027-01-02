package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.content.DialogInterface;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.Utilities.Callback;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.AiAlways;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.EditTextCaption;
import org.telegram.ui.Components.NumberPicker;
import org.telegram.ui.Gifts.AuctionBidSheet;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.bots.BotLocation;
import org.telegram.ui.bots.SetupEmojiStatusSheet;

public final /* synthetic */ class z9 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ z9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                AlertsCreator.opex_lambda$createSimpleTextInputAlert$16((AlertsCreator.ThemedCursorEditText) obj3, (BaseFragment) obj2, (Activity) obj, dialogInterface);
                break;
            case 1:
                AlertsCreator.opex_lambda$createTimePickerDialog$115((Utilities.Callback) obj3, (NumberPicker) obj2, (NumberPicker) obj, dialogInterface);
                break;
            case 2:
                AuctionBidSheet.n0((EditTextCaption) obj3, (BaseFragment) obj2, (Activity) obj, dialogInterface);
                break;
            case 3:
                BotLocation.g((BotLocation) obj3, (boolean[]) obj2, (Utilities.Callback2) obj, dialogInterface);
                break;
            case 4:
                ((ChatActivityEnterView) obj3).opex_lambda$onSendLongClick$51((AiAlways.SendFx) obj2, (ChatActivityEnterView.SendButton) obj, dialogInterface);
                break;
            case 5:
                LoginActivity.PhoneView.o((LoginActivity.PhoneView) obj3, (AlertDialog) obj2, (boolean[]) obj, dialogInterface);
                break;
            default:
                SetupEmojiStatusSheet.f((boolean[]) obj3, (boolean[]) obj2, (Utilities.Callback) obj, dialogInterface);
                break;
        }
    }
}

package org.telegram.ui.Opexgram;
import java.io.IOException;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.NumberPicker;

public final /* synthetic */ class qa implements AlertDialog.OnButtonClickListener, m01 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qa(gg ggVar, my2 my2Var, de3 de3Var, IOException iOException, boolean z) {
        this.c = ggVar;
        this.d = my2Var;
        this.e = de3Var;
        this.f = iOException;
        this.b = z;
    }

    @Override // m01
    public final void accept(Object obj) {
        gg ggVar = (gg) this.c;
        ((zk3) obj).t(ggVar.b, (uk3) ggVar.c, (my2) this.d, (de3) this.e, (IOException) this.f, this.b);
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                AlertsCreator.D(this.b, (NumberPicker) obj4, (NumberPicker) obj3, (NumberPicker) obj2, (AlertsCreator.DatePickerDelegate) obj, alertDialog, i);
                break;
            default:
                ((SendMessagesHelper) obj4).opex_lambda$sendCallback$44(this.b, (MessageObject) obj3, (TL_keyboard.KeyboardButtonProto) obj2, (ChatActivity) obj, alertDialog, i);
                break;
        }
    }

    public /* synthetic */ qa(SendMessagesHelper sendMessagesHelper, boolean z, MessageObject messageObject, TL_keyboard.KeyboardButtonProto keyboardButtonProto, ChatActivity chatActivity) {
        this.c = sendMessagesHelper;
        this.b = z;
        this.d = messageObject;
        this.e = keyboardButtonProto;
        this.f = chatActivity;
    }

    public /* synthetic */ qa(boolean z, NumberPicker numberPicker, NumberPicker numberPicker2, NumberPicker numberPicker3, AlertsCreator.DatePickerDelegate datePickerDelegate) {
        this.b = z;
        this.c = numberPicker;
        this.d = numberPicker2;
        this.e = numberPicker3;
        this.f = datePickerDelegate;
    }
}

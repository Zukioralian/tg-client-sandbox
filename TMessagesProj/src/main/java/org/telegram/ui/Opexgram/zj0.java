package org.telegram.ui.Opexgram;

import org.telegram.messenger.LanguageDetector;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tlgen.*;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* loaded from: classes.dex */
public final /* synthetic */ class zj0 implements AlertsCreator.ScheduleDatePickerDelegate, LanguageDetector.StringCallback, TwoStepVerificationActivity.TwoStepVerificationActivityDelegate {
    public final /* synthetic */ Object a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ NotificationCenter.NotificationCenterDelegate c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zj0(MessageObject messageObject, SendMessagesHelper sendMessagesHelper, TL_keyboard.KeyboardButtonProto keyboardButtonProto, ChatActivity chatActivity, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = sendMessagesHelper;
        this.b = z;
        this.d = messageObject;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = chatActivity;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity.TwoStepVerificationActivityDelegate
    public final void didEnterPassword(TLGen_InputCheckPasswordSRP inputCheckPasswordSRP) {
        ((SendMessagesHelper) this.c).opex_lambda$sendCallback$43(this.b, (MessageObject) this.d, (TL_keyboard.KeyboardButtonProto) this.a, (TwoStepVerificationActivity) this.e, (ChatActivity) this.f, inputCheckPasswordSRP);
    }

    @Override // org.telegram.ui.Components.AlertsCreator.ScheduleDatePickerDelegate
    public final void didSelectDate(boolean z, int i, int i2) {
        ((ChatActivityEnterView) this.c).opex_lambda$onStickerSelected$137((TLRPC.Document) this.d, (String) this.a, this.e, (MessageObject.SendAnimationData) this.f, this.b, z, i, i2);
    }

    @Override // org.telegram.messenger.LanguageDetector.StringCallback
    public final void run(String str) {
        ((ProfileActivity) this.c).opex_lambda$processOnClickOrPress$89((String[]) this.d, (boolean[]) this.e, (String) this.a, this.b, (uj) this.f, str);
    }

    public /* synthetic */ zj0(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, Object obj, MessageObject.SendAnimationData sendAnimationData, boolean z) {
        this.c = chatActivityEnterView;
        this.d = document;
        this.a = str;
        this.e = obj;
        this.f = sendAnimationData;
        this.b = z;
    }

    public /* synthetic */ zj0(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, uj ujVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = ujVar;
    }
}

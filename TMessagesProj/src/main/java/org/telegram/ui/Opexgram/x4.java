package org.telegram.ui.Opexgram;
import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.messenger.PushListenerController;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.SimpleActionBar;
import org.telegram.ui.Business.ChatbotsActivity;
import org.telegram.ui.Cells.EditTextCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatEditActivity;
import org.telegram.ui.CodeFieldContainer;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.ChatAttachAlertGramLayout;
import org.telegram.ui.Components.CreateBotAlert;
import org.telegram.ui.Components.PasscodeView;
import org.telegram.ui.Components.ReportAlert;
import org.telegram.ui.Components.SearchField;
import org.telegram.ui.Components.ShareAlert;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.Components.UsersAlertBase;
import org.telegram.ui.GroupCreateActivity;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PassportActivity;
import org.telegram.ui.ProxySettingsActivity;
import org.telegram.ui.SelectChatUserSheet;
import org.telegram.ui.Stars.BotStarsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.iv.RichEditText;

public final /* synthetic */ class x4 implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        boolean lambda$checkCreateSearchField$13;
        boolean lambda$createView$2;
        boolean lambda$pollAddOptionModeStart$533;
        boolean lambda$createView$5;
        boolean lambda$createView$0;
        boolean lambda$setNumbersCount$0;
        boolean lambda$createView$22;
        boolean lambda$new$1;
        boolean lambda$new$2;
        boolean lambda$new$12;
        boolean lambda$createView$11;
        boolean lambda$setParams$5;
        boolean lambda$createView$1;
        boolean lambda$new$0;
        boolean lambda$createSearchLayout$1;
        boolean lambda$createView$23;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lambda$checkCreateSearchField$13 = ((ActionBarMenuItem) obj).lambda$checkCreateSearchField$13(textView, i, keyEvent);
                return lambda$checkCreateSearchField$13;
            case 1:
                return AlertsCreator.p1((l) obj, textView, i, keyEvent);
            case 2:
                lambda$createView$2 = ((BotStarsActivity) obj).lambda$createView$2(textView, i, keyEvent);
                return lambda$createView$2;
            case 3:
                lambda$pollAddOptionModeStart$533 = ((ChatActivity) obj).lambda$pollAddOptionModeStart$533(textView, i, keyEvent);
                return lambda$pollAddOptionModeStart$533;
            case 4:
                return ChatAttachAlertGramLayout.j((ChatAttachAlertGramLayout) obj, textView, i, keyEvent);
            case 5:
                lambda$createView$5 = ((ChatEditActivity) obj).lambda$createView$5(textView, i, keyEvent);
                return lambda$createView$5;
            case 6:
                lambda$createView$0 = ((ChatbotsActivity) obj).lambda$createView$0(textView, i, keyEvent);
                return lambda$createView$0;
            case 7:
                lambda$setNumbersCount$0 = ((CodeFieldContainer) obj).lambda$setNumbersCount$0(textView, i, keyEvent);
                return lambda$setNumbersCount$0;
            case 8:
                return CreateBotAlert.i((EditTextCell) obj, textView, i, keyEvent);
            case 9:
                return CreateBotAlert.c((r31) obj, textView, i, keyEvent);
            case 10:
                lambda$createView$22 = ((GroupCreateActivity) obj).lambda$createView$2(textView, i, keyEvent);
                return lambda$createView$22;
            case 11:
                lambda$new$1 = ((LoginActivity.LoginActivityPasswordView) obj).lambda$new$1(textView, i, keyEvent);
                return lambda$new$1;
            case 12:
                lambda$new$2 = ((LoginActivity.LoginActivityPhraseView) obj).lambda$new$2(textView, i, keyEvent);
                return lambda$new$2;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                lambda$new$12 = ((LoginActivity.LoginActivitySetupEmail) obj).lambda$new$1(textView, i, keyEvent);
                return lambda$new$12;
            case 14:
                fy2 fy2Var = (fy2) obj;
                if (i != 6) {
                    return false;
                }
                fy2Var.run();
                return true;
            case 15:
                f84 f84Var = (f84) obj;
                if (i != 4) {
                    return false;
                }
                f84Var.v0(f84Var.w.getText().toString());
                return true;
            case 16:
                wc4 wc4Var = (wc4) obj;
                if (i != 6) {
                    return false;
                }
                wc4Var.lambda$onNextPressed$17(null);
                return true;
            case 17:
                lambda$createView$11 = ((PasscodeActivity) obj).lambda$createView$11(textView, i, keyEvent);
                return lambda$createView$11;
            case 18:
                return PasscodeView.g((PasscodeView) obj, textView, i, keyEvent);
            case 19:
                lambda$setParams$5 = ((PassportActivity.PhoneConfirmationView) obj).lambda$setParams$5(textView, i, keyEvent);
                return lambda$setParams$5;
            case 20:
                lambda$createView$1 = ((ProxySettingsActivity) obj).lambda$createView$1(textView, i, keyEvent);
                return lambda$createView$1;
            case 21:
                return ReportAlert.k0((ReportAlert) obj, textView, i, keyEvent);
            case 22:
                return RichEditText.F((RichEditText) obj, textView, i, keyEvent);
            case 23:
                return SearchField.b((SearchField) obj, textView, i, keyEvent);
            case 24:
                lambda$new$0 = ((SelectChatUserSheet) obj).lambda$new$0(textView, i, keyEvent);
                return lambda$new$0;
            case 25:
                return ShareAlert.N0((ShareAlert) obj, textView, i, keyEvent);
            case 26:
                lambda$createSearchLayout$1 = ((SimpleActionBar) obj).lambda$createSearchLayout$1(textView, i, keyEvent);
                return lambda$createSearchLayout$1;
            case 27:
                return StickersAlert.N0((AlertDialog.Builder) obj, textView, i, keyEvent);
            case 28:
                lambda$createView$23 = ((TwoStepVerificationActivity) obj).lambda$createView$2(textView, i, keyEvent);
                return lambda$createView$23;
            default:
                return UsersAlertBase.SearchField.m((UsersAlertBase.SearchField) obj, textView, i, keyEvent);
        }
    }
}

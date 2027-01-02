package org.telegram.ui.Opexgram;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.IOException;
import java.util.ConcurrentModificationException;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.GenericProvider;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.NumberPicker;

public final /* synthetic */ class za implements NumberPicker.Formatter, NumberPicker.OnValueChangeListener, AlertDialog.OnButtonClickListener, GenericProvider, OnSuccessListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ za(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedCallback a(Object obj) {
        return (OnBackInvokedCallback) obj;
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedDispatcher b(Object obj) {
        return (OnBackInvokedDispatcher) obj;
    }

    public static /* synthetic */ void c() {
        throw new ConcurrentModificationException();
    }

    public static /* synthetic */ void e(Object obj, String str) {
        try {
        throw new IOException(str + obj);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // org.telegram.ui.NumberPicker.Formatter
    public final String format(int i) {
        String opex_lambda$createSoundFrequencyPickerDialog$185;
        String opex_lambda$createPollCloseDatePickerDialog$167;
        String opex_lambda$createPollCloseDatePickerDialog$169;
        String opex_lambda$createPollCloseDatePickerDialog$170;
        String opex_lambda$createTTLAlert$218;
        String opex_lambda$createStatusUntilDatePickerDialog$174;
        String opex_lambda$createStatusUntilDatePickerDialog$176;
        String opex_lambda$createStatusUntilDatePickerDialog$177;
        String opex_lambda$createTimePickerDialog$109;
        String opex_lambda$createTimePickerDialog$111;
        String valueOf;
        String opex_lambda$createCalendarPickerDialog$196;
        String opex_lambda$createCalendarPickerDialog$197;
        String valueOf2;
        String opex_lambda$createFormattedDatePickerDialog$159;
        String opex_lambda$createFormattedDatePickerDialog$161;
        switch (this.a) {
            case 0:
                opex_lambda$createSoundFrequencyPickerDialog$185 = AlertsCreator.opex_lambda$createSoundFrequencyPickerDialog$185(i);
                return opex_lambda$createSoundFrequencyPickerDialog$185;
            case 1:
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
            default:
                opex_lambda$createFormattedDatePickerDialog$161 = AlertsCreator.opex_lambda$createFormattedDatePickerDialog$161(i);
                return opex_lambda$createFormattedDatePickerDialog$161;
            case 2:
                opex_lambda$createPollCloseDatePickerDialog$167 = AlertsCreator.opex_lambda$createPollCloseDatePickerDialog$167(i);
                return opex_lambda$createPollCloseDatePickerDialog$167;
            case 3:
                opex_lambda$createPollCloseDatePickerDialog$169 = AlertsCreator.opex_lambda$createPollCloseDatePickerDialog$169(i);
                return opex_lambda$createPollCloseDatePickerDialog$169;
            case 4:
                opex_lambda$createPollCloseDatePickerDialog$170 = AlertsCreator.opex_lambda$createPollCloseDatePickerDialog$170(i);
                return opex_lambda$createPollCloseDatePickerDialog$170;
            case 5:
                opex_lambda$createTTLAlert$218 = AlertsCreator.opex_lambda$createTTLAlert$218(i);
                return opex_lambda$createTTLAlert$218;
            case 6:
                opex_lambda$createStatusUntilDatePickerDialog$174 = AlertsCreator.opex_lambda$createStatusUntilDatePickerDialog$174(i);
                return opex_lambda$createStatusUntilDatePickerDialog$174;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                opex_lambda$createStatusUntilDatePickerDialog$176 = AlertsCreator.opex_lambda$createStatusUntilDatePickerDialog$176(i);
                return opex_lambda$createStatusUntilDatePickerDialog$176;
            case 8:
                opex_lambda$createStatusUntilDatePickerDialog$177 = AlertsCreator.opex_lambda$createStatusUntilDatePickerDialog$177(i);
                return opex_lambda$createStatusUntilDatePickerDialog$177;
            case 10:
                opex_lambda$createTimePickerDialog$109 = AlertsCreator.opex_lambda$createTimePickerDialog$109(i);
                return opex_lambda$createTimePickerDialog$109;
            case 11:
                opex_lambda$createTimePickerDialog$111 = AlertsCreator.opex_lambda$createTimePickerDialog$111(i);
                return opex_lambda$createTimePickerDialog$111;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                valueOf = String.valueOf(i);
                return valueOf;
            case VoIPService.STATE_WAITING /* 13 */:
                opex_lambda$createCalendarPickerDialog$196 = AlertsCreator.opex_lambda$createCalendarPickerDialog$196(i);
                return opex_lambda$createCalendarPickerDialog$196;
            case VoIPService.STATE_REQUESTING /* 14 */:
                opex_lambda$createCalendarPickerDialog$197 = AlertsCreator.opex_lambda$createCalendarPickerDialog$197(i);
                return opex_lambda$createCalendarPickerDialog$197;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                valueOf2 = String.valueOf(i);
                return valueOf2;
            case 16:
                opex_lambda$createFormattedDatePickerDialog$159 = AlertsCreator.opex_lambda$createFormattedDatePickerDialog$159(i);
                return opex_lambda$createFormattedDatePickerDialog$159;
        }
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        switch (this.a) {
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                alertDialog.dismiss();
                break;
            case 18:
                alertDialog.dismiss();
                break;
            default:
                AlertsCreator.opex_lambda$createThemeCreateDialog$236(alertDialog, i);
                break;
        }
    }

    public final void onSuccess(Object obj) {
        AndroidUtilities.v((Void) obj);
    }

    @Override // org.telegram.ui.NumberPicker.OnValueChangeListener
    public final void onValueChange(NumberPicker numberPicker, int i, int i2) {
        switch (this.a) {
            case 1:
                AlertsCreator.opex_lambda$createSoundFrequencyPickerDialog$187(numberPicker, i, i2);
                break;
            default:
                AlertsCreator.opex_lambda$createMuteForPickerDialog$191(numberPicker, i, i2);
                break;
        }
    }

    public final Object provide(Object obj) {
        Integer num = (Integer) obj;
        switch (this.a) {
            case 23:
                return AndroidUtilities.d(num);
            default:
                return AndroidUtilities.k(num);
        }
    }
}

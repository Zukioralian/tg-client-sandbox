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
        throw new IOException(str + obj);
    }

    @Override // org.telegram.ui.Components.NumberPicker.Formatter
    public final String format(int i) {
        String lambda$createSoundFrequencyPickerDialog$185;
        String lambda$createPollCloseDatePickerDialog$167;
        String lambda$createPollCloseDatePickerDialog$169;
        String lambda$createPollCloseDatePickerDialog$170;
        String lambda$createTTLAlert$218;
        String lambda$createStatusUntilDatePickerDialog$174;
        String lambda$createStatusUntilDatePickerDialog$176;
        String lambda$createStatusUntilDatePickerDialog$177;
        String lambda$createTimePickerDialog$109;
        String lambda$createTimePickerDialog$111;
        String valueOf;
        String lambda$createCalendarPickerDialog$196;
        String lambda$createCalendarPickerDialog$197;
        String valueOf2;
        String lambda$createFormattedDatePickerDialog$159;
        String lambda$createFormattedDatePickerDialog$161;
        switch (this.a) {
            case 0:
                lambda$createSoundFrequencyPickerDialog$185 = AlertsCreator.lambda$createSoundFrequencyPickerDialog$185(i);
                return lambda$createSoundFrequencyPickerDialog$185;
            case 1:
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
            default:
                lambda$createFormattedDatePickerDialog$161 = AlertsCreator.lambda$createFormattedDatePickerDialog$161(i);
                return lambda$createFormattedDatePickerDialog$161;
            case 2:
                lambda$createPollCloseDatePickerDialog$167 = AlertsCreator.lambda$createPollCloseDatePickerDialog$167(i);
                return lambda$createPollCloseDatePickerDialog$167;
            case 3:
                lambda$createPollCloseDatePickerDialog$169 = AlertsCreator.lambda$createPollCloseDatePickerDialog$169(i);
                return lambda$createPollCloseDatePickerDialog$169;
            case 4:
                lambda$createPollCloseDatePickerDialog$170 = AlertsCreator.lambda$createPollCloseDatePickerDialog$170(i);
                return lambda$createPollCloseDatePickerDialog$170;
            case 5:
                lambda$createTTLAlert$218 = AlertsCreator.lambda$createTTLAlert$218(i);
                return lambda$createTTLAlert$218;
            case 6:
                lambda$createStatusUntilDatePickerDialog$174 = AlertsCreator.lambda$createStatusUntilDatePickerDialog$174(i);
                return lambda$createStatusUntilDatePickerDialog$174;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                lambda$createStatusUntilDatePickerDialog$176 = AlertsCreator.lambda$createStatusUntilDatePickerDialog$176(i);
                return lambda$createStatusUntilDatePickerDialog$176;
            case 8:
                lambda$createStatusUntilDatePickerDialog$177 = AlertsCreator.lambda$createStatusUntilDatePickerDialog$177(i);
                return lambda$createStatusUntilDatePickerDialog$177;
            case 10:
                lambda$createTimePickerDialog$109 = AlertsCreator.lambda$createTimePickerDialog$109(i);
                return lambda$createTimePickerDialog$109;
            case 11:
                lambda$createTimePickerDialog$111 = AlertsCreator.lambda$createTimePickerDialog$111(i);
                return lambda$createTimePickerDialog$111;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                valueOf = String.valueOf(i);
                return valueOf;
            case VoIPService.STATE_WAITING /* 13 */:
                lambda$createCalendarPickerDialog$196 = AlertsCreator.lambda$createCalendarPickerDialog$196(i);
                return lambda$createCalendarPickerDialog$196;
            case VoIPService.STATE_REQUESTING /* 14 */:
                lambda$createCalendarPickerDialog$197 = AlertsCreator.lambda$createCalendarPickerDialog$197(i);
                return lambda$createCalendarPickerDialog$197;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                valueOf2 = String.valueOf(i);
                return valueOf2;
            case 16:
                lambda$createFormattedDatePickerDialog$159 = AlertsCreator.lambda$createFormattedDatePickerDialog$159(i);
                return lambda$createFormattedDatePickerDialog$159;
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
                AlertsCreator.lambda$createThemeCreateDialog$236(alertDialog, i);
                break;
        }
    }

    public final void onSuccess(Object obj) {
        AndroidUtilities.v((Void) obj);
    }

    @Override // org.telegram.ui.Components.NumberPicker.OnValueChangeListener
    public final void onValueChange(NumberPicker numberPicker, int i, int i2) {
        switch (this.a) {
            case 1:
                AlertsCreator.lambda$createSoundFrequencyPickerDialog$187(numberPicker, i, i2);
                break;
            default:
                AlertsCreator.lambda$createMuteForPickerDialog$191(numberPicker, i, i2);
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

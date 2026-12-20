package org.telegram.ui.Opexgram;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LanguageDetector;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.NumberPicker;

public final /* synthetic */ class i implements LanguageDetector.ExceptionCallback, NumberPicker.Formatter, AlertDialog.OnButtonClickListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ i(byte b) {
        this.a = b;
    }

    @Override // org.telegram.ui.Components.NumberPicker.Formatter
    public final String format(int i) {
        String valueOf;
        String lambda$createBirthdayPickerDialog$148;
        String lambda$createScheduleDatePickerDialog$126;
        String lambda$createScheduleDatePickerDialog$128;
        String lambda$createScheduleDatePickerDialog$129;
        String lambda$createDatePickerDialog$117;
        String lambda$createSuggestedMessageDatePickerDialog$252;
        String lambda$createSuggestedMessageDatePickerDialog$253;
        String lambda$createDatePickerDialog$139;
        String lambda$createDatePickerDialog$141;
        String lambda$createDatePickerDialog$142;
        String lambda$createSoundFrequencyPickerDialog$183;
        String lambda$createSoundFrequencyPickerDialog$184;
        switch (this.a) {
            case 16:
                valueOf = String.valueOf(i);
                return valueOf;
            case VoIPService.STATE_BUSY /* 17 */:
                lambda$createBirthdayPickerDialog$148 = AlertsCreator.lambda$createBirthdayPickerDialog$148(i);
                return lambda$createBirthdayPickerDialog$148;
            case 18:
                lambda$createScheduleDatePickerDialog$126 = AlertsCreator.lambda$createScheduleDatePickerDialog$126(i);
                return lambda$createScheduleDatePickerDialog$126;
            case 19:
            default:
                lambda$createSoundFrequencyPickerDialog$184 = AlertsCreator.lambda$createSoundFrequencyPickerDialog$184(i);
                return lambda$createSoundFrequencyPickerDialog$184;
            case 20:
                lambda$createScheduleDatePickerDialog$128 = AlertsCreator.lambda$createScheduleDatePickerDialog$128(i);
                return lambda$createScheduleDatePickerDialog$128;
            case 21:
                lambda$createScheduleDatePickerDialog$129 = AlertsCreator.lambda$createScheduleDatePickerDialog$129(i);
                return lambda$createScheduleDatePickerDialog$129;
            case 22:
                lambda$createDatePickerDialog$117 = AlertsCreator.lambda$createDatePickerDialog$117(i);
                return lambda$createDatePickerDialog$117;
            case 23:
                lambda$createSuggestedMessageDatePickerDialog$252 = AlertsCreator.lambda$createSuggestedMessageDatePickerDialog$252(i);
                return lambda$createSuggestedMessageDatePickerDialog$252;
            case 24:
                lambda$createSuggestedMessageDatePickerDialog$253 = AlertsCreator.lambda$createSuggestedMessageDatePickerDialog$253(i);
                return lambda$createSuggestedMessageDatePickerDialog$253;
            case 25:
                lambda$createDatePickerDialog$139 = AlertsCreator.lambda$createDatePickerDialog$139(i);
                return lambda$createDatePickerDialog$139;
            case 26:
                lambda$createDatePickerDialog$141 = AlertsCreator.lambda$createDatePickerDialog$141(i);
                return lambda$createDatePickerDialog$141;
            case 27:
                lambda$createDatePickerDialog$142 = AlertsCreator.lambda$createDatePickerDialog$142(i);
                return lambda$createDatePickerDialog$142;
            case 28:
                lambda$createSoundFrequencyPickerDialog$183 = AlertsCreator.lambda$createSoundFrequencyPickerDialog$183(i);
                return lambda$createSoundFrequencyPickerDialog$183;
        }
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        alertDialog.dismiss();
    }

    public final void run(Exception exc) {
        switch (this.a) {
            case 0:
                FileLog.e(exc);
                break;
            default:
                FileLog.e(exc);
                break;
        }
    }
}

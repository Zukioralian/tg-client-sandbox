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
        String opex_lambda$createBirthdayPickerDialog$148;
        String opex_lambda$createScheduleDatePickerDialog$126;
        String opex_lambda$createScheduleDatePickerDialog$128;
        String opex_lambda$createScheduleDatePickerDialog$129;
        String opex_lambda$createDatePickerDialog$117;
        String opex_lambda$createSuggestedMessageDatePickerDialog$252;
        String opex_lambda$createSuggestedMessageDatePickerDialog$253;
        String opex_lambda$createDatePickerDialog$139;
        String opex_lambda$createDatePickerDialog$141;
        String opex_lambda$createDatePickerDialog$142;
        String opex_lambda$createSoundFrequencyPickerDialog$183;
        String opex_lambda$createSoundFrequencyPickerDialog$184;
        switch (this.a) {
            case 16:
                valueOf = String.valueOf(i);
                return valueOf;
            case VoIPService.STATE_BUSY /* 17 */:
                opex_lambda$createBirthdayPickerDialog$148 = AlertsCreator.opex_lambda$createBirthdayPickerDialog$148(i);
                return opex_lambda$createBirthdayPickerDialog$148;
            case 18:
                opex_lambda$createScheduleDatePickerDialog$126 = AlertsCreator.opex_lambda$createScheduleDatePickerDialog$126(i);
                return opex_lambda$createScheduleDatePickerDialog$126;
            case 19:
            default:
                opex_lambda$createSoundFrequencyPickerDialog$184 = AlertsCreator.opex_lambda$createSoundFrequencyPickerDialog$184(i);
                return opex_lambda$createSoundFrequencyPickerDialog$184;
            case 20:
                opex_lambda$createScheduleDatePickerDialog$128 = AlertsCreator.opex_lambda$createScheduleDatePickerDialog$128(i);
                return opex_lambda$createScheduleDatePickerDialog$128;
            case 21:
                opex_lambda$createScheduleDatePickerDialog$129 = AlertsCreator.opex_lambda$createScheduleDatePickerDialog$129(i);
                return opex_lambda$createScheduleDatePickerDialog$129;
            case 22:
                opex_lambda$createDatePickerDialog$117 = AlertsCreator.opex_lambda$createDatePickerDialog$117(i);
                return opex_lambda$createDatePickerDialog$117;
            case 23:
                opex_lambda$createSuggestedMessageDatePickerDialog$252 = AlertsCreator.opex_lambda$createSuggestedMessageDatePickerDialog$252(i);
                return opex_lambda$createSuggestedMessageDatePickerDialog$252;
            case 24:
                opex_lambda$createSuggestedMessageDatePickerDialog$253 = AlertsCreator.opex_lambda$createSuggestedMessageDatePickerDialog$253(i);
                return opex_lambda$createSuggestedMessageDatePickerDialog$253;
            case 25:
                opex_lambda$createDatePickerDialog$139 = AlertsCreator.opex_lambda$createDatePickerDialog$139(i);
                return opex_lambda$createDatePickerDialog$139;
            case 26:
                opex_lambda$createDatePickerDialog$141 = AlertsCreator.opex_lambda$createDatePickerDialog$141(i);
                return opex_lambda$createDatePickerDialog$141;
            case 27:
                opex_lambda$createDatePickerDialog$142 = AlertsCreator.opex_lambda$createDatePickerDialog$142(i);
                return opex_lambda$createDatePickerDialog$142;
            case 28:
                opex_lambda$createSoundFrequencyPickerDialog$183 = AlertsCreator.opex_lambda$createSoundFrequencyPickerDialog$183(i);
                return opex_lambda$createSoundFrequencyPickerDialog$183;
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

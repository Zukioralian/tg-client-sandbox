package org.telegram.ui.Opexgram;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.OAuthSheet;

public final /* synthetic */ class ar0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Utilities.Callback b;
    public final /* synthetic */ int c;

    public /* synthetic */ ar0(byte b, int i, Utilities.Callback callback) {
        this.a = b;
        this.b = callback;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        Utilities.Callback callback = this.b;
        switch (b) {
            case 0:
                callback.run(Integer.valueOf(i));
                break;
            case 1:
                DictationLid.opex_lambda$measureSpeech$10(callback, i);
                break;
            case 2:
                MessagesStorage.opex_lambda$deleteLocalVoiceTranscriptions$128(callback, i);
                break;
            case 3:
                OAuthSheet.opex_lambda$handle$5(callback, i);
                break;
            default:
                callback.run(Integer.valueOf(i));
                break;
        }
    }
}

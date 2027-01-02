package org.telegram.ui.Opexgram;
import android.net.Uri;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.AudioPlayerAlert;

public final /* synthetic */ class on implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AudioPlayerAlert b;

    public /* synthetic */ on(AudioPlayerAlert audioPlayerAlert, byte b) {
        this.a = b;
        this.b = audioPlayerAlert;
    }

    @Override // org.telegram.messenger.Utilities.Callback
    public final void run(Object obj) {
        byte b = this.a;
        AudioPlayerAlert audioPlayerAlert = this.b;
        switch (b) {
            case 0:
                audioPlayerAlert.opex_lambda$onSubItemClick$23((MessageObject) obj);
                break;
            case 1:
                audioPlayerAlert.opex_lambda$saveToMusic$57((Uri) obj);
                break;
            default:
                audioPlayerAlert.opex_lambda$toggleLyrics$16((Long) obj);
                break;
        }
    }
}

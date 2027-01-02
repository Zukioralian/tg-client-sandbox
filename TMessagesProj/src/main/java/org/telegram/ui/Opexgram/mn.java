package org.telegram.ui.Opexgram;
import org.telegram.ui.Components.AudioPlayerAlert;

public final /* synthetic */ class mn implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AudioPlayerAlert b;

    public /* synthetic */ mn(AudioPlayerAlert audioPlayerAlert, byte b) {
        this.a = b;
        this.b = audioPlayerAlert;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        AudioPlayerAlert audioPlayerAlert = this.b;
        switch (b) {
            case 0:
                audioPlayerAlert.opex_lambda$onSubItemClick$18();
                break;
            case 1:
                audioPlayerAlert.opex_lambda$toggleLyrics$15();
                break;
            case 2:
                audioPlayerAlert.opex_lambda$saveToProfile$27();
                break;
            default:
                audioPlayerAlert.opex_lambda$saveToProfile$30();
                break;
        }
    }
}

package org.telegram.ui.Opexgram;
import android.media.AudioManager;
import org.telegram.messenger.MediaController;

public final /* synthetic */ class pm implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pm(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        fm fmVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                rm rmVar = (rm) obj;
                rmVar.getClass();
                if (i != -3 && i != -2) {
                    if (i == -1) {
                        gs1 gs1Var = rmVar.c;
                        if (gs1Var != null) {
                            gs1Var.h.b(33, -1, 0).b();
                        }
                        rmVar.a();
                        rmVar.b(1);
                        break;
                    } else if (i == 1) {
                        rmVar.b(2);
                        gs1 gs1Var2 = rmVar.c;
                        if (gs1Var2 != null) {
                            gs1Var2.h.b(33, 1, 0).b();
                            break;
                        }
                    } else {
                        yz4.t(i, "Unknown focus change type: ", "AudioFocusManager");
                        break;
                    }
                } else if (i != -2 && ((fmVar = rmVar.d) == null || fmVar.a != 1)) {
                    rmVar.b(4);
                    break;
                } else {
                    gs1 gs1Var3 = rmVar.c;
                    if (gs1Var3 != null) {
                        gs1Var3.h.b(33, 0, 0).b();
                    }
                    rmVar.b(3);
                    break;
                }
                break;
            default:
                ((MediaController) obj).onAudioRecordFocusChange(i);
                break;
        }
    }
}

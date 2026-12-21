package org.telegram.ui.Opexgram;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.VideoEditedInfo;
import org.telegram.ui.ChatActivity;

public final /* synthetic */ class ul4 implements Utilities.Callback {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ VideoEditedInfo c;
    public final /* synthetic */ ChatActivity d;
    public final /* synthetic */ int e;
    public final /* synthetic */ long f;
    public final /* synthetic */ SpannableStringBuilder g;

    public /* synthetic */ ul4(int i, String str, VideoEditedInfo videoEditedInfo, ChatActivity chatActivity, int i2, long j, SpannableStringBuilder spannableStringBuilder) {
        this.a = i;
        this.b = str;
        this.c = videoEditedInfo;
        this.d = chatActivity;
        this.e = i2;
        this.f = j;
        this.g = spannableStringBuilder;
    }

    public final void run(Object obj) {
        Utilities.globalQueue.postRunnable(new vl4(this.a, this.b, this.c, this.d, this.e, this.f, (Long) obj, this.g));
    }
}

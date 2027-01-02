package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutionException;
import org.telegram.messenger.FeedTelemetry;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.Paint.Views.PhotoView;
import org.telegram.ui.Stories.recorder.StoryEntry;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

public final /* synthetic */ class tt1 implements FeedTelemetry.Timed.Sink, Continuation, NativeLifecycleLock.NativePointerCallable, StoryEntry.DecodeBitmap, Utilities.Callback2Return {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;

    public /* synthetic */ tt1(wv0 wv0Var, String str) {
        this.a = (byte) 2;
        this.b = str;
    }

    public final Object call(long j) {
        return PeerConnectionFactory.a(j, this.b);
    }

    public final Bitmap decode(BitmapFactory.Options options) {
        return PhotoView.P(this.b, options);
    }

    @Override // org.telegram.messenger.Utilities.Callback2Return
    public final Object run(Object obj, Object obj2) {
        Integer first = (Integer) obj;
        Integer second = (Integer) obj2;
        if (first.intValue() == 0) {
            return org.telegram.messenger.LocaleController.formatPluralString(this.b, second.intValue(), new Object[0]);
        }
        return String.valueOf(second);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        try {
        byte b = this.a;
        String str = this.b;
        switch (b) {
            case 1:
                if (!task.isSuccessful()) {
                    throw new ExecutionException(task.getException());
                }
                String str2 = (String) task.getResult();
                if (TextUtils.isEmpty(str2) || !str2.endsWith(str)) {
                    throw new ExecutionException(new IllegalArgumentException("Unexpected Error: FID NOT matching!"));
                }
                return str;
            default:
                return !task.isSuccessful() ? Tasks.forException(wv0.d(task)) : Tasks.forResult(new Pair((String) task.getResult(), str));
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public /* synthetic */ tt1(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    @Override // org.telegram.messenger.FeedTelemetry.Timed.Sink
    public final void end(org.telegram.messenger.FeedTelemetry.Event event, Integer duration) {
        throw new AbstractMethodError();
    }
}

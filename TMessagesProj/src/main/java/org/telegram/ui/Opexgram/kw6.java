package org.telegram.ui.Opexgram;
import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

public abstract class kw6 {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static c21 b(View view, c21 c21Var) {
        ContentInfo e = c21Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? c21Var : new c21(new a21(performReceiveContent));
    }
}

package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

public abstract class mg {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        y11 y11Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                y11Var = new x11(clipData, 3);
            } else {
                z11 z11Var = new z11();
                z11Var.b = clipData;
                z11Var.c = (byte) 3;
                y11Var = z11Var;
            }
            mw6.j(textView, y11Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        y11 y11Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            y11Var = new x11(clipData, 3);
        } else {
            z11 z11Var = new z11();
            z11Var.b = clipData;
            z11Var.c = (byte) 3;
            y11Var = z11Var;
        }
        mw6.j(view, y11Var.build());
        return true;
    }
}

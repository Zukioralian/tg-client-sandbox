package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import org.scilab.forge.jlatexmath.FontInfo;
import org.telegram.tgnet.ConnectionsManager;

public final class k3 {
    public static final k3 e;
    public static final k3 f;
    public static final k3 g;
    public static final k3 h;
    public static final k3 i;
    public static final k3 j;
    public final Object a;
    public final int b;
    public final Class c;
    public final x01 d;

    static {
        new k3(1, (String) null);
        new k3(2, (String) null);
        new k3(4, (String) null);
        new k3(8, (String) null);
        e = new k3(16, (String) null);
        new k3(32, (String) null);
        new k3(64, (String) null);
        new k3(ConnectionsManager.RequestFlagNeedQuickAck, (String) null);
        new k3(s3.class, FontInfo.NUMBER_OF_CHAR_CODES);
        new k3(s3.class, t90.AUDIO_CONTENT_BUFFER_SIZE);
        new k3(t3.class, ConnectionsManager.RequestFlagDoNotWaitFloodWait);
        new k3(t3.class, ConnectionsManager.RequestFlagListenAfterCancel);
        f = new k3(4096, (String) null);
        g = new k3(8192, (String) null);
        new k3(16384, (String) null);
        new k3(32768, (String) null);
        new k3(ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait, (String) null);
        new k3(x3.class, ConnectionsManager.RequestFlagSmallDownload);
        new k3(ConnectionsManager.RequestFlagDownloadByteBudget, (String) null);
        new k3(524288, (String) null);
        new k3(1048576, (String) null);
        new k3(y3.class, 2097152);
        new k3(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        new k3(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, v3.class);
        h = new k3(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        new k3(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        i = new k3(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        new k3(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        int i2 = Build.VERSION.SDK_INT;
        new k3(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
        new k3(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
        new k3(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
        new k3(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
        new k3(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        j = new k3(i2 >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, R.id.accessibilityActionSetProgress, null, null, w3.class);
        new k3(i2 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, u3.class);
        new k3(i2 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
        new k3(i2 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
        new k3(i2 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
        new k3(i2 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
        new k3(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
        new k3(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
        new k3(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
        new k3(i2 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
        new k3(i2 >= 34 ? m3.e() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
    }

    public k3(Object obj, int i2, String str, x01 x01Var, Class cls) {
        this.b = i2;
        this.d = x01Var;
        if (obj == null) {
            this.a = new AccessibilityNodeInfo.AccessibilityAction(i2, str);
        } else {
            this.a = obj;
        }
        this.c = cls;
    }

    public final int a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof k3)) {
            return false;
        }
        Object obj2 = ((k3) obj).a;
        Object obj3 = this.a;
        return obj3 == null ? obj2 == null : obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String e2 = n3.e(this.b);
        if (e2.equals("ACTION_UNKNOWN")) {
            Object obj = this.a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                e2 = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(e2);
        return sb.toString();
    }

    public k3(Class cls, int i2) {
        this(null, i2, null, null, cls);
    }

    public k3(int i2, String str) {
        this(null, i2, str, null, null);
    }
}

package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.Components.BulletinFactory;

public final class k43 extends ActionBar.ActionBarMenuOnItemClick {
    public final /* synthetic */ mn a;
    public final /* synthetic */ m43 b;

    public k43(m43 m43Var, mn mnVar) {
        this.b = m43Var;
        this.a = mnVar;
    }

    public final void onItemClick(int i) {
        if (i == -1) {
            this.a.run();
            return;
        }
        m43 m43Var = this.b;
        if (i >= 200) {
            int i2 = i - 200;
            if (i2 >= 0) {
                int[] iArr = hi4.a;
                if (i2 < iArr.length) {
                    m43Var.c.setFontScale(iArr[i2]);
                    return;
                }
                return;
            }
            return;
        }
        b43 b43Var = m43Var.w;
        String str = null;
        if (b43Var != null && (!b43Var.a.isEmpty() || !b43Var.b.isEmpty())) {
            StringBuilder sb = new StringBuilder();
            String a = m43Var.a();
            if (!TextUtils.isEmpty(a)) {
                x93.w(-212035966211624L, a, sb);
            }
            if (m43Var.w.a()) {
                for (int i3 = 0; i3 < m43Var.w.a.size(); i3++) {
                    String str2 = ((a43) m43Var.w.a.get(i3)).c;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb.append(str2);
                    sb.append('\n');
                }
            } else {
                sb.append(m43Var.w.b);
            }
            if ("lrclib".equals(m43Var.w.c)) {
                str = LocaleController.getString(R.string.OpexgramLyricsSourceLrclib);
            } else if ("id3".equals(m43Var.w.c)) {
                str = LocaleController.getString(R.string.OpexgramLyricsSourceTags);
            }
            if (str != null) {
                sb.append('\n');
                sb.append(str);
            }
            str = sb.toString().trim();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (i == 101) {
            if (AndroidUtilities.addToClipboard(str)) {
                of4.w(BulletinFactory.of(m43Var, m43Var.a), R.string.OpexgramLyricsCopied);
            }
        } else if (i == 102) {
            try {
                Activity findActivity = AndroidUtilities.findActivity(m43Var.getContext());
                if (findActivity != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", str);
                    findActivity.startActivity(Intent.createChooser(intent, LocaleController.getString(R.string.ShareFile)));
                }
            } catch (Exception unused) {
            }
        }
    }
}

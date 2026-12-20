package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.RadialProgressView;

public final /* synthetic */ class f75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i75 b;

    public /* synthetic */ f75(i75 i75Var, byte b) {
        this.a = b;
        this.b = i75Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                i75 i75Var = this.b;
                i75Var.y0(new g75(i75Var, (byte) 2));
                break;
            case 1:
                i75 i75Var2 = this.b;
                if (i75Var2.l0(true)) {
                    i75Var2.x0(new g75(i75Var2, (byte) 0));
                    break;
                }
                break;
            case 2:
                i75 i75Var3 = this.b;
                ChatActivity chatActivity = i75Var3.a;
                TLRPC.Chat currentChat = chatActivity.getCurrentChat();
                if (chatActivity.getChatMode() != 1 && !chatActivity.isInPreviewMode()) {
                    if ((currentChat == null || ChatObject.canSendStickers(currentChat)) && i75Var3.d.d() != 0) {
                        ir5 ir5Var = i75Var3.e;
                        r75 r75Var = i75Var3.d;
                        ql4.c();
                        int i2 = ql4.g;
                        ql4.c();
                        Bitmap B = ir5Var.B(r75Var, null, 1, 0, i2, ql4.h, true);
                        if (B != null) {
                            Utilities.globalQueue.postRunnable(new wv4(i75Var3, B, i75Var3.p0(), (byte) 13));
                            break;
                        } else {
                            i75Var3.n0();
                            break;
                        }
                    }
                }
                break;
            case 3:
                i75 i75Var4 = this.b;
                i75Var4.x0(new g75(i75Var4, (byte) 1));
                break;
            case 4:
                i75 i75Var5 = this.b;
                i75Var5.x0(new g75(i75Var5, (byte) 3));
                break;
            case 5:
                i75 i75Var6 = this.b;
                f75 f75Var = i75Var6.z;
                ImageView imageView = i75Var6.l;
                TextView textView = i75Var6.p;
                RadialProgressView radialProgressView = i75Var6.n;
                ScrollView scrollView = i75Var6.h;
                r75 r75Var2 = i75Var6.d;
                i75Var6.V = false;
                if (!i75Var6.W) {
                    if (!r75Var2.isLayoutRequested() && r75Var2.getMeasuredWidth() > 0) {
                        if (r75Var2.d() != 0) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            ir5 ir5Var2 = i75Var6.e;
                            r75 r75Var3 = i75Var6.d;
                            Bitmap bitmap = i75Var6.G;
                            ql4.c();
                            int i3 = ql4.e;
                            ql4.c();
                            int i4 = ql4.f;
                            ql4.c();
                            int i5 = ql4.g;
                            ql4.c();
                            Bitmap B2 = ir5Var2.B(r75Var3, bitmap, i3, i4, i5, ql4.h, false);
                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                            i75Var6.T = elapsedRealtime2;
                            i75Var6.S = Math.max(280L, (elapsedRealtime2 - elapsedRealtime) << 2);
                            int i6 = i75Var6.N + 1;
                            i75Var6.N = i6;
                            if (B2 != null) {
                                i75Var6.Q = r75Var2.c();
                                i75Var6.H = B2;
                                i75Var6.M++;
                                textView.setVisibility(8);
                                radialProgressView.setVisibility(8);
                                scrollView.setVisibility(0);
                                imageView.setImageBitmap(B2);
                                FrameLayout frameLayout = i75Var6.f;
                                if (i75Var6.H != null) {
                                    int max = Math.max(1, Math.round(i75Var6.H.getHeight() * Math.min(1.0f, (frameLayout.getWidth() > 0 ? frameLayout.getWidth() : AndroidUtilities.displaySize.x - AndroidUtilities.dp(28.0f)) / i75Var6.H.getWidth())));
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
                                    layoutParams.height = max;
                                    imageView.setLayoutParams(layoutParams);
                                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) scrollView.getLayoutParams();
                                    layoutParams2.height = Math.min(max, (int) (AndroidUtilities.displaySize.y * 0.45f));
                                    scrollView.setLayoutParams(layoutParams2);
                                }
                                i75Var6.w0();
                                AndroidUtilities.cancelRunOnUIThread(f75Var);
                                AndroidUtilities.runOnUIThread(f75Var, 450L);
                                break;
                            } else if (i6 < 16) {
                                i75Var6.t0(120L);
                                break;
                            }
                        } else {
                            i75Var6.H = null;
                            i75Var6.M++;
                            File file = i75Var6.I;
                            if (file != null && file != i75Var6.J) {
                                file.delete();
                            }
                            i75Var6.I = null;
                            radialProgressView.setVisibility(8);
                            scrollView.setVisibility(8);
                            textView.setVisibility(0);
                            i75Var6.w0();
                            break;
                        }
                    } else {
                        i75Var6.t0(32L);
                        break;
                    }
                }
                break;
            case 6:
                this.b.m0();
                break;
            case 7:
                this.b.s0();
                break;
            case 8:
                this.b.u0();
                break;
            default:
                i75 i75Var7 = this.b;
                if (!i75Var7.V && !i75Var7.W && i75Var7.U && i75Var7.N < 16) {
                    long elapsedRealtime3 = SystemClock.elapsedRealtime();
                    if (elapsedRealtime3 < i75Var7.P && (i = i75Var7.O) > 0) {
                        i75Var7.O = i - 1;
                    } else if (i75Var7.d.c() == i75Var7.Q) {
                    }
                    i75Var7.t0(Math.max(16L, i75Var7.S - (elapsedRealtime3 - i75Var7.T)));
                    break;
                }
                break;
        }
    }
}

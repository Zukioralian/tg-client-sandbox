package org.telegram.ui.Opexgram;
import android.app.RemoteInput;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Looper;
import android.view.MenuItem;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public abstract class vm {
    public static AudioManager a;

    public static void a(AudioManager audioManager, um umVar) {
        if (Build.VERSION.SDK_INT < 26) {
            audioManager.abandonAudioFocus(umVar.b);
            return;
        }
        Object obj = umVar.f;
        obj.getClass();
        audioManager.abandonAudioFocusRequest((AudioFocusRequest) obj);
    }

    public static Icon b(Bitmap bitmap) {
        return Icon.createWithAdaptiveBitmap(bitmap);
    }

    public static synchronized AudioManager c(Context context) {
        synchronized (vm.class) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                a = null;
            }
            AudioManager audioManager = a;
            if (audioManager != null) {
                return audioManager;
            }
            Looper myLooper = Looper.myLooper();
            if (myLooper == null || myLooper == Looper.getMainLooper()) {
                AudioManager audioManager2 = (AudioManager) applicationContext.getSystemService("audio");
                a = audioManager2;
                audioManager2.getClass();
                return audioManager2;
            }
            az0 az0Var = new az0();
            dt.a().execute(new m(applicationContext, az0Var, (byte) 12));
            az0Var.b();
            AudioManager audioManager3 = a;
            audioManager3.getClass();
            return audioManager3;
        }
    }

    public static boolean d(File file, File file2) {
        try {
            Files.move(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public static Intent e(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i) {
        return (i & 4) != 0 ? context.registerReceiver(broadcastReceiver, intentFilter, fi.l(context), null) : context.registerReceiver(broadcastReceiver, intentFilter, null, null, i & 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0025, code lost:

        if (r0 == Integer.MIN_VALUE) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int f(AudioManager audioManager, um umVar) {
        int volumeControlStream = 0;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            Object obj = umVar.f;
            obj.getClass();
            return audioManager.requestAudioFocus((AudioFocusRequest) obj);
        }
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = umVar.b;
        fm fmVar = umVar.d;
        fmVar.getClass();
        if (i >= 26) {
            try {
                volumeControlStream = fmVar.b().getVolumeControlStream();
            } catch (RuntimeException unused) {
            }
        } else {
            if ((fmVar.b & 1) != 1) {
                switch (fmVar.c) {
                    case 2:
                        volumeControlStream = 0;
                        break;
                    case 3:
                        volumeControlStream = 8;
                        break;
                    case 4:
                        volumeControlStream = 4;
                        break;
                    case 5:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        volumeControlStream = 5;
                        break;
                    case 6:
                        volumeControlStream = 2;
                        break;
                    case 11:
                        volumeControlStream = 10;
                        break;
                    case 12:
                    default:
                        volumeControlStream = 3;
                        break;
                    case 13:
                        break;
                }
            }
            volumeControlStream = 1;
        }
        return audioManager.requestAudioFocus(onAudioFocusChangeListener, volumeControlStream, umVar.a);
    }

    public static void g(RemoteInput.Builder builder, String str) {
        builder.setAllowDataType(str, true);
    }

    public static void h(MenuItem menuItem, char c, int i) {
        menuItem.setAlphabeticShortcut(c, i);
    }

    public static void i(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setContentDescription(charSequence);
    }

    public static void j(MenuItem menuItem, ColorStateList colorStateList) {
        menuItem.setIconTintList(colorStateList);
    }

    public static void k(MenuItem menuItem, PorterDuff.Mode mode) {
        menuItem.setIconTintMode(mode);
    }

    public static void l(MenuItem menuItem, char c, int i) {
        menuItem.setNumericShortcut(c, i);
    }

    public static void m(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setTooltipText(charSequence);
    }
}

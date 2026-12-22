package org.telegram.ui.Opexgram;
import android.R;
import android.animation.Animator;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.text.style.DynamicDrawableSpan;
import android.text.style.ReplacementSpan;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Collections;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.telegram.tgnet.ConnectionsManager;

public class ni3 implements xx, q81, d90 {
    public static b87 f;
    public static int n;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public static final int[] d = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final Object e = new Object();
    public static final Status h = new Status(8, "The connection to Google Play services was lost", null);
    public static final Object l = new Object();

    public ni3(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        di3 di3Var;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (TextUtils.isEmpty(str)) {
            bq2.j("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = nl3.b;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (queryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else if (queryBroadcastReceivers.size() > 1) {
                ak7.f("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            }
            componentName = componentName2;
            if (componentName == null) {
                ak7.e("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? ConnectionsManager.FileTypeVideo : 0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 37) {
            di3Var = new ii3();
            this.b = di3Var;
        } else if (i2 >= 29) {
            di3Var = new gi3();
            this.b = di3Var;
        } else if (i2 >= 28) {
            di3Var = new ei3();
            this.b = di3Var;
        } else {
            di3Var = new di3(context, str, bundle);
            this.b = di3Var;
        }
        Looper myLooper = Looper.myLooper();
        E(new uh3(), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
        di3Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new zd7(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ni3 a(Context context) {
        FileChannel fileChannel;
        FileLock fileLock;
        Throwable failure;
        try {
            fileChannel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLock = fileChannel.lock();
            } catch (IOException | Error | OverlappingFileLockException e2) {
                failure = e2;
                fileLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e3) {
            failure = e3;
            fileChannel = null;
            fileLock = null;
        }
        try {
            return new ni3((Object) fileChannel, (Object) fileLock, (byte) 20);
        } catch (IOException e4) {
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e4);
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (IOException unused) {
                }
            }
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException unused2) {
                }
            }
            return null;
        } catch (Error e5) {
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e5);
            if (fileLock != null) {
            }
            if (fileChannel != null) {
            }
            return null;
        } catch (OverlappingFileLockException e6) {
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e6);
            if (fileLock != null) {
            }
            if (fileChannel != null) {
            }
            return null;
        }
    }

    public static void b(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(k63.c[i]);
        if (i2 != 0) {
            iArr2[0] = iArr2[0] + 1;
        }
        iArr[0] = (i * iArr2[0]) + iArr[0];
    }

    public static Task c(Context context, Intent intent, boolean z) {
        b87 b87Var;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (e) {
            b87Var = f;
            if (b87Var == null) {
                b87Var = new b87(context);
                f = b87Var;
            }
        }
        if (!z) {
            return b87Var.b(intent).continueWith(new p7((byte) 1), new cn1((byte) 17));
        }
        if (ir5.s().v(context)) {
            rm7.c(context, b87Var, intent);
        } else {
            b87Var.b(intent);
        }
        return Tasks.forResult(-1);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055 A[ADDED_TO_REGION, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean e(CharSequence charSequence, int i, int i2) {
        char charAt;
        char charAt2 = charSequence.charAt(i2);
        int E = yz4.E(i);
        if (E != 0) {
            if (E == 1) {
                return charAt2 == 241 || charAt2 == 242 || charAt2 == 243 || charAt2 == 244 || " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u007fÿ".indexOf(charAt2) >= 0;
            }
            if (E == 2) {
                if (charAt2 != 241) {
                    int i3 = i2 + 1;
                    return i3 < charSequence.length() && charAt2 >= '0' && charAt2 <= '9' && (charAt = charSequence.charAt(i3)) >= '0' && charAt <= '9';
                }
            }
        }
        if (charAt2 == 241 || charAt2 == 242 || charAt2 == 243 || charAt2 == 244 || " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001fÿ".indexOf(charAt2) >= 0) {
        }
    }

    public static String f(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName() + "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#r8-abstract-class";
    }

    public static boolean h(CharSequence charSequence, int i, int i2) {
        if (!(charSequence instanceof Spanned)) {
            return false;
        }
        ReplacementSpan[] replacementSpanArr = (ReplacementSpan[]) ((Spanned) charSequence).getSpans(i, i2, ReplacementSpan.class);
        for (ReplacementSpan replacementSpan : replacementSpanArr) {
            if (!(replacementSpan instanceof DynamicDrawableSpan)) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(Editable editable, KeyEvent keyEvent, boolean z) {
        rq6[] rq6VarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (rq6VarArr = (rq6[]) editable.getSpans(selectionStart, selectionEnd, rq6.class)) != null && rq6VarArr.length > 0) {
                for (rq6 rq6Var : rq6VarArr) {
                    int spanStart = editable.getSpanStart(rq6Var);
                    int spanEnd = editable.getSpanEnd(rq6Var);
                    if (z) {
                        if (spanStart == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart && selectionStart < spanEnd) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                    } else {
                        if (spanEnd == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart) {
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean m(CharSequence charSequence, int i, int i2) {
        if ((charSequence instanceof Spanned) && ((ReplacementSpan[]) ((Spanned) charSequence).getSpans(i, i2, ReplacementSpan.class)).length > 0) {
            return true;
        }
        while (i < i2) {
            int codePointAt = Character.codePointAt(charSequence, i);
            if ((codePointAt >= 126976 && codePointAt <= 129791) || ((codePointAt >= 9728 && codePointAt <= 10175) || ((codePointAt >= 11008 && codePointAt <= 11263) || ((codePointAt >= 917536 && codePointAt <= 917631) || codePointAt == 8205 || codePointAt == 65039 || codePointAt == 8419)))) {
                return true;
            }
            i += Character.charCount(codePointAt);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x003c, code lost:

        if (java.lang.Character.isHighSurrogate(r5) == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0075, code lost:

        if (java.lang.Character.isLowSurrogate(r5) == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0068, code lost:

        if (r11 != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0094, code lost:

        if (r10 != (-1)) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean t(wn1 wn1Var, Editable editable, int i, int i2, boolean z) {
        int min;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    int max = Math.max(i, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && max >= 0) {
                        loop0: while (true) {
                            boolean z2 = false;
                            while (true) {
                                if (max == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart >= 0) {
                                    char charAt = editable.charAt(selectionStart);
                                    if (z2) {
                                        break;
                                    }
                                    if (!Character.isSurrogate(charAt)) {
                                        max--;
                                    } else {
                                        if (Character.isHighSurrogate(charAt)) {
                                            break loop0;
                                        }
                                        z2 = true;
                                    }
                                } else if (!z2) {
                                    selectionStart = 0;
                                }
                            }
                            max--;
                        }
                    }
                    selectionStart = -1;
                    int max2 = Math.max(i2, 0);
                    min = editable.length();
                    if (selectionEnd >= 0 && min >= selectionEnd && max2 >= 0) {
                        loop2: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (max2 == 0) {
                                    min = selectionEnd;
                                    break loop2;
                                }
                                if (selectionEnd < min) {
                                    char charAt2 = editable.charAt(selectionEnd);
                                    if (z3) {
                                        break;
                                    }
                                    if (!Character.isSurrogate(charAt2)) {
                                        max2--;
                                        selectionEnd++;
                                    } else {
                                        if (Character.isLowSurrogate(charAt2)) {
                                            break loop2;
                                        }
                                        selectionEnd++;
                                        z3 = true;
                                    }
                                }
                            }
                            max2--;
                            selectionEnd++;
                        }
                    }
                    min = -1;
                    if (selectionStart != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i, 0);
                    min = Math.min(selectionEnd + i2, editable.length());
                }
                rq6[] rq6VarArr = (rq6[]) editable.getSpans(selectionStart, min, rq6.class);
                if (rq6VarArr != null && rq6VarArr.length > 0) {
                    for (rq6 rq6Var : rq6VarArr) {
                        int spanStart = editable.getSpanStart(rq6Var);
                        int spanEnd = editable.getSpanEnd(rq6Var);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    wn1Var.beginBatchEdit();
                    editable.delete(max3, min2);
                    wn1Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public final void A(k02 k02Var) {
        bx bxVar = (bx) this.c;
        j95 j95Var = (j95) this.b;
        int i = k02Var.b;
        if (i == 0) {
            bxVar.execute(new z42(j95Var, k02Var.a, (byte) 4));
        } else {
            bxVar.execute(new d80(j95Var, i));
        }
    }

    public final Task B(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.b;
        p7 p7Var = (p7) this.c;
        boolean z = sy8.a() && context.getApplicationInfo().targetSdkVersion >= 26;
        boolean z2 = (intent.getFlags() & 268435456) != 0;
        if (z && !z2) {
            return c(context, intent, z2);
        }
        byte b = 3;
        return Tasks.call(p7Var, new t81(context, intent, b)).continueWithTask(p7Var, new ec(context, intent, z2, b));
    }

    public final void C(sb1 sb1Var) {
        ((HashSet) this.b).add(sb1Var);
        if (((sb1) this.c) != null) {
            return;
        }
        this.c = sb1Var;
        er1 c = sb1Var.b.c();
        sb1Var.z = c;
        qb1 qb1Var = sb1Var.s;
        String str = et6.a;
        c.getClass();
        qb1Var.getClass();
        qb1Var.obtainMessage(1, new rb1(my2.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), c)).sendToTarget();
    }

    public final void D() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    public final void E(yh3 yh3Var, Handler handler) {
        di3 di3Var = (di3) this.b;
        synchronized (di3Var.d) {
            di3Var.l = yh3Var;
            di3Var.a.setCallback(yh3Var.b, handler);
            yh3Var.C(di3Var, handler);
        }
    }

    public final void F(boolean z) {
        ko1 ko1Var = (ko1) ((ni3) ((vg5) this.c).b).c;
        if (ko1Var.c != z) {
            if (ko1Var.b != null) {
                sn1 a = sn1.a();
                jo1 jo1Var = ko1Var.b;
                a.getClass();
                yy8.a(jo1Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(jo1Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            ko1Var.c = z;
            if (z) {
                ko1.a(ko1Var.a, sn1.a().b());
            }
        }
    }

    public final void G(ie3 ie3Var) {
        di3 di3Var = (di3) this.b;
        di3Var.i = ie3Var;
        MediaSession mediaSession = di3Var.a;
        Bundle bundle = ie3Var.a;
        MediaMetadata mediaMetadata = ie3Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) ie3.c.get(str);
                    if (num == null) {
                        num = -1;
                    }
                    int intValue = num.intValue();
                    if (intValue == 0) {
                        builder.putLong(str, bundle.getLong(str));
                    } else if (intValue == 1) {
                        builder.putText(str, bundle.getCharSequence(str));
                    } else if (intValue == 2) {
                        builder.putBitmap(str, (Bitmap) bundle.getParcelable(str));
                    } else if (intValue != 3) {
                        Object obj = bundle.get(str);
                        if (obj == null || (obj instanceof CharSequence)) {
                            builder.putText(str, (CharSequence) obj);
                        } else if (obj instanceof Long) {
                            builder.putLong(str, ((Long) obj).longValue());
                        }
                    } else {
                        builder.putRating(str, (Rating) bundle.getParcelable(str));
                    }
                }
            } catch (RuntimeException e2) {
                ak7.g("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            ie3Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void H(nx4 nx4Var) {
        RemoteCallbackList remoteCallbackList;
        di3 di3Var = (di3) this.b;
        di3Var.g = nx4Var;
        synchronized (di3Var.d) {
            int beginBroadcast = di3Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = di3Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((oh2) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(nx4Var);
                } catch (RemoteException | SecurityException e2) {
                    ak7.d("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = di3Var.a;
        PlaybackState playbackState = nx4Var.s;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(nx4Var.a, nx4Var.b, nx4Var.d, nx4Var.l);
            builder.setBufferedPosition(nx4Var.c);
            builder.setActions(nx4Var.e);
            builder.setErrorMessage(nx4Var.h);
            for (mx4 mx4Var : (List<mx4>) nx4Var.n) {
                mx4Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(mx4Var.a, mx4Var.b, mx4Var.c);
                builder2.setExtras(mx4Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(nx4Var.p);
            builder.setExtras(nx4Var.r);
            playbackState = builder.build();
            nx4Var.s = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    public final void I(n15 n15Var) {
        this.b = n15Var;
        if (n15Var.a() != null) {
            n15Var.a().getClass();
            String str = n15Var.a().d;
            if (str != null) {
                this.c = str;
            }
        }
    }

    public final void J(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long j = ((li3) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    ak7.d("MediaSessionCompat", x93.h(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        di3 di3Var = (di3) this.b;
        MediaSession mediaSession = di3Var.a;
        di3Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            li3 li3Var = (li3) obj2;
            MediaSession.QueueItem queueItem = li3Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(li3Var.a.a(), li3Var.b);
                li3Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final Drawable K(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.c) == null) {
                this.c = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = K(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
            layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
            layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
            layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
            layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
            layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
            layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
            layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
            layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
            layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
        }
        return layerDrawable2;
    }

    public final fm6 L(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 >= iArr.length) {
                ak7.c("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new wj1();
            }
            if (i == iArr[i2]) {
                return ((gj5[]) this.c)[i2];
            }
            i2++;
        }
    }

    public final void M() {
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.cancel();
            f2 = basePendingResult.isCanceled();
            if (f2) {
                set.remove(basePendingResult);
            }
        }
    }

    public final int N(int i) {
        synchronized (l) {
            int i2 = ((SparseIntArray) this.b).get(i, -1);
            if (i2 != -1) {
                return i2;
            }
            int i3 = n;
            n = i3 + 1;
            ((SparseIntArray) this.b).append(i, i3);
            ((SparseIntArray) this.c).append(i3, i);
            return i3;
        }
    }

    @Override // q81
    public final s81 createDataSource() {
        return new lb1((Context) this.b, ((ax1) this.c).createDataSource());
    }

    public final hw d() {
        if (((n15) this.b) != null) {
            return new hw(this);
        }
        f67.j("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    public final boolean g(int i) {
        return ((ny1) this.b).a.get(i);
    }

    @Override // xx
    public final hx2 i(he3 he3Var) {
        Uri uri;
        byte[] bArr;
        di diVar = (di) this.c;
        if (diVar != null && (((uri = (Uri) diVar.c) != null && uri.equals(he3Var.n)) || ((bArr = (byte[]) diVar.b) != null && Arrays.equals(bArr, he3Var.k)))) {
            hx2 hx2Var = (hx2) ((di) this.c).d;
            hx2Var.getClass();
            return hx2Var;
        }
        hx2 i = ((xx) this.b).i(he3Var);
        if (i == null) {
            return null;
        }
        this.c = new di(he3Var, i);
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    public final ArrayList k() {
        List arrayList;
        ArrayList arrayList2 = new ArrayList();
        vg5 vg5Var = (vg5) this.c;
        Context context = (Context) this.b;
        Class cls = (Class) vg5Var.b;
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) cls), ConnectionsManager.RequestFlagNeedQuickAck);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", cls + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new iy0((String) it.next(), (byte) 0));
        }
        return arrayList2;
    }

    @Override // xx
    public final hx2 l(byte[] bArr) {
        byte[] bArr2;
        di diVar = (di) this.c;
        if (diVar == null || (bArr2 = (byte[]) diVar.b) == null || !Arrays.equals(bArr2, bArr)) {
            hx2 l2 = ((xx) this.b).l(bArr);
            this.c = new di(bArr, l2);
            return l2;
        }
        hx2 hx2Var = (hx2) ((di) this.c).d;
        hx2Var.getClass();
        return hx2Var;
    }

    public final int n(CharSequence charSequence, int i, int i2) {
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        String str;
        int i8 = ((int[][]) this.b)[yz4.E(i)][i2];
        if (i8 > 0) {
            return i8;
        }
        int i9 = i2 + 1;
        boolean z2 = i9 >= charSequence.length();
        int[] iArr = {1, 2};
        int i10 = 0;
        int i11 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i12 = 5;
        for (int i13 = 1; i10 <= i13; i13 = 1) {
            if (e(charSequence, iArr[i10], i2)) {
                int i14 = iArr[i10];
                if (i != i14) {
                    z = z2;
                    if (i14 == i13) {
                        i5 = 4;
                        str = "A";
                    } else if (i14 == 2) {
                        i5 = 4;
                        str = "B";
                    } else if (i14 != 3) {
                        i5 = 4;
                        if (i14 != 4) {
                            throw null;
                        }
                        str = "NONE";
                    } else {
                        i5 = 4;
                        str = "C";
                    }
                    if (str.equals("A")) {
                        i7 = 1;
                    } else if (str.equals("B")) {
                        i7 = 2;
                    } else if (str.equals("C")) {
                        i7 = 3;
                    } else if (str.equals("SHIFT")) {
                        i7 = i5;
                    } else if (str.equals("NONE")) {
                        i7 = 5;
                    } else {
                        bq2.j("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
                        i7 = 0;
                    }
                    i6 = 2;
                } else {
                    z = z2;
                    i5 = 4;
                    i6 = 1;
                    i7 = 5;
                }
                if (!z) {
                    i6 += n(charSequence, iArr[i10], i9);
                }
                if (i6 < i11) {
                    i11 = i6;
                    i12 = i7;
                }
                if (i == iArr[(i10 + 1) % 2]) {
                    int n2 = !z ? n(charSequence, i, i9) + 2 : 2;
                    if (n2 < i11) {
                        i11 = n2;
                        i12 = i5;
                    }
                }
            } else {
                z = z2;
            }
            i10++;
            z2 = z;
        }
        if (e(charSequence, 3, i2)) {
            if (i != 3) {
                i4 = 3;
                i3 = 2;
            } else {
                i3 = 1;
                i4 = 5;
            }
            int i15 = i2 + (charSequence.charAt(i2) == 241 ? 1 : 2);
            if (i15 < charSequence.length()) {
                i3 += n(charSequence, 3, i15);
            }
            if (i3 < i11) {
                i11 = i3;
                i12 = i4;
            }
        }
        if (i11 == Integer.MAX_VALUE) {
            h12.e(charSequence.charAt(i2), "Bad character in input: ASCII value=");
            return 0;
        }
        ((int[][]) this.b)[yz4.E(i)][i2] = i11;
        ((int[][]) this.c)[yz4.E(i)][i2] = i12;
        return i11;
    }

    public final byte[] o(jq1 jq1Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(jq1Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(jq1Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(jq1Var.c);
            dataOutputStream.writeLong(jq1Var.d);
            dataOutputStream.write(jq1Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            le6.i(e2);
            return null;
        }
    }

    @Override // d90
    public final void onCancel() {
        ((Animator) this.b).end();
        if (l22.G(2)) {
            Log.v("FragmentManager", "Animator from operation " + ((nx5) this.c) + " has been canceled.");
        }
    }

    public final int p(int i) {
        int preceding;
        BreakIterator breakIterator = (BreakIterator) this.b;
        if (i <= 0) {
            return 0;
        }
        return i >= ((String) this.c).length() ? ((String) this.c).length() : (breakIterator.isBoundary(i) || (preceding = breakIterator.preceding(i)) == -1) ? i : preceding;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final g44 q(kq6 kq6Var) {
        String str;
        g44 j01Var;
        Type type = kq6Var.b;
        Class cls = kq6Var.a;
        HashMap hashMap = (HashMap) this.b;
        g44 g44Var = null;
        if (hashMap.get(type) != null) {
            be4.c();
            return null;
        }
        if (hashMap.get(cls) != null) {
            be4.c();
            return null;
        }
        g44 zd7Var = EnumSet.class.isAssignableFrom(cls) ? new g44() {
            @Override
            public Object J() {
                if (type instanceof ParameterizedType) {
                    Type enumType = ((ParameterizedType) type).getActualTypeArguments()[0];
                    if (enumType instanceof Class) {
                        return EnumSet.noneOf((Class) enumType);
                    }
                }
                bw0.g(type, "Invalid EnumSet type: ");
                return null;
            }
        } : cls == EnumMap.class ? (g44) new vg5((Object) type, (byte) 11) : null;
        if (zd7Var != null) {
            return zd7Var;
        }
        vz8.a((ArrayList) this.c);
        byte b = 8;
        if (!Modifier.isAbstract(cls.getModifiers())) {
            try {
                Constructor declaredConstructor = cls.getDeclaredConstructor(null);
                wz8 wz8Var = ka5.a;
                try {
                    declaredConstructor.setAccessible(true);
                    str = null;
                } catch (Exception e2) {
                    str = "Failed making constructor '" + ka5.b(declaredConstructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e2.getMessage() + ka5.e(e2);
                }
                j01Var = str != null ? new j01(str, (byte) 0) : (g44) new j53(declaredConstructor, b);
            } catch (NoSuchMethodException unused) {
            }
            if (j01Var == null) {
                return j01Var;
            }
            if (Collection.class.isAssignableFrom(cls)) {
                byte b2 = 14;
                g44Var = SortedSet.class.isAssignableFrom(cls) ? new dc9(b2) : Set.class.isAssignableFrom(cls) ? new kf9(b2) : Queue.class.isAssignableFrom(cls) ? new do9() : new cp9(b2);
            } else if (Map.class.isAssignableFrom(cls)) {
                byte b3 = 15;
                g44Var = ConcurrentNavigableMap.class.isAssignableFrom(cls) ? new su0(b3) : ConcurrentMap.class.isAssignableFrom(cls) ? new ke2(b3) : SortedMap.class.isAssignableFrom(cls) ? (g44) new wv3(b3) : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(new kq6(((ParameterizedType) type).getActualTypeArguments()[0]).a)) ? new b99(b3) : new wf8(b3);
            }
            if (g44Var != null) {
                return g44Var;
            }
            String f2 = f(cls);
            return f2 != null ? new i01(f2) : new w72(cls, b);
        }
        j01Var = null;
        if (j01Var == null) {
        }
    }

    public final xs1 r(Object... objArr) {
        Constructor a;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        a = ((wa1) this.b).a();
                    } catch (Exception e2) {
                        throw new RuntimeException("Error instantiating extension", e2);
                    }
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.c).set(true);
                }
            }
            a = null;
        }
        if (a == null) {
            return null;
        }
        try {
            return (xs1) a.newInstance(objArr);
        } catch (Exception e3) {
            cn1.g("Unexpected error creating extractor", e3);
            return null;
        }
    }

    public final KeyListener s(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        if (keyListener instanceof zn1) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new zn1(keyListener);
    }

    public final String toString() {
        switch (this.a) {
            case 10:
                try {
                    rx rxVar = (rx) this.c;
                    if (rxVar == null) {
                        rxVar = ((di) this.b).y();
                        this.c = rxVar;
                    }
                    return rxVar.toString();
                } catch (s14 unused) {
                    return "";
                }
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return ((HashMap) this.b).toString();
            default:
                return super.toString();
        }
    }

    public final boolean u(CharSequence charSequence, int i, int i2, ao1 ao1Var) {
        if (ao1Var.c == 0) {
            dc1 dc1Var = (dc1) this.c;
            wu3 b = ao1Var.b();
            int a = b.a(8);
            if (a != 0) {
                b.b.getShort(a + b.a);
            }
            dc1Var.getClass();
            ThreadLocal threadLocal = dc1.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = dc1Var.a;
            String sb2 = sb.toString();
            int i3 = mq4.a;
            ao1Var.c = textPaint.hasGlyph(sb2) ? (byte) 2 : (byte) 1;
        }
        return ao1Var.c == 2;
    }

    public void v(AttributeSet attributeSet, int i) {
        switch (this.a) {
            case 1:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
                pw3 o = pw3.o(absSeekBar.getContext(), attributeSet, d, i);
                Drawable i2 = o.i(0);
                if (i2 != null) {
                    if (i2 instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) i2;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i3 = 0; i3 < numberOfFrames; i3++) {
                            Drawable K = K(animationDrawable.getFrame(i3), true);
                            K.setLevel(10000);
                            animationDrawable2.addFrame(K, animationDrawable.getDuration(i3));
                        }
                        animationDrawable2.setLevel(10000);
                        i2 = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(i2);
                }
                Drawable i4 = o.i(1);
                if (i4 != null) {
                    absSeekBar.setProgressDrawable(K(i4, false));
                }
                o.t();
                return;
            default:
                TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, w75.i, i, 0);
                try {
                    boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
                    obtainStyledAttributes.recycle();
                    F(z);
                    return;
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public final wn1 w(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        vg5 vg5Var = (vg5) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            ni3 ni3Var = (ni3) vg5Var.b;
            if (!(inputConnection instanceof wn1)) {
                inputConnection = new wn1((EditText) ni3Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (wn1) inputConnection2;
    }

    public final void x(v5 v5Var) {
        ir5 ir5Var = (ir5) this.b;
        ((ActionMode.Callback) ir5Var.b).onDestroyActionMode(ir5Var.o(v5Var));
        xf xfVar = (xf) this.c;
        if (xfVar.w != null) {
            xfVar.f.getDecorView().removeCallbacks(xfVar.x);
        }
        if (xfVar.v != null) {
            kx6 kx6Var = xfVar.y;
            if (kx6Var != null) {
                kx6Var.b();
            }
            kx6 a = mw6.a(xfVar.v);
            a.a(0.0f);
            xfVar.y = a;
            a.d(new of(this, (byte) 2));
        }
        xfVar.t = null;
        ViewGroup viewGroup = xfVar.F;
        WeakHashMap weakHashMap = mw6.a;
        cw6.c(viewGroup);
        xfVar.y();
    }

    public final boolean y(v5 v5Var, zl3 zl3Var) {
        ViewGroup viewGroup = ((xf) this.c).F;
        WeakHashMap weakHashMap = mw6.a;
        cw6.c(viewGroup);
        ir5 ir5Var = (ir5) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) ir5Var.b;
        hb6 o = ir5Var.o(v5Var);
        nv5 nv5Var = (nv5) ir5Var.e;
        Menu menu = (Menu) nv5Var.get(zl3Var);
        if (menu == null) {
            menu = new xm3((Context) ir5Var.c, zl3Var);
            nv5Var.put(zl3Var, menu);
        }
        return callback.onPrepareActionMode(o, menu);
    }

    public final void z(Exception exc, boolean z) {
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        sj2 q = sj2.q(hashSet);
        hashSet.clear();
        qj2 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            sb1 sb1Var = (sb1) listIterator.next();
            sb1Var.getClass();
            sb1Var.k(z ? 1 : 3, exc);
        }
    }

    public /* synthetic */ ni3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ ni3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public ni3(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                this.b = BreakIterator.getCharacterInstance();
                this.c = "";
                break;
            case 23:
                this.b = new HashSet();
                break;
            case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(t90.AUDIO_CONTENT_BUFFER_SIZE);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                break;
            default:
                this.b = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.c = new xb7(this);
                break;
        }
    }

    public ni3(EditText editText, byte b) {
        this.a = b;
        switch (b) {
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                this.b = editText;
                ko1 ko1Var = new ko1(editText);
                this.c = ko1Var;
                editText.addTextChangedListener(ko1Var);
                if (vn1.b == null) {
                    synchronized (vn1.a) {
                        if (vn1.b == null) {
                            vn1 vn1Var = new vn1();
                            try {
                                vn1.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, vn1.class.getClassLoader());
                            } catch (Throwable unused) {
                            }
                            vn1.b = vn1Var;
                        }
                    }
                }
                editText.setEditableFactory(vn1.b);
                return;
            default:
                this.b = editText;
                this.c = new vg5(editText);
                return;
        }
    }

    public ni3(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 22:
                ax1 ax1Var = new ax1((byte) 3);
                this.b = context.getApplicationContext();
                this.c = ax1Var;
                break;
            default:
                this.b = context;
                this.c = new p7((byte) 1);
                break;
        }
    }

    public ni3(q81 q81Var) {
        this.a = (byte) 21;
        k50 k50Var = new k50((byte) 0);
        k50Var.c = new do9();
        this.c = k50Var;
        this.b = q81Var;
    }

    public ni3(ny1 ny1Var, SparseArray sparseArray) {
        this.a = (byte) 5;
        this.b = ny1Var;
        SparseBooleanArray sparseBooleanArray = ny1Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = ny1Var.a(i);
            wc wcVar = (wc) sparseArray.get(a);
            wcVar.getClass();
            sparseArray2.append(a, wcVar);
        }
        this.c = sparseArray2;
    }

    public ni3(ir5 ir5Var, b99 b99Var, dc1 dc1Var) {
        this.a = (byte) 28;
        this.b = ir5Var;
        this.c = dc1Var;
    }

    public ni3(se1 se1Var) {
        this.a = (byte) 26;
        this.c = se1Var;
    }

    public /* synthetic */ ni3(byte b, boolean z) {
        this.a = b;
    }

    public ni3(wa1 wa1Var) {
        this.a = (byte) 24;
        this.b = wa1Var;
        this.c = new AtomicBoolean(false);
    }

    public ni3(xf xfVar, ir5 ir5Var) {
        this.a = (byte) 6;
        this.c = xfVar;
        this.b = ir5Var;
    }
}

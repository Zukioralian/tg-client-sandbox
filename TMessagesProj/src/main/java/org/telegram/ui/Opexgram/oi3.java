package org.telegram.ui.Opexgram;
import android.support.v4.media.session.MediaSessionCompat;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat.QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

public final class oi3 {
    public static int d;
    public final bi3 a;
    public final pr1 b;
    public final ArrayList c = new ArrayList();

    public oi3(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        bi3 bi3Var;
        ComponentName componentName2 = null;
        if (context == null) {
            bq2.j("context must not be null");
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            bq2.j("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = gc6.b;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (queryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else if (queryBroadcastReceivers.size() > 1) {
                Log.w("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            }
            componentName = componentName2;
            if (componentName == null) {
                Log.w("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? ConnectionsManager.FileTypeVideo : 0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            bi3Var = new hi3(context, str);
            this.a = bi3Var;
        } else if (i2 >= 28) {
            bi3Var = new fi3(context, str);
            this.a = bi3Var;
        } else {
            bi3Var = new bi3(context, str);
            this.a = bi3Var;
        }
        bi3 bi3Var2 = bi3Var;
        c(new vh3(), new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()));
        bi3Var.a.setMediaButtonReceiver(pendingIntent);
        this.b = new pr1(context, bi3Var2.c);
        if (d == 0) {
            d = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    public static void a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(oi3.class.getClassLoader());
        }
    }

    public static Bundle i(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        a(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public final void b(boolean z) {
        this.a.a.setActive(z);
        Iterator it = this.c.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            be4.c();
        }
    }

    public final void c(zh3 zh3Var, Handler handler) {
        bi3 bi3Var = this.a;
        if (zh3Var == null) {
            bi3Var.e(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        bi3Var.e(zh3Var, handler);
    }

    public final void d(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        bi3 bi3Var = this.a;
        bi3Var.h = mediaMetadataCompat;
        MediaSession mediaSession = bi3Var.a;
        if (mediaMetadataCompat == null) {
            mediaMetadata = null;
        } else {
            if (mediaMetadataCompat.b == null) {
                Parcel obtain = Parcel.obtain();
                mediaMetadataCompat.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat.b = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(obtain);
                obtain.recycle();
            }
            mediaMetadata = mediaMetadataCompat.b;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getPredecessors()" because "to" is null
            at jadx.core.dex.visitors.blocks.BlockSplitter.connect(BlockSplitter.java:158)
            at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectSplittersAndHandlers(BlockExceptionHandler.java:480)
            at jadx.core.dex.visitors.blocks.BlockExceptionHandler.wrapBlocksWithTryCatch(BlockExceptionHandler.java:381)
            at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:90)
            at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:61)
            at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:372)
            at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    public final void e(PlaybackStateCompat playbackStateCompat) {
        bi3 bi3Var = this.a;
        bi3Var.f = playbackStateCompat;
        synchronized (bi3Var.d) {
            int beginBroadcast = bi3Var.e.beginBroadcast() - 1;
            while (beginBroadcast >= 0) {
                try { if (false) OpexgramThrow.declare(RemoteException.class);
                    ((ph2) bi3Var.e.getBroadcastItem(beginBroadcast)).m(playbackStateCompat);
                } catch (RemoteException e2) {
                }
                beginBroadcast--;
            }
            bi3Var.e.finishBroadcast();
        }
        MediaSession mediaSession = bi3Var.a;
        PlaybackState playbackState = playbackStateCompat.s;
        if (playbackState == null) {
            PlaybackState.Builder builder = kx4.d();
            kx4.x(builder, playbackStateCompat.a, playbackStateCompat.b, playbackStateCompat.d, playbackStateCompat.l);
            kx4.u(builder, playbackStateCompat.c);
            kx4.s(builder, playbackStateCompat.e);
            kx4.v(builder, playbackStateCompat.h);
            ArrayList arrayList = playbackStateCompat.n;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                PlaybackStateCompat.CustomAction customAction = (PlaybackStateCompat.CustomAction) arrayList.get(i);
                PlaybackState.CustomAction customAction2 = customAction.e;
                if (customAction2 == null) {
                    PlaybackState.CustomAction.Builder builder2 = kx4.e(customAction.a, customAction.b, customAction.c);
                    kx4.w(builder2, customAction.d);
                    customAction2 = kx4.b(builder2);
                }
                kx4.a(builder, customAction2);
            }
            kx4.t(builder, playbackStateCompat.p);
            lx4.b(builder, playbackStateCompat.r);
            playbackState = kx4.c(builder);
            playbackStateCompat.s = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    public final void f(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                MediaSessionCompat.QueueItem mediaSessionCompat$QueueItem = (MediaSessionCompat.QueueItem) obj;
                if (mediaSessionCompat$QueueItem == null) {
                    bq2.j("queue shouldn't have null items");
                    return;
                }
                long j = mediaSessionCompat$QueueItem.b;
                if (hashSet.contains(Long.valueOf(j))) {
                    Log.e("MediaSessionCompat", x93.h(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        bi3 bi3Var = this.a;
        MediaSession mediaSession = bi3Var.a;
        bi3Var.g = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            MediaSessionCompat.QueueItem mediaSessionCompat$QueueItem2 = (MediaSessionCompat.QueueItem) obj2;
            MediaSession.QueueItem queueItem = mediaSessionCompat$QueueItem2.c;
            if (queueItem == null) {
                queueItem = ki3.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getPredecessors()" because "to" is null
            at jadx.core.dex.visitors.blocks.BlockSplitter.connect(BlockSplitter.java:158)
            at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectSplittersAndHandlers(BlockExceptionHandler.java:480)
            at jadx.core.dex.visitors.blocks.BlockExceptionHandler.wrapBlocksWithTryCatch(BlockExceptionHandler.java:381)
            at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:90)
            at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:61)
            at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:372)
            at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    public final void g(int i) {
        bi3 bi3Var = this.a;
        if (bi3Var.i != i) {
            bi3Var.i = (byte) i;
            synchronized (bi3Var.d) {
                int beginBroadcast = bi3Var.e.beginBroadcast() - 1;
                while (beginBroadcast >= 0) {
                    try { if (false) OpexgramThrow.declare(RemoteException.class);
                        ((ph2) bi3Var.e.getBroadcastItem(beginBroadcast)).onRepeatModeChanged(i);
                    } catch (RemoteException e2) {
                    }
                    beginBroadcast--;
                }
                bi3Var.e.finishBroadcast();
            }
        }
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getPredecessors()" because "to" is null
            at jadx.core.dex.visitors.blocks.BlockSplitter.connect(BlockSplitter.java:158)
            at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectSplittersAndHandlers(BlockExceptionHandler.java:480)
            at jadx.core.dex.visitors.blocks.BlockExceptionHandler.wrapBlocksWithTryCatch(BlockExceptionHandler.java:381)
            at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:90)
            at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:61)
            at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:372)
            at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    public final void h(int i) {
        bi3 bi3Var = this.a;
        if (bi3Var.j != i) {
            bi3Var.j = i;
            synchronized (bi3Var.d) {
                int beginBroadcast = bi3Var.e.beginBroadcast() - 1;
                while (beginBroadcast >= 0) {
                    try { if (false) OpexgramThrow.declare(RemoteException.class);
                        ((ph2) bi3Var.e.getBroadcastItem(beginBroadcast)).h(i);
                    } catch (RemoteException e2) {
                    }
                    beginBroadcast--;
                }
                bi3Var.e.finishBroadcast();
            }
        }
    }
}

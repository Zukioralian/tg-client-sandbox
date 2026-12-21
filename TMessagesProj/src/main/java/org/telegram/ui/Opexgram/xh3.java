package org.telegram.ui.Opexgram;
import android.support.v4.media.session.MediaSessionCompat.Token;
import android.content.Intent;
import android.media.Rating;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat.QueueItem;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.ParcelImpl;
import java.util.ArrayList;

public final class xh3 extends MediaSession.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xh3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(String str, Bundle bundle, ResultReceiver resultReceiver) {
        ju6 ju6Var;
        bi3 a = a();
        if (a == null) {
            return;
        }
        oi3.a(bundle);
        d(a);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                Bundle bundle2 = new Bundle();
                MediaSessionCompat.Token mediaSessionCompat$Token = a.c;
                th2 a2 = mediaSessionCompat$Token.a();
                bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", a2 == null ? null : a2.asBinder());
                synchronized (mediaSessionCompat$Token.a) {
                    try {
                        ju6Var = mediaSessionCompat$Token.d;
                    } finally {
                    }
                }
                if (ju6Var != null) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putParcelable("a", new ParcelImpl(ju6Var));
                    bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                }
                resultReceiver.send(0, bundle2);
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                ((zh3) this.b).onAddQueueItem((MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"));
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                ((zh3) this.b).onAddQueueItem((MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                ((zh3) this.b).onRemoveQueueItem((MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"));
            } else if (!str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                ((zh3) this.b).onCommand(str, bundle, resultReceiver);
            } else if (a.g != null) {
                int i = bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                MediaSessionCompat.QueueItem mediaSessionCompat$QueueItem = (i < 0 || i >= a.g.size()) ? null : (MediaSessionCompat.QueueItem) a.g.get(i);
                if (mediaSessionCompat$QueueItem != null) {
                    ((zh3) this.b).onRemoveQueueItem(mediaSessionCompat$QueueItem.a);
                }
            }
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        a.a(null);
    }

    public static void d(bi3 bi3Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = bi3Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                Log.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        bi3Var.a(new rj3(str, -1, -1));
    }

    public static void e(di3 di3Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = di3Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                ak7.d("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        di3Var.d(new qj3(str, -1, -1));
    }

    public final bi3 a() {
        bi3 bi3Var;
        synchronized (((zh3) this.b).mLock) {
            bi3Var = (bi3) ((zh3) this.b).mSessionImpl.get();
        }
        if (bi3Var == null || ((zh3) this.b) != bi3Var.d()) {
            return null;
        }
        return bi3Var;
    }

    public final di3 b() {
        di3 di3Var;
        synchronized (((yh3) this.b).a) {
            di3Var = (di3) ((yh3) this.b).d.get();
        }
        if (di3Var == null || ((yh3) this.b) != di3Var.b()) {
            return null;
        }
        return di3Var;
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        ju6 ju6Var;
        switch (this.a) {
            case 0:
                c(str, bundle, resultReceiver);
                return;
            default:
                di3 b = b();
                if (b != null) {
                    Bundle o = et6.o(bundle);
                    e(b);
                    try {
                        if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                            if (resultReceiver != null) {
                                Bundle bundle2 = new Bundle();
                                mi3 mi3Var = b.c;
                                sh2 a = mi3Var.a();
                                bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", a == null ? null : a.asBinder());
                                synchronized (mi3Var.a) {
                                    try {
                                        ju6Var = mi3Var.d;
                                    } finally {
                                    }
                                }
                                if (ju6Var != null) {
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putParcelable("a", new ParcelImpl(ju6Var));
                                    bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                                }
                                resultReceiver.send(0, bundle2);
                            }
                        } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                            if (o != null) {
                                ((yh3) this.b).b((hd3) et8.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), hd3.CREATOR));
                            }
                        } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                            if (o != null) {
                                ((yh3) this.b).c((hd3) et8.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), hd3.CREATOR), o.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                            }
                        } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                            if (o != null) {
                                ((yh3) this.b).q((hd3) et8.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), hd3.CREATOR));
                            }
                        } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                            ArrayList arrayList = b.h;
                            if (arrayList != null && o != null) {
                                int i = o.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                                li3 li3Var = (i < 0 || i >= arrayList.size()) ? null : (li3) arrayList.get(i);
                                if (li3Var != null) {
                                    ((yh3) this.b).q(li3Var.a);
                                }
                            }
                        } else {
                            ((yh3) this.b).d(str, o, resultReceiver);
                        }
                    } catch (BadParcelableException unused) {
                        ak7.c("MediaSessionCompat", "Could not unparcel the extra data.");
                    }
                    b.d(null);
                    return;
                }
                return;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCustomAction(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zh3 zh3Var = (zh3) obj;
                bi3 a = a();
                if (a != null) {
                    oi3.a(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            Uri uri = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                            Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                            oi3.a(bundle2);
                            zh3Var.onPlayFromUri(uri, bundle2);
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            zh3Var.onPrepare();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                            Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                            oi3.a(bundle3);
                            zh3Var.onPrepareFromMediaId(string, bundle3);
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                            Bundle bundle4 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                            oi3.a(bundle4);
                            zh3Var.onPrepareFromSearch(string2, bundle4);
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            Uri uri2 = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                            Bundle bundle5 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                            oi3.a(bundle5);
                            zh3Var.onPrepareFromUri(uri2, bundle5);
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            zh3Var.onSetCaptioningEnabled(bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED"));
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            zh3Var.onSetRepeatMode(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            zh3Var.onSetShuffleMode(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            RatingCompat ratingCompat = (RatingCompat) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING");
                            Bundle bundle6 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                            oi3.a(bundle6);
                            zh3Var.onSetRating(ratingCompat, bundle6);
                        } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            zh3Var.onSetPlaybackSpeed(bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                        } else {
                            zh3Var.onCustomAction(str, bundle);
                        }
                    } catch (BadParcelableException unused) {
                        Log.e("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    a.a(null);
                    break;
                }
                break;
            default:
                yh3 yh3Var = (yh3) obj;
                di3 b2 = b();
                if (b2 != null) {
                    Bundle o = et6.o(bundle);
                    e(b2);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            if (o != null) {
                                yh3Var.l((Uri) o.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), et6.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            yh3Var.m();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            if (o != null) {
                                yh3Var.n(o.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), et6.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            if (o != null) {
                                yh3Var.o(o.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), et6.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            if (o != null) {
                                yh3Var.p((Uri) o.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), et6.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            if (o != null) {
                                o.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            if (o != null) {
                                yh3Var.w(o.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            if (o != null) {
                                yh3Var.x(o.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            if (o != null) {
                                h85 h85Var = (h85) et8.a(o.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), h85.CREATOR);
                                et6.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                                yh3Var.v(h85Var);
                            }
                        } else if (!str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            yh3Var.e(str, o);
                        } else if (o != null) {
                            yh3Var.t(o.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                        }
                    } catch (BadParcelableException unused2) {
                        ak7.c("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    b2.d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onFastForward() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi3 a = a();
                if (a != null) {
                    d(a);
                    ((zh3) obj).onFastForward();
                    a.a(null);
                    break;
                }
                break;
            default:
                di3 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((yh3) obj).f();
                    b2.d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final boolean onMediaButtonEvent(Intent intent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi3 a = a();
                if (a != null) {
                    d(a);
                    boolean onMediaButtonEvent = ((zh3) obj).onMediaButtonEvent(intent);
                    a.a(null);
                    if (onMediaButtonEvent || super.onMediaButtonEvent(intent)) {
                    }
                }
                break;
            default:
                di3 b2 = b();
                if (b2 != null) {
                    e(b2);
                    boolean g = ((yh3) obj).g(intent);
                    b2.d(null);
                    if (g || super.onMediaButtonEvent(intent)) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPause() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi3 a = a();
                if (a != null) {
                    d(a);
                    ((zh3) obj).onPause();
                    a.a(null);
                    break;
                }
                break;
            default:
                di3 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((yh3) obj).h();
                    b2.d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlay() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi3 a = a();
                if (a != null) {
                    d(a);
                    ((zh3) obj).onPlay();
                    a.a(null);
                    break;
                }
                break;
            default:
                di3 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((yh3) obj).i();
                    b2.d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromMediaId(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi3 a = a();
                if (a != null) {
                    oi3.a(bundle);
                    d(a);
                    ((zh3) obj).lambda$onPlayFromMediaId$1(str, bundle);
                    a.a(null);
                    break;
                }
                break;
            default:
                di3 b2 = b();
                if (b2 != null) {
                    Bundle o = et6.o(bundle);
                    e(b2);
                    ((yh3) obj).j(str, o);
                    b2.d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromSearch(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi3 a = a();
                if (a != null) {
                    oi3.a(bundle);
                    d(a);
                    ((zh3) obj).onPlayFromSearch(str, bundle);
                    a.a(null);
                    break;
                }
                break;
            default:
                di3 b2 = b();
                if (b2 != null) {
                    Bundle o = et6.o(bundle);
                    e(b2);
                    ((yh3) obj).k(str, o);
                    b2.d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromUri(Uri uri, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi3 a = a();
                if (a != null) {
                    oi3.a(bundle);
                    d(a);
                    ((zh3) obj).onPlayFromUri(uri, bundle);
                    a.a(null);
                    break;
                }
                break;
            default:
                di3 b2 = b();
                if (b2 != null) {
                    Bundle o = et6.o(bundle);
                    e(b2);
                    ((yh3) obj).l(uri, o);
                    b2.d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepare() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi3 a = a();
                if (a != null) {
                    d(a);
                    ((zh3) obj).onPrepare();
                    a.a(null);
                    break;
                }
                break;
            default:
                di3 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((yh3) obj).m();
                    b2.d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromMediaId(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi3 a = a();
                if (a != null) {
                    oi3.a(bundle);
                    d(a);
                    ((zh3) obj).onPrepareFromMediaId(str, bundle);
                    a.a(null);
                    break;
                }
                break;
            default:
                di3 b2 = b();
                if (b2 != null) {
                    Bundle o = et6.o(bundle);
                    e(b2);
                    ((yh3) obj).n(str, o);
                    b2.d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromSearch(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi3 a = a();
                if (a != null) {
                    oi3.a(bundle);
                    d(a);
                    ((zh3) obj).onPrepareFromSearch(str, bundle);
                    a.a(null);
                    break;
                }
                break;
            default:
                di3 b2 = b();
                if (b2 != null) {
                    Bundle o = et6.o(bundle);
                    e(b2);
                    ((yh3) obj).o(str, o);
                    b2.d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromUri(Uri uri, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi3 a = a();
                if (a != null) {
                    oi3.a(bundle);
                    d(a);
                    ((zh3) obj).onPrepareFromUri(uri, bundle);
                    a.a(null);
                    break;
                }
                break;
            default:
                di3 b2 = b();
                if (b2 != null) {
                    Bundle o = et6.o(bundle);
                    e(b2);
                    ((yh3) obj).p(uri, o);
                    b2.d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onRewind() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi3 a = a();
                if (a != null) {
                    d(a);
                    ((zh3) obj).onRewind();
                    a.a(null);
                    break;
                }
                break;
            default:
                di3 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((yh3) obj).r();
                    b2.d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSeekTo(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi3 a = a();
                if (a != null) {
                    d(a);
                    ((zh3) obj).onSeekTo(j);
                    a.a(null);
                    break;
                }
                break;
            default:
                di3 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((yh3) obj).s(j);
                    b2.d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSetPlaybackSpeed(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi3 a = a();
                if (a != null) {
                    d(a);
                    ((zh3) obj).onSetPlaybackSpeed(f);
                    a.a(null);
                    break;
                }
                break;
            default:
                di3 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((yh3) obj).t(f);
                    b2.d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSetRating(Rating rating) {
        RatingCompat ratingCompat;
        float f;
        h85 h85Var;
        h85 h85Var2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi3 a = a();
                if (a != null) {
                    d(a);
                    zh3 zh3Var = (zh3) obj;
                    if (rating != null) {
                        int b2 = g85.b(rating);
                        if (g85.e(rating)) {
                            switch (b2) {
                                case 1:
                                    ratingCompat = new RatingCompat(1, g85.d(rating) ? 1.0f : 0.0f);
                                    ratingCompat.getClass();
                                    break;
                                case 2:
                                    ratingCompat = new RatingCompat(2, g85.f(rating) ? 1.0f : 0.0f);
                                    ratingCompat.getClass();
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    float c = g85.c(rating);
                                    if (b2 == 3) {
                                        f = 3.0f;
                                    } else if (b2 == 4) {
                                        f = 4.0f;
                                    } else if (b2 != 5) {
                                        Log.e("Rating", "Invalid rating style (" + b2 + ") for a star rating");
                                        ratingCompat = null;
                                        ratingCompat.getClass();
                                        break;
                                    } else {
                                        f = 5.0f;
                                    }
                                    if (c < 0.0f || c > f) {
                                        Log.e("Rating", "Trying to set out of range star-based rating");
                                        ratingCompat = null;
                                        ratingCompat.getClass();
                                    } else {
                                        ratingCompat = new RatingCompat(b2, c);
                                        ratingCompat.getClass();
                                    }
                                    break;
                                case 6:
                                    float a2 = g85.a(rating);
                                    if (a2 < 0.0f || a2 > 100.0f) {
                                        Log.e("Rating", "Invalid percentage-based rating value");
                                        ratingCompat = null;
                                        ratingCompat.getClass();
                                        break;
                                    } else {
                                        ratingCompat = new RatingCompat(6, a2);
                                        ratingCompat.getClass();
                                    }
                                    break;
                            }
                            zh3Var.onSetRating(ratingCompat);
                            a.a(null);
                            break;
                        } else {
                            switch (b2) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                    ratingCompat = new RatingCompat(b2, -1.0f);
                                    break;
                                default:
                                    ratingCompat = null;
                                    break;
                            }
                            ratingCompat.getClass();
                            zh3Var.onSetRating(ratingCompat);
                            a.a(null);
                        }
                    }
                    ratingCompat = null;
                    zh3Var.onSetRating(ratingCompat);
                    a.a(null);
                }
                break;
            default:
                di3 b3 = b();
                if (b3 != null) {
                    e(b3);
                    yh3 yh3Var = (yh3) obj;
                    if (rating != null) {
                        int ratingStyle = rating.getRatingStyle();
                        if (!rating.isRated()) {
                            switch (ratingStyle) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                    h85Var = new h85(ratingStyle, -1.0f);
                                    break;
                                default:
                                    h85Var = null;
                                    break;
                            }
                        } else {
                            switch (ratingStyle) {
                                case 1:
                                    h85Var2 = new h85(1, rating.hasHeart() ? 1.0f : 0.0f);
                                    h85Var = h85Var2;
                                    break;
                                case 2:
                                    h85Var2 = new h85(2, rating.isThumbUp() ? 1.0f : 0.0f);
                                    h85Var = h85Var2;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    h85Var = h85.d(rating.getStarRating(), ratingStyle);
                                    break;
                                case 6:
                                    h85Var = h85.c(rating.getPercentRating());
                                    break;
                            }
                            yh3Var.u(h85Var);
                            b3.d(null);
                            break;
                        }
                        h85Var.getClass();
                        h85Var.c = rating;
                        yh3Var.u(h85Var);
                        b3.d(null);
                    }
                    h85Var = null;
                    yh3Var.u(h85Var);
                    b3.d(null);
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToNext() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi3 a = a();
                if (a != null) {
                    d(a);
                    ((zh3) obj).onSkipToNext();
                    a.a(null);
                    break;
                }
                break;
            default:
                di3 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((yh3) obj).y();
                    b2.d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToPrevious() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi3 a = a();
                if (a != null) {
                    d(a);
                    ((zh3) obj).onSkipToPrevious();
                    a.a(null);
                    break;
                }
                break;
            default:
                di3 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((yh3) obj).z();
                    b2.d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToQueueItem(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi3 a = a();
                if (a != null) {
                    d(a);
                    ((zh3) obj).onSkipToQueueItem(j);
                    a.a(null);
                    break;
                }
                break;
            default:
                di3 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((yh3) obj).A(j);
                    b2.d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onStop() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bi3 a = a();
                if (a != null) {
                    d(a);
                    ((zh3) obj).onStop();
                    a.a(null);
                    break;
                }
                break;
            default:
                di3 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((yh3) obj).B();
                    b2.d(null);
                    break;
                }
                break;
        }
    }
}

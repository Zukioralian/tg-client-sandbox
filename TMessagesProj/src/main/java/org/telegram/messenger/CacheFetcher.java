package org.telegram.messenger;

import android.content.SharedPreferences;
import android.os.Looper;
import android.util.Pair;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Opexgram.b9;
import org.telegram.messenger.CacheFetcher;
import org.telegram.messenger.Utilities;

public abstract class CacheFetcher<Args, R> {

    protected void getRemote(int currentAccount, Args arguments, long hash, Utilities.Callback4<Boolean, R, Long, Boolean> onResult) {
        // Implement this function
    }

    // Not specifying getLocal and setLocal would mean that data is cached only in RAM
    protected void getLocal(int currentAccount, Args arguments, Utilities.Callback2<Long, R> onResult) {
        // Implement this function
        onResult.run(0L, null);
    }

    protected void setLocal(int currentAccount, Args arguments, R data, long hash) {
        // Implement this function
    }

    public CacheFetcher() {
        this(4 * 60 * 1000);
    }

    public CacheFetcher(int timeout) {
        requestRemotelyTimeout = timeout;
    }

    protected boolean useCache(Args arguments) {
        return true;
    }

    protected boolean emitLocal(Args arguments) {
        return false;
    }

    protected boolean saveLastTimeRequested() {
        return false;
    }

    protected long getSavedLastTimeRequested(int hashCode) { return 0; }

    protected void setSavedLastTimeRequested(int hashCode, long time) {}

    private final long requestRemotelyTimeout;

    private HashMap<Pair<Integer, Args>, R> cachedResults;
    private HashMap<Pair<Integer, Args>, ArrayList<Utilities.Callback<R>>> loadingCallbacks;
    private HashMap<Pair<Integer, Args>, Long> lastRequestedRemotely;

    public void fetch(int currentAccount, Args arguments, Utilities.Callback<R> onResult) {
        final Pair<Integer, Args> key = new Pair<>(currentAccount, arguments);

        if (isLoading(key)) {
            saveCallback(key, onResult);
            return;
        }

        R cached = getCachedResult(key);
        if (cached != null && !shouldRequest(key)) {
            if (onResult != null) {
                onResult.run(cached);
            }
            return;
        }

        saveCallback(key, onResult);
        getLocal(currentAccount, arguments, (hash, data) -> {
            if (shouldRequest(key)) {
                if (data != null && emitLocal(arguments)) {
                    cacheResult(key, data);
                    callCallbacks(key, data, false);
                }
                getRemote(currentAccount, arguments, hash, (notModified, remoteData, newHash, requestSuccess) -> {
                    if (requestSuccess) {
                        saveLastRequested(key);
                    }
                    if (notModified) {
                        cacheResult(key, data);
                        callCallbacks(key, data, true);
                    } else {
                        if (remoteData != null) {
                            setLocal(currentAccount, arguments, remoteData, newHash);
                            cacheResult(key, remoteData);
                        }
                        callCallbacks(key, remoteData, true);
                    }
                });
            } else {
                cacheResult(key, data);
                callCallbacks(key, data, true);
            }
        });
    }

    private R getCachedResult(Pair<Integer, Args> key) {
        if (cachedResults == null) {
            return null;
        }
        return cachedResults.get(key);
    }

    private void cacheResult(Pair<Integer, Args> key, R result) {
        if (!useCache(key.second)) {
            return;
        }
        if (cachedResults == null) {
            cachedResults = new HashMap<>();
        }
        cachedResults.put(key, result);
    }

    private void saveLastRequested(Pair<Integer, Args> key) {
        if (lastRequestedRemotely == null) {
            lastRequestedRemotely = new HashMap<>();
        }
        final long now = System.currentTimeMillis();
        lastRequestedRemotely.put(key, now);
        if (saveLastTimeRequested()) {
            setSavedLastTimeRequested(key.hashCode(), now);
        }
    }

    private boolean shouldRequest(Pair<Integer, Args> key) {
        Long lastRequested = lastRequestedRemotely != null ? lastRequestedRemotely.get(key) : null;
        if (saveLastTimeRequested() && lastRequested == null) {
            lastRequested = getSavedLastTimeRequested(key.hashCode());
        }
        return lastRequested == null || System.currentTimeMillis() - lastRequested >= requestRemotelyTimeout;
    }

    public void forceRequest(int currentAccount, Args args) {
        if (lastRequestedRemotely == null) {
            return;
        }
        Pair<Integer, Args> key = new Pair<>(currentAccount, args);
        lastRequestedRemotely.remove(key);
        if (saveLastTimeRequested()) {
            setSavedLastTimeRequested(key.hashCode(), 0);
        }
    }

    private boolean isLoading(Pair<Integer, Args> key) {
        return loadingCallbacks != null && loadingCallbacks.get(key) != null;
    }

    private void saveCallback(Pair<Integer, Args> key, Utilities.Callback<R> callback) {
        if (callback == null) {
            return;
        }
        AndroidUtilities.runOnUIThread(() -> {
            if (loadingCallbacks == null) {
                loadingCallbacks = new HashMap<>();
            }
            ArrayList<Utilities.Callback<R>> callbacks = loadingCallbacks.get(key);
            if (callbacks == null) {
                loadingCallbacks.put(key, callbacks = new ArrayList<>());
            }
            callbacks.add(callback);
        });
    }

    private void callCallbacks(Pair<Integer, Args> key, R result, boolean remove) {
        AndroidUtilities.runOnUIThread(() -> {
            if (loadingCallbacks == null) {
                return;
            }

            final ArrayList<Utilities.Callback<R>> callbacks = loadingCallbacks.get(key);
            if (callbacks == null) {
                return;
            }
            for (Utilities.Callback<R> callback: callbacks) {
                callback.run(result);
            }
            if (remove) {
                callbacks.clear();
            }

            if (remove) {
                loadingCallbacks.remove(key);
            }
        });
    }


        public /* synthetic */ void lambda$callCallbacks$3(Pair pair, R r, boolean z) {
        ArrayList<Utilities.Callback<R>> arrayList;
        HashMap<Pair<Integer, Args>, ArrayList<Utilities.Callback<R>>> hashMap = this.loadingCallbacks;
        if (hashMap == null || (arrayList = hashMap.get(pair)) == null) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Utilities.Callback<R> callback = arrayList.get(i);
            i++;
            callback.run(r);
        }
        if (z) {
            arrayList.clear();
            this.loadingCallbacks.remove(pair);
        }
    }


public static void b(org.telegram.messenger.CacheFetcher p0, android.util.Pair p1, java.lang.Object p2, int p3, java.lang.Long p4, java.lang.Object p5) {
        p0.lambda$fetch$1(p1, p2, p3, p4, p5);
    }


    public /* synthetic */ void lambda$fetch$1(final Pair pair, final Args obj, final int i, Long l, final R obj2) {
        if (!shouldRequest(pair)) {
            cacheResult(pair, obj2);
            callCallbacks(pair, obj2, true);
            return;
        }
        if (obj2 != null && emitLocal(obj)) {
            cacheResult(pair, obj2);
            callCallbacks(pair, obj2, false);
        }
        getRemote(i, obj, l.longValue(), new Utilities.Callback4() { // from class: i70
            @Override // org.telegram.messenger.Utilities.Callback4
            public final void run(Object obj3, Object obj4, Object obj5, Object obj6) {
                CacheFetcher.this.lambda$fetch$0(pair, obj2, i, obj, (Boolean) obj3, (R) obj4, (Long) obj5, (Boolean) obj6);
            }
        });
    }


    public /* synthetic */ void lambda$fetch$0(Pair pair, R obj, int i, Args obj2, Boolean bool, R obj3, Long l, Boolean bool2) {
        CacheFetcher<Args, R> cacheFetcher;
        R r;
        if (bool2.booleanValue()) {
            saveLastRequested(pair);
        }
        if (bool.booleanValue()) {
            cacheResult(pair, obj);
            callCallbacks(pair, obj, true);
            return;
        }
        if (obj3 != null) {
            cacheFetcher = this;
            r = obj3;
            cacheFetcher.setLocal(i, obj2, r, l.longValue());
            cacheFetcher.cacheResult(pair, r);
        } else {
            cacheFetcher = this;
            r = obj3;
        }
        cacheFetcher.callCallbacks(pair, r, true);
    }


public static void d(org.telegram.messenger.CacheFetcher p0, android.util.Pair p1, org.telegram.messenger.Utilities.Callback p2) {
        p0.lambda$saveCallback$2(p1, p2);
    }


    public /* synthetic */ void lambda$saveCallback$2(Pair pair, Utilities.Callback callback) {
        HashMap<Pair<Integer, Args>, ArrayList<Utilities.Callback<R>>> hashMap = this.loadingCallbacks;
        if (hashMap == null) {
            hashMap = new HashMap<>();
            this.loadingCallbacks = hashMap;
        }
        ArrayList<Utilities.Callback<R>> arrayList = hashMap.get(pair);
        if (arrayList == null) {
            HashMap<Pair<Integer, Args>, ArrayList<Utilities.Callback<R>>> hashMap2 = this.loadingCallbacks;
            arrayList = new ArrayList<>();
            hashMap2.put(pair, arrayList);
        }
        arrayList.add(callback);
    }
}
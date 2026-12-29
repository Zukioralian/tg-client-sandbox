package org.telegram.messenger;

import android.util.Pair;

import java.util.ArrayList;
import java.util.HashMap;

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
        getLocal(currentAccount, arguments, (hash, data) -> onLocalResult(key, arguments, currentAccount, hash, data));
    }

    public static <Args, R> void b(CacheFetcher<Args, R> fetcher, Pair<Integer, Args> key, Args arguments, int currentAccount, Long hash, R data) {
        fetcher.onLocalResult(key, arguments, currentAccount, hash, data);
    }

    private void onLocalResult(Pair<Integer, Args> key, Args arguments, int currentAccount, Long hash, R data) {
        if (!shouldRequest(key)) {
            cacheResult(key, data);
            callCallbacks(key, data, true);
            return;
        }
        if (data != null && emitLocal(arguments)) {
            cacheResult(key, data);
            callCallbacks(key, data, false);
        }
        getRemote(currentAccount, arguments, hash, (notModified, remoteData, newHash, requestSuccess) ->
                onRemoteResult(key, data, currentAccount, arguments, notModified, remoteData, newHash, requestSuccess));
    }

    public static <Args, R> void c(CacheFetcher<Args, R> fetcher, Pair<Integer, Args> key, R data, int currentAccount, Args arguments,
                                 Boolean notModified, R remoteData, Long newHash, Boolean requestSuccess) {
        fetcher.onRemoteResult(key, data, currentAccount, arguments, notModified, remoteData, newHash, requestSuccess);
    }

    private void onRemoteResult(Pair<Integer, Args> key, R data, int currentAccount, Args arguments,
                                Boolean notModified, R remoteData, Long newHash, Boolean requestSuccess) {
        if (requestSuccess) {
            saveLastRequested(key);
        }
        if (notModified) {
            cacheResult(key, data);
            callCallbacks(key, data, true);
            return;
        }
        if (remoteData != null) {
            setLocal(currentAccount, arguments, remoteData, newHash);
            cacheResult(key, remoteData);
        }
        callCallbacks(key, remoteData, true);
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
        AndroidUtilities.runOnUIThread(() -> addCallback(key, callback));
    }

    public static <Args, R> void d(CacheFetcher<Args, R> fetcher, Pair<Integer, Args> key, Utilities.Callback<R> callback) {
        fetcher.addCallback(key, callback);
    }

    private void addCallback(Pair<Integer, Args> key, Utilities.Callback<R> callback) {
        if (loadingCallbacks == null) {
            loadingCallbacks = new HashMap<>();
        }
        ArrayList<Utilities.Callback<R>> callbacks = loadingCallbacks.get(key);
        if (callbacks == null) {
            callbacks = new ArrayList<>();
            loadingCallbacks.put(key, callbacks);
        }
        callbacks.add(callback);
    }

    private void callCallbacks(Pair<Integer, Args> key, R result, boolean remove) {
        AndroidUtilities.runOnUIThread(() -> dispatchCallbacks(key, result, remove));
    }

    public static <Args, R> void a(CacheFetcher<Args, R> fetcher, Pair<Integer, Args> key, R result, boolean remove) {
        fetcher.dispatchCallbacks(key, result, remove);
    }

    private void dispatchCallbacks(Pair<Integer, Args> key, R result, boolean remove) {
        if (loadingCallbacks == null) {
            return;
        }
        final ArrayList<Utilities.Callback<R>> callbacks = loadingCallbacks.get(key);
        if (callbacks == null) {
            return;
        }
        final int size = callbacks.size();
        for (int i = 0; i < size; i++) {
            callbacks.get(i).run(result);
        }
        if (remove) {
            callbacks.clear();
            loadingCallbacks.remove(key);
        }
    }
}
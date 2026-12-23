package org.telegram.ui.Opexgram;

import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.SignInConnectionListener;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.TimeUnit;

final class GoogleApiClientBridge extends GoogleApiClient {
    private final kb7 owner;

    GoogleApiClientBridge(kb7 owner) {
        this.owner = owner;
    }

    @Override
    public Looper getLooper() {
        return this.owner.b.g;
    }

    @Override
    public void connect() {
        this.owner.a();
    }

    @Override
    public void disconnect() {
        this.owner.b();
    }

    @Override
    public boolean maybeSignIn(SignInConnectionListener listener) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void maybeSignOut() {
        this.owner.e();
    }

    @Override
    public ConnectionResult blockingConnect() {
        throw new AbstractMethodError();
    }

    @Override
    public ConnectionResult blockingConnect(long timeout, TimeUnit unit) {
        throw new AbstractMethodError();
    }

    @Override
    public ConnectionResult getConnectionResult(Api<?> api) {
        throw new AbstractMethodError();
    }

    @Override
    public PendingResult<Status> clearDefaultAccountAndReconnect() {
        throw new AbstractMethodError();
    }

    @Override
    public void dump(String prefix, FileDescriptor descriptor, PrintWriter writer, String[] args) {
        throw new AbstractMethodError();
    }

    @Override
    public void reconnect() {
        throw new AbstractMethodError();
    }

    @Override
    public void registerConnectionCallbacks(ConnectionCallbacks listener) {
        throw new AbstractMethodError();
    }

    @Override
    public void registerConnectionFailedListener(OnConnectionFailedListener listener) {
        throw new AbstractMethodError();
    }

    @Override
    public void stopAutoManage(FragmentActivity activity) {
        throw new AbstractMethodError();
    }

    @Override
    public void unregisterConnectionCallbacks(ConnectionCallbacks listener) {
        throw new AbstractMethodError();
    }

    @Override
    public void unregisterConnectionFailedListener(OnConnectionFailedListener listener) {
        throw new AbstractMethodError();
    }

    @Override
    public boolean hasConnectedApi(Api<?> api) {
        throw new AbstractMethodError();
    }

    @Override
    public boolean isConnected() {
        throw new AbstractMethodError();
    }

    @Override
    public boolean isConnecting() {
        throw new AbstractMethodError();
    }

    @Override
    public boolean isConnectionCallbacksRegistered(ConnectionCallbacks listener) {
        throw new AbstractMethodError();
    }

    @Override
    public boolean isConnectionFailedListenerRegistered(OnConnectionFailedListener listener) {
        throw new AbstractMethodError();
    }
}

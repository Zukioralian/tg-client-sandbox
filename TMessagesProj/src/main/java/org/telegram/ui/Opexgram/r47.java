package org.telegram.ui.Opexgram;
import java.util.List;
import java.util.Map;

public abstract class r47 {
    public abstract void onConnectError(q47 q47Var, t47 t47Var);

    public abstract void onConnected(q47 q47Var, Map map);

    public abstract void onDisconnected(q47 q47Var, w47 w47Var, w47 w47Var2, boolean z);

    public abstract void onError(q47 q47Var, t47 t47Var);

    public abstract void onTextMessage(q47 q47Var, String str);

    public void handleCallbackError(q47 q47Var, Throwable th) {
    }

    public void onBinaryFrame(q47 q47Var, w47 w47Var) {
    }

    public void onBinaryMessage(q47 q47Var, byte[] bArr) {
    }

    public void onCloseFrame(q47 q47Var, w47 w47Var) {
    }

    public void onContinuationFrame(q47 q47Var, w47 w47Var) {
    }

    public void onFrame(q47 q47Var, w47 w47Var) {
    }

    public void onFrameSent(q47 q47Var, w47 w47Var) {
    }

    public void onFrameUnsent(q47 q47Var, w47 w47Var) {
    }

    public void onPingFrame(q47 q47Var, w47 w47Var) {
    }

    public void onPongFrame(q47 q47Var, w47 w47Var) {
    }

    public void onSendingFrame(q47 q47Var, w47 w47Var) {
    }

    public void onStateChanged(q47 q47Var, z47 z47Var) {
    }

    public void onTextFrame(q47 q47Var, w47 w47Var) {
    }

    public void onUnexpectedError(q47 q47Var, t47 t47Var) {
    }

    public void onFrameError(q47 q47Var, t47 t47Var, w47 w47Var) {
    }

    public void onMessageDecompressionError(q47 q47Var, t47 t47Var, byte[] bArr) {
    }

    public void onMessageError(q47 q47Var, t47 t47Var, List<w47> list) {
    }

    public void onSendError(q47 q47Var, t47 t47Var, w47 w47Var) {
    }

    public void onSendingHandshake(q47 q47Var, String str, List<String[]> list) {
    }

    public void onTextMessageError(q47 q47Var, t47 t47Var, byte[] bArr) {
    }

    public void onThreadCreated(q47 q47Var, uf6 uf6Var, Thread thread) {
    }

    public void onThreadStarted(q47 q47Var, uf6 uf6Var, Thread thread) {
    }

    public void onThreadStopping(q47 q47Var, uf6 uf6Var, Thread thread) {
    }
}

package org.webrtc;

/** Package bridge for cleanup callbacks implemented by package-private EGL classes. */
public final class EglConnectionCleanup {
    private EglConnectionCleanup() {
    }

    public static void releaseEgl10(EglBase.EglConnection connection) {
        ((EglBase10Impl.EglConnection) connection).cleanup();
    }

    public static void releaseEgl14(EglBase.EglConnection connection) {
        ((EglBase14Impl.EglConnection) connection).cleanup();
    }
}

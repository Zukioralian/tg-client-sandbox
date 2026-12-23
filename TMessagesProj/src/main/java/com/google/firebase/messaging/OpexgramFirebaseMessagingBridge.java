package com.google.firebase.messaging;

import android.content.Context;
import java.io.IOException;

public final class OpexgramFirebaseMessagingBridge {
    private OpexgramFirebaseMessagingBridge() {
    }

    public static Context getApplicationContext(FirebaseMessaging messaging) {
        return messaging.getApplicationContext();
    }

    public static void enqueue(FirebaseMessaging messaging, Runnable task, long delaySeconds) {
        messaging.enqueueTaskWithDelaySeconds(task, delaySeconds);
    }

    public static boolean isGmsCorePresent(FirebaseMessaging messaging) {
        return messaging.isGmsCorePresent();
    }

    public static void setSyncScheduledOrRunning(FirebaseMessaging messaging, boolean value) {
        messaging.setSyncScheduledOrRunning(value);
    }

    public static void syncWithDelaySeconds(FirebaseMessaging messaging, long delaySeconds) {
        messaging.syncWithDelaySecondsInternal(delaySeconds);
    }

    public static String blockingGetToken(FirebaseMessaging messaging) throws IOException {
        return messaging.blockingGetToken();
    }
}

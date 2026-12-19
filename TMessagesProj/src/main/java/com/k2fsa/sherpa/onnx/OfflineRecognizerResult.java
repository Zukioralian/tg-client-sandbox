package com.k2fsa.sherpa.onnx;

public class OfflineRecognizerResult {
    private final float[] durations;
    private final String emotion;
    private final String event;
    private final String lang;
    private final String text;
    private final float[] timestamps;
    private final String[] tokens;

    public OfflineRecognizerResult(String str, String[] strArr, float[] fArr, String str2, String str3, String str4, float[] fArr2) {
        this.text = str;
        this.tokens = strArr;
        this.timestamps = fArr;
        this.lang = str2;
        this.emotion = str3;
        this.event = str4;
        this.durations = fArr2;
    }

    public float[] getDurations() {
        return this.durations;
    }

    public String getEmotion() {
        return this.emotion;
    }

    public String getEvent() {
        return this.event;
    }

    public String getLang() {
        return this.lang;
    }

    public String getText() {
        return this.text;
    }

    public float[] getTimestamps() {
        return this.timestamps;
    }

    public String[] getTokens() {
        return this.tokens;
    }
}

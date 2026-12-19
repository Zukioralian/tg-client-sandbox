package com.k2fsa.sherpa.onnx;

public class OfflineWhisperModelConfig {
    private final String decoder;
    private final boolean enableSegmentTimestamps;
    private final boolean enableTokenTimestamps;
    private final String encoder;
    private final String language;
    private final int tailPaddings;
    private final String task;

    public static class Builder {
        private String encoder = "";
        private String decoder = "";
        private String language = "en";
        private String task = "transcribe";
        private int tailPaddings = 1000;
        private boolean enableTokenTimestamps = false;
        private boolean enableSegmentTimestamps = false;

        public OfflineWhisperModelConfig build() {
            return new OfflineWhisperModelConfig(this, 0);
        }

        public Builder setDecoder(String str) {
            this.decoder = str;
            return this;
        }

        public Builder setEnableSegmentTimestamps(boolean z) {
            this.enableSegmentTimestamps = z;
            return this;
        }

        public Builder setEnableTokenTimestamps(boolean z) {
            this.enableTokenTimestamps = z;
            return this;
        }

        public Builder setEncoder(String str) {
            this.encoder = str;
            return this;
        }

        public Builder setLanguage(String str) {
            this.language = str;
            return this;
        }

        public Builder setTailPaddings(int i) {
            this.tailPaddings = i;
            return this;
        }

        public Builder setTask(String str) {
            this.task = str;
            return this;
        }
    }

    private OfflineWhisperModelConfig(Builder builder) {
        this.encoder = builder.encoder;
        this.decoder = builder.decoder;
        this.language = builder.language;
        this.task = builder.task;
        this.tailPaddings = builder.tailPaddings;
        this.enableTokenTimestamps = builder.enableTokenTimestamps;
        this.enableSegmentTimestamps = builder.enableSegmentTimestamps;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getDecoder() {
        return this.decoder;
    }

    public boolean getEnableSegmentTimestamps() {
        return this.enableSegmentTimestamps;
    }

    public boolean getEnableTokenTimestamps() {
        return this.enableTokenTimestamps;
    }

    public String getEncoder() {
        return this.encoder;
    }

    public String getLanguage() {
        return this.language;
    }

    public int getTailPaddings() {
        return this.tailPaddings;
    }

    public String getTask() {
        return this.task;
    }

    public /* synthetic */ OfflineWhisperModelConfig(Builder builder, int i) {
        this(builder);
    }
}

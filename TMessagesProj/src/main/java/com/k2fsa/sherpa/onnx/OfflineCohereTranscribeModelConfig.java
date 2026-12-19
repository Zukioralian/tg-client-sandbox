package com.k2fsa.sherpa.onnx;

public class OfflineCohereTranscribeModelConfig {
    private final String decoder;
    private final String encoder;
    private final String language;
    private final boolean useItn;
    private final boolean usePunct;

    public static class Builder {
        private String encoder = "";
        private String decoder = "";
        private String language = "";
        private boolean usePunct = true;
        private boolean useItn = true;

        public OfflineCohereTranscribeModelConfig build() {
            return new OfflineCohereTranscribeModelConfig(this, 0);
        }

        public Builder setDecoder(String str) {
            this.decoder = str;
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

        public Builder setUseItn(boolean z) {
            this.useItn = z;
            return this;
        }

        public Builder setUsePunct(boolean z) {
            this.usePunct = z;
            return this;
        }
    }

    private OfflineCohereTranscribeModelConfig(Builder builder) {
        this.encoder = builder.encoder;
        this.decoder = builder.decoder;
        this.language = builder.language;
        this.usePunct = builder.usePunct;
        this.useItn = builder.useItn;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getDecoder() {
        return this.decoder;
    }

    public String getEncoder() {
        return this.encoder;
    }

    public String getLanguage() {
        return this.language;
    }

    public boolean isUseItn() {
        return this.useItn;
    }

    public boolean isUsePunct() {
        return this.usePunct;
    }

    public /* synthetic */ OfflineCohereTranscribeModelConfig(Builder builder, int i) {
        this(builder);
    }
}

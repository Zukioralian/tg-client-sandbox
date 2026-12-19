package com.k2fsa.sherpa.onnx;

public class OfflineFireRedAsrModelConfig {
    private final String decoder;
    private final String encoder;

    public static class Builder {
        private String encoder = "";
        private String decoder = "";

        public OfflineFireRedAsrModelConfig build() {
            return new OfflineFireRedAsrModelConfig(this, 0);
        }

        public Builder setDecoder(String str) {
            this.decoder = str;
            return this;
        }

        public Builder setEncoder(String str) {
            this.encoder = str;
            return this;
        }
    }

    private OfflineFireRedAsrModelConfig(Builder builder) {
        this.encoder = builder.encoder;
        this.decoder = builder.decoder;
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

    public /* synthetic */ OfflineFireRedAsrModelConfig(Builder builder, int i) {
        this(builder);
    }
}

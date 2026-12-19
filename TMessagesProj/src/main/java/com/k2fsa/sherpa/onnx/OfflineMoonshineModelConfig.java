package com.k2fsa.sherpa.onnx;

public class OfflineMoonshineModelConfig {
    private final String cachedDecoder;
    private final String encoder;
    private final String mergedDecoder;
    private final String preprocessor;
    private final String uncachedDecoder;

    public static class Builder {
        private String preprocessor = "";
        private String encoder = "";
        private String uncachedDecoder = "";
        private String cachedDecoder = "";
        private String mergedDecoder = "";

        public OfflineMoonshineModelConfig build() {
            return new OfflineMoonshineModelConfig(this, 0);
        }

        public Builder setCachedDecoder(String str) {
            this.cachedDecoder = str;
            return this;
        }

        public Builder setEncoder(String str) {
            this.encoder = str;
            return this;
        }

        public Builder setMergedDecoder(String str) {
            this.mergedDecoder = str;
            return this;
        }

        public Builder setPreprocessor(String str) {
            this.preprocessor = str;
            return this;
        }

        public Builder setUncachedDecoder(String str) {
            this.uncachedDecoder = str;
            return this;
        }
    }

    private OfflineMoonshineModelConfig(Builder builder) {
        this.preprocessor = builder.preprocessor;
        this.encoder = builder.encoder;
        this.uncachedDecoder = builder.uncachedDecoder;
        this.cachedDecoder = builder.cachedDecoder;
        this.mergedDecoder = builder.mergedDecoder;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getCachedDecoder() {
        return this.cachedDecoder;
    }

    public String getEncoder() {
        return this.encoder;
    }

    public String getMergedDecoder() {
        return this.mergedDecoder;
    }

    public String getPreprocessor() {
        return this.preprocessor;
    }

    public String getUncachedDecoder() {
        return this.uncachedDecoder;
    }

    public /* synthetic */ OfflineMoonshineModelConfig(Builder builder, int i) {
        this(builder);
    }
}

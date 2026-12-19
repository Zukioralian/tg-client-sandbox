package com.k2fsa.sherpa.onnx;


public class OfflineQwen3AsrModelConfig {
    private final String convFrontend;
    private final String decoder;
    private final String encoder;
    private final String hotwords;
    private final int maxNewTokens;
    private final int maxTotalLen;
    private final int seed;
    private final float temperature;
    private final String tokenizer;
    private final float topP;

    public static class Builder {
        private String convFrontend = "";
        private String encoder = "";
        private String decoder = "";
        private String tokenizer = "";
        private String hotwords = "";
        private int maxTotalLen = 512;
        private int maxNewTokens = 128;
        private float temperature = 1.0E-6f;
        private float topP = 0.8f;
        private int seed = 42;

        public OfflineQwen3AsrModelConfig build() {
            return new OfflineQwen3AsrModelConfig(this, 0);
        }

        public Builder setConvFrontend(String str) {
            this.convFrontend = str;
            return this;
        }

        public Builder setDecoder(String str) {
            this.decoder = str;
            return this;
        }

        public Builder setEncoder(String str) {
            this.encoder = str;
            return this;
        }

        public Builder setHotwords(String str) {
            this.hotwords = str;
            return this;
        }

        public Builder setMaxNewTokens(int i) {
            this.maxNewTokens = i;
            return this;
        }

        public Builder setMaxTotalLen(int i) {
            this.maxTotalLen = i;
            return this;
        }

        public Builder setSeed(int i) {
            this.seed = i;
            return this;
        }

        public Builder setTemperature(float f) {
            this.temperature = f;
            return this;
        }

        public Builder setTokenizer(String str) {
            this.tokenizer = str;
            return this;
        }

        public Builder setTopP(float f) {
            this.topP = f;
            return this;
        }
    }

    private OfflineQwen3AsrModelConfig(Builder builder) {
        this.convFrontend = builder.convFrontend;
        this.encoder = builder.encoder;
        this.decoder = builder.decoder;
        this.tokenizer = builder.tokenizer;
        this.hotwords = builder.hotwords;
        this.maxTotalLen = builder.maxTotalLen;
        this.maxNewTokens = builder.maxNewTokens;
        this.temperature = builder.temperature;
        this.topP = builder.topP;
        this.seed = builder.seed;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getConvFrontend() {
        return this.convFrontend;
    }

    public String getDecoder() {
        return this.decoder;
    }

    public String getEncoder() {
        return this.encoder;
    }

    public String getHotwords() {
        return this.hotwords;
    }

    public int getMaxNewTokens() {
        return this.maxNewTokens;
    }

    public int getMaxTotalLen() {
        return this.maxTotalLen;
    }

    public int getSeed() {
        return this.seed;
    }

    public float getTemperature() {
        return this.temperature;
    }

    public String getTokenizer() {
        return this.tokenizer;
    }

    public float getTopP() {
        return this.topP;
    }

    public /* synthetic */ OfflineQwen3AsrModelConfig(Builder builder, int i) {
        this(builder);
    }
}

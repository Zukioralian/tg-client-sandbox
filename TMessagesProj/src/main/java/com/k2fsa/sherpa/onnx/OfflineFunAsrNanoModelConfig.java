package com.k2fsa.sherpa.onnx;


public class OfflineFunAsrNanoModelConfig {
    private final String embedding;
    private final String encoderAdaptor;
    private final String hotwords;
    private final boolean itn;
    private final String language;
    private final String llm;
    private final int maxNewTokens;
    private final int seed;
    private final String systemPrompt;
    private final float temperature;
    private final String tokenizer;
    private final float topP;
    private final String userPrompt;

    public static class Builder {
        private String encoderAdaptor = "";
        private String llm = "";
        private String embedding = "";
        private String tokenizer = "";
        private String systemPrompt = "You are a helpful assistant.";
        private String userPrompt = "语音转写：";
        private int maxNewTokens = 512;
        private float temperature = 1.0E-6f;
        private float topP = 0.8f;
        private int seed = 42;
        private String language = "";
        private boolean itn = true;
        private String hotwords = "";

        public OfflineFunAsrNanoModelConfig build() {
            return new OfflineFunAsrNanoModelConfig(this, 0);
        }

        public Builder setEmbedding(String str) {
            this.embedding = str;
            return this;
        }

        public Builder setEncoderAdaptor(String str) {
            this.encoderAdaptor = str;
            return this;
        }

        public Builder setHotwords(String str) {
            this.hotwords = str;
            return this;
        }

        public Builder setItn(boolean z) {
            this.itn = z;
            return this;
        }

        public Builder setLLM(String str) {
            this.llm = str;
            return this;
        }

        public Builder setLanguage(String str) {
            this.language = str;
            return this;
        }

        public Builder setMaxNewTokens(int i) {
            this.maxNewTokens = i;
            return this;
        }

        public Builder setSeed(int i) {
            this.seed = i;
            return this;
        }

        public Builder setSystemPrompt(String str) {
            this.systemPrompt = str;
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

        public Builder setUserPrompt(String str) {
            this.userPrompt = str;
            return this;
        }
    }

    private OfflineFunAsrNanoModelConfig(Builder builder) {
        this.encoderAdaptor = builder.encoderAdaptor;
        this.llm = builder.llm;
        this.embedding = builder.embedding;
        this.tokenizer = builder.tokenizer;
        this.systemPrompt = builder.systemPrompt;
        this.userPrompt = builder.userPrompt;
        this.maxNewTokens = builder.maxNewTokens;
        this.temperature = builder.temperature;
        this.topP = builder.topP;
        this.seed = builder.seed;
        this.language = builder.language;
        this.itn = builder.itn;
        this.hotwords = builder.hotwords;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getEmbedding() {
        return this.embedding;
    }

    public String getEncoderAdaptor() {
        return this.encoderAdaptor;
    }

    public String getHotwords() {
        return this.hotwords;
    }

    public boolean getItn() {
        return this.itn;
    }

    public String getLLM() {
        return this.llm;
    }

    public String getLanguage() {
        return this.language;
    }

    public int getMaxNewTokens() {
        return this.maxNewTokens;
    }

    public int getSeed() {
        return this.seed;
    }

    public String getSystemPrompt() {
        return this.systemPrompt;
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

    public String getUserPrompt() {
        return this.userPrompt;
    }

    public /* synthetic */ OfflineFunAsrNanoModelConfig(Builder builder, int i) {
        this(builder);
    }
}

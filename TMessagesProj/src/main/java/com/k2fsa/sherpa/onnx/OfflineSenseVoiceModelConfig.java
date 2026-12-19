package com.k2fsa.sherpa.onnx;

public class OfflineSenseVoiceModelConfig {
    private final String language;
    private final String model;
    private final QnnConfig qnnConfig;
    private final boolean useInverseTextNormalization;

    public static class Builder {
        private String model = "";
        private String language = "";
        private boolean useInverseTextNormalization = true;
        private QnnConfig qnnConfig = QnnConfig.builder().build();

        public OfflineSenseVoiceModelConfig build() {
            return new OfflineSenseVoiceModelConfig(this, 0);
        }

        public Builder setInverseTextNormalization(boolean z) {
            this.useInverseTextNormalization = z;
            return this;
        }

        public Builder setLanguage(String str) {
            this.language = str;
            return this;
        }

        public Builder setModel(String str) {
            this.model = str;
            return this;
        }

        public Builder setQnnConfig(QnnConfig qnnConfig) {
            this.qnnConfig = qnnConfig;
            return this;
        }
    }

    private OfflineSenseVoiceModelConfig(Builder builder) {
        this.model = builder.model;
        this.language = builder.language;
        this.useInverseTextNormalization = builder.useInverseTextNormalization;
        this.qnnConfig = builder.qnnConfig;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getLanguage() {
        return this.language;
    }

    public String getModel() {
        return this.model;
    }

    public QnnConfig getQnnConfig() {
        return this.qnnConfig;
    }

    public boolean getUseInverseTextNormalization() {
        return this.useInverseTextNormalization;
    }

    public /* synthetic */ OfflineSenseVoiceModelConfig(Builder builder, int i) {
        this(builder);
    }
}

package com.k2fsa.sherpa.onnx;

public class OfflineParaformerModelConfig {
    private final String model;
    private final QnnConfig qnnConfig;

    public static class Builder {
        private String model = "";
        private QnnConfig qnnConfig = QnnConfig.builder().build();

        public OfflineParaformerModelConfig build() {
            return new OfflineParaformerModelConfig(this, 0);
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

    private OfflineParaformerModelConfig(Builder builder) {
        this.model = builder.model;
        this.qnnConfig = builder.qnnConfig;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getModel() {
        return this.model;
    }

    public QnnConfig getQnnConfig() {
        return this.qnnConfig;
    }

    public /* synthetic */ OfflineParaformerModelConfig(Builder builder, int i) {
        this(builder);
    }
}

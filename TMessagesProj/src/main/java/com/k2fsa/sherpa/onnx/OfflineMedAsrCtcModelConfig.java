package com.k2fsa.sherpa.onnx;

public class OfflineMedAsrCtcModelConfig {
    private final String model;

    public static class Builder {
        private String model = "";

        public OfflineMedAsrCtcModelConfig build() {
            return new OfflineMedAsrCtcModelConfig(this, 0);
        }

        public Builder setModel(String str) {
            this.model = str;
            return this;
        }
    }

    private OfflineMedAsrCtcModelConfig(Builder builder) {
        this.model = builder.model;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getModel() {
        return this.model;
    }

    public /* synthetic */ OfflineMedAsrCtcModelConfig(Builder builder, int i) {
        this(builder);
    }
}

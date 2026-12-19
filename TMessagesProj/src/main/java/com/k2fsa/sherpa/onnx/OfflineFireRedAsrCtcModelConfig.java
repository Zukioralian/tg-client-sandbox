package com.k2fsa.sherpa.onnx;

public class OfflineFireRedAsrCtcModelConfig {
    private final String model;

    public static class Builder {
        private String model = "";

        public OfflineFireRedAsrCtcModelConfig build() {
            return new OfflineFireRedAsrCtcModelConfig(this, 0);
        }

        public Builder setModel(String str) {
            this.model = str;
            return this;
        }
    }

    private OfflineFireRedAsrCtcModelConfig(Builder builder) {
        this.model = builder.model;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getModel() {
        return this.model;
    }

    public /* synthetic */ OfflineFireRedAsrCtcModelConfig(Builder builder, int i) {
        this(builder);
    }
}

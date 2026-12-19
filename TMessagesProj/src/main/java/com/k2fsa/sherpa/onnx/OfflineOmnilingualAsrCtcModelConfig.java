package com.k2fsa.sherpa.onnx;

public class OfflineOmnilingualAsrCtcModelConfig {
    private final String model;

    public static class Builder {
        private String model = "";

        public OfflineOmnilingualAsrCtcModelConfig build() {
            return new OfflineOmnilingualAsrCtcModelConfig(this, 0);
        }

        public Builder setModel(String str) {
            this.model = str;
            return this;
        }
    }

    private OfflineOmnilingualAsrCtcModelConfig(Builder builder) {
        this.model = builder.model;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getModel() {
        return this.model;
    }

    public /* synthetic */ OfflineOmnilingualAsrCtcModelConfig(Builder builder, int i) {
        this(builder);
    }
}

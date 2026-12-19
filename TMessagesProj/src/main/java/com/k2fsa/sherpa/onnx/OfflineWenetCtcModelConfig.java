package com.k2fsa.sherpa.onnx;

public class OfflineWenetCtcModelConfig {
    private final String model;

    public static class Builder {
        private String model = "";

        public OfflineWenetCtcModelConfig build() {
            return new OfflineWenetCtcModelConfig(this, 0);
        }

        public Builder setModel(String str) {
            this.model = str;
            return this;
        }
    }

    private OfflineWenetCtcModelConfig(Builder builder) {
        this.model = builder.model;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getModel() {
        return this.model;
    }

    public /* synthetic */ OfflineWenetCtcModelConfig(Builder builder, int i) {
        this(builder);
    }
}

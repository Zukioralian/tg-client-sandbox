package com.k2fsa.sherpa.onnx;


public class FeatureConfig {
    private final float dither;
    private final int featureDim;
    private final int sampleRate;

    public static class Builder {
        private int sampleRate = 16000;
        private int featureDim = 80;
        private float dither = 0.0f;

        public FeatureConfig build() {
            return new FeatureConfig(this, 0);
        }

        public Builder setDither(float f) {
            this.dither = f;
            return this;
        }

        public Builder setFeatureDim(int i) {
            this.featureDim = i;
            return this;
        }

        public Builder setSampleRate(int i) {
            this.sampleRate = i;
            return this;
        }
    }

    private FeatureConfig(Builder builder) {
        this.sampleRate = builder.sampleRate;
        this.featureDim = builder.featureDim;
        this.dither = builder.dither;
    }

    public static Builder builder() {
        return new Builder();
    }

    public float getDither() {
        return this.dither;
    }

    public int getFeatureDim() {
        return this.featureDim;
    }

    public int getSampleRate() {
        return this.sampleRate;
    }

    public /* synthetic */ FeatureConfig(Builder builder, int i) {
        this(builder);
    }
}

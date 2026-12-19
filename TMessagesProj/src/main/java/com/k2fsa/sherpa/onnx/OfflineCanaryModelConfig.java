package com.k2fsa.sherpa.onnx;

public class OfflineCanaryModelConfig {
    private final String decoder;
    private final String encoder;
    private final String srcLang;
    private final String tgtLang;
    private final boolean usePnc;

    public static class Builder {
        private String encoder = "";
        private String decoder = "";
        private String srcLang = "en";
        private String tgtLang = "en";
        private boolean usePnc = true;

        public OfflineCanaryModelConfig build() {
            return new OfflineCanaryModelConfig(this, 0);
        }

        public Builder setDecoder(String str) {
            this.decoder = str;
            return this;
        }

        public Builder setEncoder(String str) {
            this.encoder = str;
            return this;
        }

        public Builder setSrcLang(String str) {
            this.srcLang = str;
            return this;
        }

        public Builder setTgtLang(String str) {
            this.tgtLang = str;
            return this;
        }

        public Builder setUsePnc(boolean z) {
            this.usePnc = z;
            return this;
        }
    }

    private OfflineCanaryModelConfig(Builder builder) {
        this.encoder = builder.encoder;
        this.decoder = builder.decoder;
        this.srcLang = builder.srcLang;
        this.tgtLang = builder.tgtLang;
        this.usePnc = builder.usePnc;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getDecoder() {
        return this.decoder;
    }

    public String getEncoder() {
        return this.encoder;
    }

    public String getSrcLang() {
        return this.srcLang;
    }

    public String getTgtLang() {
        return this.tgtLang;
    }

    public boolean isUsePnc() {
        return this.usePnc;
    }

    public /* synthetic */ OfflineCanaryModelConfig(Builder builder, int i) {
        this(builder);
    }
}

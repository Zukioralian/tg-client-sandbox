package com.k2fsa.sherpa.onnx;

public class OfflineTransducerModelConfig {
    private final String decoder;
    private final String encoder;
    private final String joiner;
    private final QnnConfig qnnConfig;

    public static class Builder {
        private String encoder = "";
        private String decoder = "";
        private String joiner = "";
        private QnnConfig qnnConfig = QnnConfig.builder().build();

        public OfflineTransducerModelConfig build() {
            return new OfflineTransducerModelConfig(this, 0);
        }

        public Builder setDecoder(String str) {
            this.decoder = str;
            return this;
        }

        public Builder setEncoder(String str) {
            this.encoder = str;
            return this;
        }

        public Builder setJoiner(String str) {
            this.joiner = str;
            return this;
        }

        public Builder setQnnConfig(QnnConfig qnnConfig) {
            this.qnnConfig = qnnConfig;
            return this;
        }
    }

    private OfflineTransducerModelConfig(Builder builder) {
        this.encoder = builder.encoder;
        this.decoder = builder.decoder;
        this.joiner = builder.joiner;
        this.qnnConfig = builder.qnnConfig;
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

    public String getJoiner() {
        return this.joiner;
    }

    public QnnConfig getQnnConfig() {
        return this.qnnConfig;
    }

    public /* synthetic */ OfflineTransducerModelConfig(Builder builder, int i) {
        this(builder);
    }
}

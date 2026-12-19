package com.k2fsa.sherpa.onnx;

public class QnnConfig {
    private final String backendLib;
    private final String contextBinary;
    private final String systemLib;

    public static class Builder {
        private String backendLib = "";
        private String contextBinary = "";
        private String systemLib = "";

        public QnnConfig build() {
            return new QnnConfig(this, 0);
        }

        public Builder setBackendLib(String str) {
            this.backendLib = str;
            return this;
        }

        public Builder setContextBinary(String str) {
            this.contextBinary = str;
            return this;
        }

        public Builder setSystemLib(String str) {
            this.systemLib = str;
            return this;
        }
    }

    private QnnConfig(Builder builder) {
        this.backendLib = builder.backendLib;
        this.contextBinary = builder.contextBinary;
        this.systemLib = builder.systemLib;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getBackendLib() {
        return this.backendLib;
    }

    public String getContextBinary() {
        return this.contextBinary;
    }

    public String getSystemLib() {
        return this.systemLib;
    }

    public /* synthetic */ QnnConfig(Builder builder, int i) {
        this(builder);
    }
}

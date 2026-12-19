package com.k2fsa.sherpa.onnx;

public class HomophoneReplacerConfig {
    private final String dictDir;
    private final String lexicon;
    private final String ruleFsts;

    public static class Builder {
        private String dictDir = "";
        private String lexicon = "";
        private String ruleFsts = "";

        public HomophoneReplacerConfig build() {
            return new HomophoneReplacerConfig(this, 0);
        }

        public Builder setDictDir(String str) {
            this.dictDir = str;
            return this;
        }

        public Builder setLexicon(String str) {
            this.lexicon = str;
            return this;
        }

        public Builder setRuleFsts(String str) {
            this.ruleFsts = str;
            return this;
        }
    }

    private HomophoneReplacerConfig(Builder builder) {
        this.dictDir = builder.dictDir;
        this.lexicon = builder.lexicon;
        this.ruleFsts = builder.ruleFsts;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getDictDir() {
        return this.dictDir;
    }

    public String getLexicon() {
        return this.lexicon;
    }

    public String getRuleFsts() {
        return this.ruleFsts;
    }

    public /* synthetic */ HomophoneReplacerConfig(Builder builder, int i) {
        this(builder);
    }
}

package org.telegram.ui.Opexgram;
import java.util.regex.Pattern;

public final class sg2 extends v0 {
    public static final Pattern[][] e = {new Pattern[]{null, null}, new Pattern[]{Pattern.compile("^<(?:script|pre|style)(?:\\s|>|$)", 2), Pattern.compile("</(?:script|pre|style)>", 2)}, new Pattern[]{Pattern.compile("^<!--"), Pattern.compile("-->")}, new Pattern[]{Pattern.compile("^<[?]"), Pattern.compile("\\?>")}, new Pattern[]{Pattern.compile("^<![A-Z]"), Pattern.compile(">")}, new Pattern[]{Pattern.compile("^<!\\[CDATA\\["), Pattern.compile("\\]\\]>")}, new Pattern[]{Pattern.compile("^</?(?:address|article|aside|base|basefont|blockquote|body|caption|center|col|colgroup|dd|details|dialog|dir|div|dl|dt|fieldset|figcaption|figure|footer|form|frame|frameset|h1|h2|h3|h4|h5|h6|head|header|hr|html|iframe|legend|li|link|main|menu|menuitem|nav|noframes|ol|optgroup|option|p|param|section|source|summary|table|tbody|td|tfoot|th|thead|title|tr|track|ul)(?:\\s|[/]?[>]|$)", 2), null}, new Pattern[]{Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>])\\s*$", 2), null}};
    public final Pattern b;
    public final rg2 a = new rg2();
    public boolean c = false;
    public i8 d = new i8((byte) 2);

    public sg2(Pattern pattern) {
        this.b = pattern;
    }

    @Override // v0
    public final void a(CharSequence charSequence) {
        i8 i8Var = this.d;
        StringBuilder sb = (StringBuilder) i8Var.c;
        if (i8Var.b != 0) {
            sb.append('\n');
        }
        sb.append(charSequence);
        i8Var.b++;
        Pattern pattern = this.b;
        if (pattern == null || !pattern.matcher(charSequence).find()) {
            return;
        }
        this.c = true;
    }

    @Override // v0
    public final void d() {
        this.a.f = ((StringBuilder) this.d.c).toString();
        this.d = null;
    }

    @Override // v0
    public final zx e() {
        return this.a;
    }

    @Override // v0
    public final cv0 h(jk1 jk1Var) {
        if (this.c) {
            return null;
        }
        if (jk1Var.h && this.b == null) {
            return null;
        }
        return cv0.a(jk1Var.b);
    }
}

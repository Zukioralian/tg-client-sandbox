package org.telegram.ui.Opexgram;
import java.util.Arrays;

public class be0 extends ge0 {
    public final /* synthetic */ byte a;
    public final Object b;

    public be0(String str) {
        this.a = 0;
        char[] charArray = str.toString().toCharArray();
        this.b = charArray;
        Arrays.sort(charArray);
    }

    @Override // ge0
    public final boolean b(char c) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return Arrays.binarySearch((char[]) obj, c) >= 0;
            default:
                return !((ge0) obj).b(c);
        }
    }

    @Override // ge0
    public final ge0 c() {
        switch (this.a) {
            case 1:
                return (ge0) this.b;
            default:
                return super.c();
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder("CharMatcher.anyOf(\"");
                for (char c : (char[]) obj) {
                    sb.append(ge0.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((ge0) obj) + ".negate()";
        }
    }

    public be0(ge0 ge0Var) {
        this.a = 1;
        this.b = ge0Var;
    }
}

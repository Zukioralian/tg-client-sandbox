package org.telegram.ui.Opexgram;

import javax.security.auth.x500.X500Principal;

public final class gk1 {
    public final String a;
    public final int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public char[] g;

    public gk1(X500Principal principal) {
        String name = principal.getName("RFC2253");
        this.a = name;
        this.b = name.length();
    }

    public final int a(int offset) {
        int next = offset + 1;
        if (next >= this.b) {
            le6.f("Malformed DN: " + this.a);
            return 0;
        }
        int high;
        char ch = this.g[offset];
        if (ch >= '0' && ch <= '9') {
            high = ch - '0';
        } else if (ch >= 'a' && ch <= 'f') {
            high = ch - 'W';
        } else if (ch >= 'A' && ch <= 'F') {
            high = ch - '7';
        } else {
            le6.f("Malformed DN: " + this.a);
            return 0;
        }
        int low;
        ch = this.g[next];
        if (ch >= '0' && ch <= '9') {
            low = ch - '0';
        } else if (ch >= 'a' && ch <= 'f') {
            low = ch - 'W';
        } else if (ch >= 'A' && ch <= 'F') {
            low = ch - '7';
        } else {
            le6.f("Malformed DN: " + this.a);
            return 0;
        }
        return (high << 4) + low;
    }

    public final char b() {
        this.c++;
        if (this.c == this.b) {
            h12.q(this.a, "Unexpected end of DN: ");
            return 0;
        }
        char ch = this.g[this.c];
        switch (ch) {
            case ' ':
            case '%':
            case '\\':
            case '_':
            case '"':
            case '#':
            case '*':
            case '+':
            case ',':
            case ';':
            case '<':
            case '=':
            case '>':
                return ch;
            default:
                int value = a(this.c);
                this.c++;
                if (value < 128) {
                    return (char) value;
                }
                if (value < 192 || value > 247) {
                    return '?';
                }
                int count;
                if (value <= 223) {
                    value &= 31;
                    count = 1;
                } else if (value <= 239) {
                    value &= 15;
                    count = 2;
                } else {
                    value &= 7;
                    count = 3;
                }
                for (int i = 0; i < count; i++) {
                    this.c++;
                    if (this.c == this.b || this.g[this.c] != '\\') {
                        return '?';
                    }
                    this.c++;
                    int next = a(this.c);
                    this.c++;
                    if ((next & 192) != 128) {
                        return '?';
                    }
                    value = (value << 6) + (next & 63);
                }
                return (char) value;
        }
    }

    public final String c() {
        while (this.c < this.b && this.g[this.c] == ' ') {
            this.c++;
        }
        if (this.c == this.b) {
            return null;
        }
        this.d = this.c;
        this.c++;
        while (this.c < this.b && this.g[this.c] != '=' && this.g[this.c] != ' ') {
            this.c++;
        }
        if (this.c >= this.b) {
            le6.f("Unexpected end of DN: " + this.a);
            return null;
        }
        this.e = this.c;
        if (this.g[this.c] == ' ') {
            while (this.c < this.b && this.g[this.c] != '=' && this.g[this.c] == ' ') {
                this.c++;
            }
            if (this.g[this.c] != '=' || this.c == this.b) {
                le6.f("Unexpected end of DN: " + this.a);
                return null;
            }
        }
        this.c++;
        while (this.c < this.b && this.g[this.c] == ' ') {
            this.c++;
        }
        if (this.e - this.d > 4 && this.g[this.d + 3] == '.'
                && (this.g[this.d] == 'O' || this.g[this.d] == 'o')
                && (this.g[this.d + 1] == 'I' || this.g[this.d + 1] == 'i')
                && (this.g[this.d + 2] == 'D' || this.g[this.d + 2] == 'd')) {
            this.d += 4;
        }
        return new String(this.g, this.d, this.e - this.d);
    }
}

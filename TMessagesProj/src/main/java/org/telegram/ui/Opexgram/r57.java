package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;

public final class r57 implements xs1 {
    public static final Pattern i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final qg6 b;
    public final do9 d;
    public final boolean e;
    public zs1 f;
    public int h;
    public final sr4 c = new sr4();
    public byte[] g = new byte[ConnectionsManager.RequestFlagDoNotWaitFloodWait];

    public r57(String str, qg6 qg6Var, do9 do9Var, boolean z) {
        this.a = str;
        this.b = qg6Var;
        this.d = do9Var;
        this.e = z;
    }

    public final fm6 a(long j2) {
        fm6 track = this.f.track(0, 3);
        s02 s02Var = new s02();
        s02Var.s = ev3.n("text/vtt");
        s02Var.d = this.a;
        s02Var.x = j2;
        s47.q(s02Var, track);
        this.f.endTracks();
        return track;
    }

    @Override // xs1
    public final List getSniffFailureDetails() {
        qj2 qj2Var = sj2.b;
        return gb5.e;
    }

    @Override // xs1
    public final xs1 getUnderlyingImplementation() {
        return this;
    }

    @Override // xs1
    public final void init(zs1 zs1Var) {
        if (this.e) {
            zs1Var = new ax1(zs1Var, this.d);
        }
        this.f = zs1Var;
        zs1Var.seekMap(new ks(-9223372036854775807L));
    }

    @Override // xs1
    public final int read(ys1 ys1Var, zy4 zy4Var) throws java.io.IOException {
        String n;
        this.f.getClass();
        int length = (int) ys1Var.getLength();
        int i2 = this.h;
        byte[] bArr = this.g;
        if (i2 == bArr.length) {
            bArr = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
            this.g = bArr;
        }
        int i3 = this.h;
        int read = ys1Var.read(bArr, i3, bArr.length - i3);
        if (read != -1) {
            int i4 = this.h + read;
            this.h = i4;
            if (length == -1 || i4 != length) {
                return 0;
            }
        }
        sr4 sr4Var = new sr4(this.g);
        s57.d(sr4Var);
        String n2 = sr4Var.n(StandardCharsets.UTF_8);
        long j2 = 0;
        long j3 = 0;
        while (true) {
            Matcher matcher = null;
            if (TextUtils.isEmpty(n2)) {
                while (true) {
                    String n3 = sr4Var.n(StandardCharsets.UTF_8);
                    if (n3 == null) {
                        break;
                    }
                    if (s57.a.matcher(n3).matches()) {
                        do {
                            n = sr4Var.n(StandardCharsets.UTF_8);
                            if (n != null) {
                            }
                        } while (!n.isEmpty());
                    } else {
                        Matcher matcher2 = q57.a.matcher(n3);
                        if (matcher2.matches()) {
                            matcher = matcher2;
                            break;
                        }
                    }
                }
                if (matcher == null) {
                    a(0L);
                    return -1;
                }
                String group = matcher.group(1);
                group.getClass();
                long c = s57.c(group);
                String str = et6.a;
                long b = this.b.b(et6.b0((j2 + c) - j3, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                fm6 a = a(b - c);
                byte[] bArr2 = this.g;
                int i5 = this.h;
                sr4 sr4Var2 = this.c;
                sr4Var2.L(i5, bArr2);
                a.sampleData(sr4Var2, this.h);
                a.sampleMetadata(b, 1, this.h, 0, null);
                return -1;
            }
            if (n2.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = i.matcher(n2);
                if (!matcher3.find()) {
                    throw wr4.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(n2), null);
                }
                Matcher matcher4 = j.matcher(n2);
                if (!matcher4.find()) {
                    throw wr4.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(n2), null);
                }
                String group2 = matcher3.group(1);
                group2.getClass();
                j3 = s57.c(group2);
                String group3 = matcher4.group(1);
                group3.getClass();
                long parseLong = Long.parseLong(group3);
                String str2 = et6.a;
                j2 = et6.b0(parseLong, 1000000L, 90000L, RoundingMode.DOWN);
            }
            n2 = sr4Var.n(StandardCharsets.UTF_8);
        }
    }

    @Override // xs1
    public final void seek(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override // xs1
    public final boolean sniff(ys1 ys1Var) throws java.io.IOException {
        ys1Var.f(this.g, 0, 6, false);
        byte[] bArr = this.g;
        sr4 sr4Var = this.c;
        sr4Var.L(6, bArr);
        if (s57.a(sr4Var)) {
            return true;
        }
        ys1Var.f(this.g, 6, 3, false);
        sr4Var.L(9, this.g);
        return s57.a(sr4Var);
    }

    @Override // xs1
    public final void release() {
    }
}

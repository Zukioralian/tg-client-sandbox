package org.telegram.ui.Opexgram;

public final class io6 {
    public static io6 d;
    public long a;
    public long b;
    public boolean c;

    public final void a(double d2, double d3, long j) {
        float days = (j - 946728000000L) / 8.64E7f;
        float meanAnomaly = 0.01720197f * days + 6.24006f;
        double d4 = meanAnomaly;
        double sin = (((Math.sin(d4) * 0.03341960161924362d + d4)
                + Math.sin(2.0f * meanAnomaly) * 3.4906598739326E-4d)
                + Math.sin(meanAnomaly * 3.0f) * 5.236000106378924E-6d)
                + 1.796593063d + 3.141592653589793d;
        double longitude = -d3 / 360.0d;
        double transit = ((float) Math.round((days - 9.0E-4f) - longitude) + 9.0E-4f) + longitude;
        double sin2 = Math.sin(2.0d * sin) * -0.0069d + (Math.sin(d4) * 0.0053d + transit);
        double asin = Math.asin(Math.sin(sin) * 0.3979486262630266d);
        double d5 = d2 * 0.01745329238474369d;
        double sin3 = ((-0.10452846616578243d) - (Math.sin(asin) * Math.sin(d5))) / (Math.cos(asin) * Math.cos(d5));
        if (sin3 >= 1.0d) {
            this.c = true;
            this.a = -1L;
            this.b = -1L;
        } else {
            if (sin3 <= -1.0d) {
                this.c = false;
                this.a = -1L;
                this.b = -1L;
                return;
            }
            double acos = (float) (Math.acos(sin3) / 6.283185307179586d);
            this.a = Math.round((sin2 + acos) * 8.64E7d) + 946728000000L;
            long round = Math.round((sin2 - acos) * 8.64E7d) + 946728000000L;
            this.b = round;
            if (round >= j || this.a <= j) {
                this.c = true;
            } else {
                this.c = false;
            }
        }
    }
}

package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class q61 implements ma6 {
    public static final i60 c = new i60(new m50((byte) 3), gz3.b);
    public final sj2 a;
    public final long[] b;

    public q61(gb5 cues) {
        final long unset = -9223372036854775807L;
        if (cues.d == 1) {
            p61 cue = (p61) cues.get(0);
            long start = cue.b == unset ? 0 : cue.b;
            if (cue.c == unset) {
                this.a = sj2.u(cue.a);
                this.b = new long[]{start};
            } else {
                this.a = sj2.v(cue.a, gb5.e);
                this.b = new long[]{start, start + cue.c};
            }
            return;
        }

        long[] times = new long[cues.d << 1];
        Arrays.fill(times, Long.MAX_VALUE);
        ArrayList subtitles = new ArrayList();
        gb5 sorted = sj2.w(c, cues);
        int eventCount = 0;
        for (int i = 0; i < sorted.d; i++) {
            p61 cue = (p61) sorted.get(i);
            long start = cue.b == unset ? 0 : cue.b;
            long duration = cue.c;
            long end = duration == unset ? unset : start + duration;
            sj2 cueText = cue.a;

            if (eventCount != 0 && times[eventCount - 1] >= start) {
                int previous = eventCount - 1;
                boolean sameStart = times[previous] == start;
                sj2 previousText = (sj2) subtitles.get(previous);
                if (sameStart && previousText.isEmpty()) {
                    subtitles.set(previous, cueText);
                } else {
                    if (sameStart) {
                        ak7.f("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    }
                    times[previous] = start;
                    subtitles.set(previous, cueText);
                }
            } else {
                times[eventCount] = start;
                subtitles.add(cueText);
                eventCount++;
            }

            if (duration != unset) {
                if (end != unset) {
                    times[eventCount] = end;
                    subtitles.add(gb5.e);
                    eventCount++;
                }
            }
        }
        this.a = sj2.q(subtitles);
        this.b = times;
    }

    @Override
    public int e(long timeUs) {
        int index = et6.b(this.b, timeUs, false);
        return index < this.a.size() ? index : -1;
    }

    @Override
    public long m(int index) {
        wy8.g(index < this.a.size());
        return this.b[index];
    }

    @Override
    public List s(long timeUs) {
        int index = et6.f(this.b, timeUs, false);
        return index == -1 ? gb5.e : (List) this.a.get(index);
    }

    @Override
    public int v() {
        return this.a.size();
    }
}

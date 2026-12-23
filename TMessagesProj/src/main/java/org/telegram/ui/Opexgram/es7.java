package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.util.Arrays;

public final class es7 extends ug7 {
    public static final es7 l = new es7(null, new Object[0], 0);
    public final transient Object e;
    public final transient Object[] f;
    public final transient int h;

    public es7(Object obj, Object[] objArr, int i) {
        super((byte) 3);
        this.e = obj;
        this.f = objArr;
        this.h = i;
    }

    public static es7 b(int count, Object[] entries, gg builder) {
        if (count == 0) {
            return l;
        }
        if (count == 1) {
            Objects.requireNonNull(entries[0]);
            Objects.requireNonNull(entries[1]);
            return new es7(null, entries, 1);
        }
        x49.b(count, entries.length >> 1);
        int minimum = Math.max(count, 2);
        int capacity;
        if (minimum < 751619276) {
            capacity = Integer.highestOneBit(minimum - 1) << 1;
            while (capacity * 0.7d < minimum) {
                capacity <<= 1;
            }
        } else {
            if (minimum >= 1073741824) {
                bq2.j("collection too large");
                return null;
            }
            capacity = 1073741824;
        }
        Object table;
        if (capacity <= 128) {
            byte[] indexes = new byte[capacity];
            Arrays.fill(indexes, (byte) -1);
            table = indexes;
        } else if (capacity <= 32768) {
            short[] indexes = new short[capacity];
            Arrays.fill(indexes, (short) -1);
            table = indexes;
        } else {
            int[] indexes = new int[capacity];
            Arrays.fill(indexes, -1);
            table = indexes;
        }
        int mask = capacity - 1;
        int unique = 0;
        vo7 duplicate = null;
        for (int entry = 0; entry < count; entry++) {
            int target = unique << 1;
            Object key = Objects.requireNonNull(entries[entry << 1]);
            Object value = Objects.requireNonNull(entries[(entry << 1) ^ 1]);
            int hash = f59.a(key.hashCode());
            while (true) {
                int slot = hash & mask;
                int existing;
                if (table instanceof byte[]) {
                    existing = ((byte[]) table)[slot] & 255;
                    if (existing == 255) {
                        existing = -1;
                    }
                } else if (table instanceof short[]) {
                    existing = ((short[]) table)[slot] & 65535;
                    if (existing == 65535) {
                        existing = -1;
                    }
                } else {
                    existing = ((int[]) table)[slot];
                }
                if (existing == -1) {
                    if (table instanceof byte[]) {
                        ((byte[]) table)[slot] = (byte) target;
                    } else if (table instanceof short[]) {
                        ((short[]) table)[slot] = (short) target;
                    } else {
                        ((int[]) table)[slot] = target;
                    }
                    if (unique < entry) {
                        entries[target] = key;
                        entries[target ^ 1] = value;
                    }
                    unique++;
                    break;
                }
                if (key.equals(entries[existing])) {
                    duplicate = new vo7(key, value, Objects.requireNonNull(entries[existing ^ 1]));
                    entries[existing ^ 1] = value;
                    break;
                }
                hash = slot + 1;
            }
        }
        if (unique != count) {
            if (builder == null) {
                throw duplicate.a();
            }
            builder.d = duplicate;
            entries = Arrays.copyOf(entries, unique << 1);
            count = unique;
        }
        return new es7(table, entries, count);
    }

    @Override
    public final Object get(Object key) {
        if (key == null) {
            return null;
        }
        if (this.h == 1) {
            return Objects.requireNonNull(this.f[0]).equals(key) ? Objects.requireNonNull(this.f[1]) : null;
        }
        Object table = this.e;
        if (table == null) {
            return null;
        }
        int capacity = table instanceof byte[] ? ((byte[]) table).length
                : table instanceof short[] ? ((short[]) table).length : ((int[]) table).length;
        int mask = capacity - 1;
        int hash = f59.a(key.hashCode());
        while (true) {
            int slot = hash & mask;
            int index;
            if (table instanceof byte[]) {
                index = ((byte[]) table)[slot] & 255;
                if (index == 255) {
                    return null;
                }
            } else if (table instanceof short[]) {
                index = ((short[]) table)[slot] & 65535;
                if (index == 65535) {
                    return null;
                }
            } else {
                index = ((int[]) table)[slot];
                if (index == -1) {
                    return null;
                }
            }
            if (key.equals(this.f[index])) {
                return this.f[index ^ 1];
            }
            hash = slot + 1;
        }
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }
}

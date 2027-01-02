package org.telegram.ui.Opexgram;

public final class qa8 {
    public final /* synthetic */ byte a;

    public /* synthetic */ qa8(byte b) {
        this.a = b;
    }

    public static int a(int i, byte[] bArr, int i2, long j) {
        if (i2 == 0) {
            qa8 qa8Var = fa8.a;
            if (i > -12) {
                return -1;
            }
            return i;
        }
        if (i2 == 1) {
            byte a = n98.a(j, bArr);
            qa8 qa8Var2 = fa8.a;
            if (i > -12 || a > -65) {
                return -1;
            }
            return i ^ (a << 8);
        }
        if (i2 != 2) {
            h12.d();
            return 0;
        }
        byte a2 = n98.a(j, bArr);
        byte a3 = n98.a(j + 1, bArr);
        qa8 qa8Var3 = fa8.a;
        if (i > -12 || a2 > -65 || a3 > -65) {
            return -1;
        }
        return (i ^ (a2 << 8)) ^ (a3 << 16);
    }

    public final boolean b(byte[] bArr, int i, int i2) {
        if (this.a == 0) {
            int index = i;
            int limit = i2;
            while (index < limit && bArr[index] >= 0) {
                index++;
            }
            while (index < limit) {
                int next = index + 1;
                byte lead = bArr[index];
                if (lead >= 0) {
                    index = next;
                    continue;
                }
                if (lead < -32) {
                    if (next >= limit) {
                        return false;
                    }
                    if (lead < -62) {
                        return false;
                    }
                    index += 2;
                    if (bArr[next] > -65) {
                        return false;
                    }
                } else if (lead < -16) {
                    if (next >= limit - 1) {
                        return fa8.a(next, limit, bArr) == 0;
                    }
                    int second = index + 2;
                    byte c1 = bArr[next];
                    if (c1 > -65) {
                        return false;
                    }
                    if (lead == -32 && c1 < -96) {
                        return false;
                    }
                    if (lead == -19 && c1 >= -96) {
                        return false;
                    }
                    index += 3;
                    if (bArr[second] > -65) {
                        return false;
                    }
                } else {
                    if (next >= limit - 2) {
                        return fa8.a(next, limit, bArr) == 0;
                    }
                    byte c1 = bArr[next];
                    if (c1 > -65) {
                        return false;
                    }
                    if ((((lead << 28) + c1 + 112) >> 30) != 0) {
                        return false;
                    }
                    int second = index + 2;
                    int third = index + 3;
                    byte c2 = bArr[second];
                    if (c2 > -65) {
                        return false;
                    }
                    index += 4;
                    if (bArr[third] > -65) {
                        return false;
                    }
                }
            }
            return true;
        }
        int limit = i2;
        int index = i;
        if ((index | limit | (bArr.length - limit)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(index), Integer.valueOf(limit)));
        }
        long pos = index;
        int remaining = (int) (((long) limit) - pos);
        int skipped = 0;
        if (remaining >= 16) {
            long p = pos;
            while (skipped < remaining) {
                long pn = p + 1;
                if (n98.a(p, bArr) < 0) {
                    break;
                }
                skipped++;
                p = pn;
            }
        }
        remaining -= skipped;
        pos += skipped;
        while (true) {
            byte lead = 0;
            while (remaining > 0) {
                long pn = pos + 1;
                byte v = n98.a(pos, bArr);
                lead = v;
                if (v < 0) {
                    pos = pn;
                    break;
                }
                remaining--;
                pos = pn;
            }
            if (remaining == 0) {
                return true;
            }
            int rest = remaining - 1;
            if (lead < -32) {
                if (rest == 0) {
                    return false;
                }
                remaining -= 2;
                if (lead < -62) {
                    return false;
                }
                long p1 = pos + 1;
                byte c1 = n98.a(pos, bArr);
                if (c1 > -65) {
                    return false;
                }
                pos = p1;
            } else if (lead < -16) {
                if (rest < 2) {
                    return a(lead, bArr, rest, pos) == 0;
                }
                remaining -= 3;
                long p1 = pos + 1;
                byte c1 = n98.a(pos, bArr);
                if (c1 > -65) {
                    return false;
                }
                if (lead == -32 && c1 < -96) {
                    return false;
                }
                if (lead == -19 && c1 >= -96) {
                    return false;
                }
                pos += 2;
                if (n98.a(p1, bArr) > -65) {
                    return false;
                }
            } else {
                if (rest < 3) {
                    return a(lead, bArr, rest, pos) == 0;
                }
                remaining -= 4;
                long p1 = pos + 1;
                byte c1 = n98.a(pos, bArr);
                if (c1 > -65) {
                    return false;
                }
                if ((((lead << 28) + c1 + 112) >> 30) != 0) {
                    return false;
                }
                long p2 = pos + 2;
                byte c2 = n98.a(p1, bArr);
                if (c2 > -65) {
                    return false;
                }
                pos += 3;
                if (n98.a(p2, bArr) > -65) {
                    return false;
                }
            }
        }
    }
}

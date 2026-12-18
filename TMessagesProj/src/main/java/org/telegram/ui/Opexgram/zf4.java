package org.telegram.ui.Opexgram;

import android.opengl.GLES20;
import android.opengl.GLES30;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.R;

public abstract class zf4 {
    public static final int[] a;
    public static final int[] b = {
            R.string.OpexgramDeleteEffectDust,
            R.string.OpexgramDeleteEffectShards,
            R.string.OpexgramDeleteEffectTnt,
            R.string.OpexgramDeleteEffectPortal
    };
    public static final int[] c = {
            R.raw.thanos_vertex,
            R.raw.opexgram_shards_vertex,
            R.raw.opexgram_tnt_vertex,
            R.raw.opexgram_portal_vertex
    };
    public static final int[] d = {
            R.raw.thanos_fragment,
            R.raw.opexgram_shards_fragment,
            R.raw.opexgram_tnt_fragment,
            R.raw.opexgram_portal_fragment
    };
    public static final float[] e = {1.0f, 1.0f, 1.1f, 1.1f};
    public static final String[] f = {"outUV", "outPosition", "outVelocity", "outTime"};
    public static final int[] g;
    public static final String[] h;
    public static final String[] i;

    static {
        int[] iArr = {0, 1, 2, 3};
        a = iArr;
        g = new int[iArr.length];
        h = new String[iArr.length];
        i = new String[iArr.length];
    }

    public static int a(int i2, String str) {
        int glCreateShader = GLES20.glCreateShader(i2);
        if (glCreateShader == 0) {
            return 0;
        }
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, GLES20.GL_COMPILE_STATUS, iArr, 0);
        if (iArr[0] == 1) {
            return glCreateShader;
        }
        FileLog.e("OpexgramDeleteEffect compile error: " + GLES20.glGetShaderInfoLog(glCreateShader));
        GLES20.glDeleteShader(glCreateShader);
        return 0;
    }

    public static String b(int i2) {
        boolean c2 = c(i2);
        int[] iArr = d;
        if (!c2) {
            return AndroidUtilities.readRes(iArr[0]);
        }
        String[] strArr = i;
        if (strArr[i2] == null) {
            strArr[i2] = AndroidUtilities.readRes(iArr[i2]);
        }
        return strArr[i2];
    }

    public static boolean c(int i2) {
        return i2 > 0 && i2 < 4;
    }

    public static boolean d(String str, String str2) {
        int i2;
        int i3;
        int glCreateProgram = 0;
        try {
            i2 = a(GLES20.GL_VERTEX_SHADER, str);
            try {
                i3 = a(GLES20.GL_FRAGMENT_SHADER, str2);
                if (i2 != 0 && i3 != 0) {
                    try {
                        glCreateProgram = GLES20.glCreateProgram();
                        if (glCreateProgram == 0) {
                            if (glCreateProgram != 0) {
                                GLES20.glDeleteProgram(glCreateProgram);
                            }
                            GLES20.glDeleteShader(i2);
                            if (i3 != 0) {
                                GLES20.glDeleteShader(i3);
                            }
                            return false;
                        }
                        GLES20.glAttachShader(glCreateProgram, i2);
                        GLES20.glAttachShader(glCreateProgram, i3);
                        GLES30.glTransformFeedbackVaryings(glCreateProgram, f, GLES30.GL_INTERLEAVED_ATTRIBS);
                        GLES20.glLinkProgram(glCreateProgram);
                        int[] iArr = new int[1];
                        GLES20.glGetProgramiv(glCreateProgram, GLES20.GL_LINK_STATUS, iArr, 0);
                        if (iArr[0] != 1) {
                            FileLog.e("OpexgramDeleteEffect link error: " + GLES20.glGetProgramInfoLog(glCreateProgram));
                            if (glCreateProgram != 0) {
                                GLES20.glDeleteProgram(glCreateProgram);
                            }
                            GLES20.glDeleteShader(i2);
                            if (i3 != 0) {
                                GLES20.glDeleteShader(i3);
                            }
                            return false;
                        }
                        if (glCreateProgram != 0) {
                            GLES20.glDeleteProgram(glCreateProgram);
                        }
                        GLES20.glDeleteShader(i2);
                        if (i3 != 0) {
                            GLES20.glDeleteShader(i3);
                        }
                        return true;
                    } catch (Throwable th) {
                        FileLog.e(th);
                        if (glCreateProgram != 0) {
                            GLES20.glDeleteProgram(glCreateProgram);
                        }
                        if (i2 != 0) {
                            GLES20.glDeleteShader(i2);
                        }
                        if (i3 != 0) {
                            GLES20.glDeleteShader(i3);
                        }
                        return false;
                    }
                }
                if (i2 != 0) {
                    GLES20.glDeleteShader(i2);
                }
                if (i3 != 0) {
                    GLES20.glDeleteShader(i3);
                }
                return false;
            } catch (Throwable th2) {
                FileLog.e(th2);
                if (i2 != 0) {
                    GLES20.glDeleteShader(i2);
                }
                return false;
            }
        } catch (Throwable th3) {
            FileLog.e(th3);
            return false;
        }
    }

    public static String e(int i2) {
        boolean c2 = c(i2);
        int[] iArr = c;
        if (!c2) {
            return AndroidUtilities.readRes(iArr[0]);
        }
        String[] strArr = h;
        if (strArr[i2] == null) {
            strArr[i2] = AndroidUtilities.readRes(iArr[i2]);
        }
        return strArr[i2];
    }
}

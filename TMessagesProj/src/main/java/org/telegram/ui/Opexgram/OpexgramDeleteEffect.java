package org.telegram.ui.Opexgram;

import android.opengl.GLES20;
import android.opengl.GLES30;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.R;

import java.util.concurrent.atomic.AtomicReference;

/**
 * Opexgram delete-effect shader helpers.
 *
 * <p>Provides access to the shader sources for the alternate personalised
 * delete effects (dust, shards, TNT, portal) that {@code ThanosEffect} can use
 * instead of the stock particles animation.</p>
 */
public final class OpexgramDeleteEffect {

    public static final int[] STYLES = {0, 1, 2, 3};
    public static final int[] STYLE_RES_IDS = {
        R.string.OpexgramDeleteEffectDust,
        R.string.OpexgramDeleteEffectShards,
        R.string.OpexgramDeleteEffectTnt,
        R.string.OpexgramDeleteEffectPortal
    };
    public static final int[] VERTEX_RES = {
        R.raw.thanos_vertex,
        R.raw.opexgram_shards_vertex,
        R.raw.opexgram_tnt_vertex,
        R.raw.opexgram_portal_vertex
    };
    public static final int[] FRAGMENT_RES = {
        R.raw.thanos_fragment,
        R.raw.opexgram_shards_fragment,
        R.raw.opexgram_tnt_fragment,
        R.raw.opexgram_portal_fragment
    };
    public static final float[] MULTIPLIERS = {1.0f, 1.0f, 1.1f, 1.1f};
    public static final String[] FEEDBACK_VARYINGS = {"outUV", "outPosition", "outVelocity", "outTime"};

    /** Per-style shader validity cache: 0 = untested, 1 = valid, -1 = invalid. */
    public static final int[] VALIDATION = new int[STYLES.length];
    public static final String[] VERTEX_SOURCES = new String[STYLES.length];
    public static final String[] FRAGMENT_SOURCES = new String[STYLES.length];

    private OpexgramDeleteEffect() {
    }

    /** Compiles a single GL shader, returning its id or 0 on failure. */
    public static int compileShader(int type, String source) {
        int shader = GLES20.glCreateShader(type);
        if (shader == 0) {
            return 0;
        }
        GLES20.glShaderSource(shader, source);
        GLES20.glCompileShader(shader);
        int[] status = new int[1];
        GLES20.glGetShaderiv(shader, GLES20.GL_COMPILE_STATUS, status, 0);
        if (status[0] != GLES20.GL_TRUE) {
            FileLog.e("OpexgramDeleteEffect compile error: " + GLES20.glGetShaderInfoLog(shader));
            GLES20.glDeleteShader(shader);
            return 0;
        }
        return shader;
    }

    /** Tests whether a vertex/fragment pair compiles and links as a transform-feedback program. */
    public static boolean testProgram(String vertexSource, String fragmentSource) {
        int vertexShader = 0;
        int fragmentShader = 0;
        int program = 0;
        try {
            vertexShader = compileShader(GLES20.GL_VERTEX_SHADER, vertexSource);
            fragmentShader = compileShader(GLES20.GL_FRAGMENT_SHADER, fragmentSource);
            if (vertexShader == 0 || fragmentShader == 0) {
                return false;
            }
            program = GLES20.glCreateProgram();
            if (program == 0) {
                return false;
            }
            GLES20.glAttachShader(program, vertexShader);
            GLES20.glAttachShader(program, fragmentShader);
            GLES30.glTransformFeedbackVaryings(program, FEEDBACK_VARYINGS, GLES30.GL_INTERLEAVED_ATTRIBS);
            GLES20.glLinkProgram(program);
            int[] status = new int[1];
            GLES20.glGetProgramiv(program, GLES20.GL_LINK_STATUS, status, 0);
            if (status[0] != GLES20.GL_TRUE) {
                FileLog.e("OpexgramDeleteEffect link error: " + GLES20.glGetProgramInfoLog(program));
                return false;
            }
            return true;
        } catch (Throwable e) {
            FileLog.e(e);
            return false;
        } finally {
            if (program != 0) {
                GLES20.glDeleteProgram(program);
            }
            if (vertexShader != 0) {
                GLES20.glDeleteShader(vertexShader);
            }
            if (fragmentShader != 0) {
                GLES20.glDeleteShader(fragmentShader);
            }
        }
    }

    /** Returns true when {@code style} is one of the personalised effects (1..3); 0 (dust) is the default. */
    public static boolean isValidStyle(int style) {
        return style > 0 && style < STYLES.length;
    }

    public static String vertexSource(int style) {
        if (!isValidStyle(style)) {
            return AndroidUtilities.readRes(VERTEX_RES[0]);
        }
        if (VERTEX_SOURCES[style] == null) {
            VERTEX_SOURCES[style] = AndroidUtilities.readRes(VERTEX_RES[style]);
        }
        return VERTEX_SOURCES[style];
    }

    public static String fragmentSource(int style) {
        if (!isValidStyle(style)) {
            return AndroidUtilities.readRes(FRAGMENT_RES[0]);
        }
        if (FRAGMENT_SOURCES[style] == null) {
            FRAGMENT_SOURCES[style] = AndroidUtilities.readRes(FRAGMENT_RES[style]);
        }
        return FRAGMENT_SOURCES[style];
    }
}

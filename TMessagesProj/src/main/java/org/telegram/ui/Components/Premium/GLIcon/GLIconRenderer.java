package org.telegram.ui.Components.Premium.GLIcon;

import static org.telegram.ui.Components.Premium.GLIcon.Icon3D.TYPE_DIAMOND;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;

import androidx.core.graphics.ColorUtils;

import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Opexgram.ek4;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public class GLIconRenderer implements GLSurfaceView.Renderer {

    private int mWidth;
    private int mHeight;
    public Icon3D model;
    public ek4 nutFx;
    public float angleX = 0;
    public float angleX2 = 0;
    public volatile float angleX3 = 0;
    public volatile float diamondRoll = 0;
    public volatile float diamondResolutionScale = 1f;
    public static final int DIAMOND_BLUE = 0;
    public static final int DIAMOND_COOL = 2;
    public volatile int diamondAppearance = DIAMOND_BLUE;
    public float angleY = 0;
    // Additive page-scroll tilt, independent of touch/idle animation angles.
    public volatile float headerTilt = 0;
    public float white = 0;
    public float golden = 0;

    private static final float Z_NEAR = 1f;
    private static final float Z_FAR = 200f;

    private final float[] mMVPMatrix = new float[16];
    private final float[] mProjectionMatrix = new float[16];
    private final float[] mViewMatrix = new float[16];
    private final float[] mRotationMatrix = new float[16];
    Context context;

    Bitmap backgroundBitmap;

    public float gradientStartX;
    public float gradientStartY;
    public float gradientScaleX;
    public float gradientScaleY;

    public boolean forceNight;
    boolean night;
    int color1;
    int color2;

    public int colorKey1 = Theme.key_premiumStarGradient1;
    public int colorKey2 = Theme.key_premiumStarGradient2;

    public int goldenColorKey1 = Theme.key_starsGradient1;
    public int goldenColorKey2 = Theme.key_starsGradient2;

    private final int style;
    private final int type;
    public final static int FRAGMENT_STYLE = 0;
    public final static int DIALOG_STYLE = 1;
    public boolean isDarkBackground;

    public GLIconRenderer(Context context, int style, int type) {
        this.context = context;
        this.style = style;
        this.type = type;
        if (type == Icon3D.TYPE_GOLDEN_STAR) {
            this.golden = 1f;
        }
        updateColors();
    }

    public static int loadShader(int type, String shaderSrc) {
        int shader;
        int[] compiled = new int[1];

        shader = GLES20.glCreateShader(type);

        if (shader == 0) {
            return 0;
        }

        GLES20.glShaderSource(shader, shaderSrc);
        GLES20.glCompileShader(shader);
        GLES20.glGetShaderiv(shader, GLES20.GL_COMPILE_STATUS, compiled, 0);

        if (compiled[0] == 0) {
            throw new RuntimeException("Could not compile program: "
                    + GLES20.glGetShaderInfoLog(shader) + " " + shaderSrc);
        }

        return shader;
    }

    public static void checkGlError(String glOperation, int program) {
        int error;
        while ((error = GLES20.glGetError()) != GLES20.GL_NO_ERROR) {
            throw new RuntimeException(glOperation + ": glError " + error + GLES20.glGetShaderInfoLog(program));
        }
    }

    public void onSurfaceCreated(GL10 glUnused, EGLConfig config) {
        GLES20.glClearColor(0f, 0f, 0f, 0f);
        if (model != null) {
            model.destroy();
        }
        model = new Icon3D(context, type);
        ek4 ek4Var = this.nutFx;
        if (ek4Var != null) {
            int[] iArr = new int[1];
            GLES20.glGetIntegerv(GLES20.GL_CURRENT_PROGRAM, iArr, 0);
            ek4Var.p = GLES20.glGetUniformLocation(iArr[0], "u_cheekL");
            ek4Var.q = GLES20.glGetUniformLocation(iArr[0], "u_cheekR");
            ek4Var.r = GLES20.glGetUniformLocation(iArr[0], "u_slap");
            ek4Var.s = GLES20.glGetUniformLocation(iArr[0], "u_pants");
            ek4Var.t = GLES20.glGetUniformLocation(iArr[0], "u_glitter");
            GLES20.glUniform1i(GLES20.glGetUniformLocation(iArr[0], "u_PantsTexture"), 3);
            ek4Var.o = 0;
            ek4Var.n = -1;
            ek4Var.j = false;
            for (int i = 0; i < 6; i++) {
                ek4Var.b[i] = 0.0f;
                ek4Var.c[i] = 0.0f;
            }
        }
        if (backgroundBitmap != null) {
            model.setBackground(backgroundBitmap);
        }
        if (isDarkBackground) {
            model.spec1 = 1f;
            model.spec2 = 0.2f;
        }
    }

    private float dt;
    public void setDeltaTime(float dt) {
        this.dt = dt;
    }

    public void onDrawFrame(GL10 glUnused) {
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT | GLES20.GL_DEPTH_BUFFER_BIT);

        GLES20.glEnable(GLES20.GL_DEPTH_TEST);
        Matrix.setLookAtM(mViewMatrix, 0, 0, type == TYPE_DIAMOND ? 40 : 0, 100, 0f, 0f, 0f, 0f, 1.0f, 0.0f);
        Matrix.setIdentityM(mRotationMatrix, 0);

        Matrix.translateM(mRotationMatrix, 0, 0, angleX2, 0);

        Matrix.rotateM(mRotationMatrix, 0, -angleY - headerTilt, 1f, 0, 0f);
        Matrix.rotateM(mRotationMatrix, 0, -angleX - angleX3, 0, 1.0f, 0);

        Matrix.multiplyMM(mMVPMatrix, 0, mViewMatrix, 0, mRotationMatrix, 0);
        Matrix.multiplyMM(mMVPMatrix, 0, mProjectionMatrix, 0, mMVPMatrix, 0);

        if (model != null) {
            model.diamondYaw = (float) Math.toRadians(angleX + angleX3);
            // The Swift mesh renderer applies the resting pitch itself.
            model.diamondPitch = (float) Math.toRadians(angleY + headerTilt);
            model.diamondRoll = (float) Math.toRadians(diamondRoll);
            model.diamondResolutionScale = diamondResolutionScale;
            model.diamondAppearance = diamondAppearance;
            model.night = night;
            model.gradientColor1 = color1;
            model.gradientColor2 = color2;
            ek4 ek4Var = this.nutFx;
            if (ek4Var != null) {
                float f5 = this.dt;
                float f6 = this.angleX + this.angleX3;
                float f7 = this.angleY;
                float f8 = this.angleX2;
                if (ek4Var.p != -1 || ek4Var.r != -1) {
                    int i4 = ek4Var.m;
                    boolean z = true;
                    int i = 0;
                    float f = 0.0f;
                    int c = 4;
                    Bitmap bitmap = null;
                    if (i4 == ek4Var.n) {
                        bitmap = null;
                    } else {
                        ek4Var.n = i4;
                        int[] iArr = new int[1];
                        GLES20.glGetIntegerv(GLES20.GL_ACTIVE_TEXTURE, iArr, 0);
                        GLES20.glActiveTexture(GLES20.GL_TEXTURE3);
                        int i6 = ek4Var.o;
                        if (i6 != 0) {
                            GLES20.glDeleteTextures(1, new int[]{i6}, 0);
                            ek4Var.o = 0;
                        }
                        if (i4 < 1 || i4 > 3) {
                            bitmap = null;
                        } else {
                            bitmap = Icon3D.getBitmapFromAsset(ek4Var.a, "models/opexgram_nut_pants_" + i4 + ".png");
                        }
                        if (bitmap != null) {
                            int[] iArr2 = new int[1];
                            GLES20.glGenTextures(1, iArr2, 0);
                            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, iArr2[0]);
                            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR_MIPMAP_LINEAR);
                            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);
                            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_CLAMP_TO_EDGE);
                            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_CLAMP_TO_EDGE);
                            GLUtils.texImage2D(GLES20.GL_TEXTURE_2D, 0, bitmap, 0);
                            GLES20.glGenerateMipmap(GLES20.GL_TEXTURE_2D);
                            bitmap.recycle();
                            ek4Var.o = iArr2[0];
                        } else {
                            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
                        }
                        GLES20.glActiveTexture(iArr[0]);
                    }
                    if (f5 > f) {
                        boolean z2 = ek4Var.j && f5 < 0.1f;
                        float min = Math.min(f5, 0.1f);
                        float f2;
                        float f3;
                        float f4;
                        if (z2) {
                            f2 = (-((float) Math.toRadians(f6 - ek4Var.g))) / min;
                            f3 = (-((float) Math.toRadians(f7 - ek4Var.h))) / min;
                            f4 = (f8 - ek4Var.i) / min;
                        } else {
                            f2 = f;
                            f3 = f2;
                            f4 = f3;
                        }
                        ek4Var.g = f6;
                        ek4Var.h = f7;
                        ek4Var.i = f8;
                        for (int i8 = 0; i8 < 2; i8++) {
                            float f9 = f2 * (-12.0f);
                            float f10 = ((-f3) * (-12.0f)) + f4;
                            float f11 = ((-14.5f) * f3) - ((i8 == 0 ? -6.8f : 6.8f) * f2);
                            int i9 = i8 * 3;
                            if (z2) {
                                float[] fArr2 = ek4Var.c;
                                float f12 = fArr2[i9];
                                float[] fArr3 = ek4Var.d;
                                fArr2[i9] = f12 - ((f9 - fArr3[i9]) * 0.45f);
                                int i11 = i9 + 1;
                                fArr2[i11] = fArr2[i11] - ((f10 - fArr3[i11]) * 0.45f);
                                int i12 = i9 + 2;
                                fArr2[i12] = fArr2[i12] - ((f11 - fArr3[i12]) * 0.45f);
                            }
                            float[] fArr4 = ek4Var.d;
                            fArr4[i9] = f9;
                            fArr4[i9 + 1] = f10;
                            fArr4[i9 + 2] = f11;
                        }
                        ek4Var.j = z;
                        synchronized (ek4Var) {
                            int i14 = ek4Var.k;
                            if (i14 >= 0) {
                                int i15 = i14 * 3;
                                int i16 = (1 - i14) * 3;
                                float f13 = i14 == 0 ? -9.0f : 9.0f;
                                float[] fArr5 = ek4Var.c;
                                int i17 = i15 + 2;
                                fArr5[i17] = fArr5[i17] + 48.0f;
                                fArr5[i15] = fArr5[i15] + f13;
                                int i18 = i16 + 2;
                                fArr5[i18] = fArr5[i18] + 14.400001f;
                                fArr5[i16] = (f13 * 0.3f) + fArr5[i16];
                                ek4Var.e[i14] = f;
                                ek4Var.f[i14] = ek4Var.l;
                                ek4Var.k = -1;
                            }
                        }
                        float f14 = f2 * f2 * 0.6f;
                        float f15 = min;
                        while (f15 > f) {
                            float min2 = Math.min(f15, 0.008333334f);
                            f15 -= min2;
                            for (int i19 = 0; i19 < 2; i19++) {
                                float f16 = (float) (ek4.u[i19] * 6.283185307179586d);
                                float f17 = f16 * f16;
                                float f18 = f16 * 0.26f;
                                float f19 = i19 == 0 ? -6.8f : 6.8f;
                                int i20 = i19 * 3;
                                for (int i21 = 0; i21 < 3; i21++) {
                                    float f20 = i21 == 0 ? f14 * f19 : i21 == 2 ? f14 * (-12.0f) : f;
                                    float[] fArr6 = ek4Var.c;
                                    int i23 = i20 + i21;
                                    float f21 = fArr6[i23];
                                    float[] fArr7 = ek4Var.b;
                                    float f22 = (((((-f17) * fArr7[i23]) - (f18 * f21)) + f20) * min2) + f21;
                                    fArr6[i23] = f22;
                                    fArr7[i23] = (f22 * min2) + fArr7[i23];
                                }
                                float[] fArr8 = ek4Var.b;
                                float f23 = fArr8[i20];
                                float f24 = fArr8[i20 + 1];
                                float f25 = fArr8[i20 + 2];
                                float sqrt = (float) Math.sqrt((f25 * f25) + (f24 * f24) + (f23 * f23));
                                if (sqrt > 2.6f) {
                                    float f26 = 2.6f / sqrt;
                                    for (int i24 = 0; i24 < 3; i24++) {
                                        float[] fArr9 = ek4Var.b;
                                        int i25 = i20 + i24;
                                        fArr9[i25] = fArr9[i25] * f26;
                                        float[] fArr10 = ek4Var.c;
                                        fArr10[i25] = fArr10[i25] * 0.5f;
                                    }
                                }
                            }
                        }
                        for (int i26 = 0; i26 < 2; i26++) {
                            float[] fArr11 = ek4Var.e;
                            float f27 = fArr11[i26];
                            if (f27 >= f) {
                                float f28 = f27 + min;
                                fArr11[i26] = f28;
                                if (f28 > 2.75f) {
                                    fArr11[i26] = -1.0f;
                                }
                            }
                        }
                    }
                    float[] fArr12 = ek4Var.b;
                    GLES20.glUniform3f(ek4Var.p, fArr12[0], fArr12[1], fArr12[2]);
                    float[] fArr13 = ek4Var.b;
                    GLES20.glUniform3f(ek4Var.q, fArr13[3], fArr13[4], fArr13[5]);
                    float a = ek4Var.a(0);
                    float a2 = ek4Var.a(1);
                    float[] fArr14 = ek4Var.f;
                    GLES20.glUniform4f(ek4Var.r, a, a2, fArr14[0], fArr14[1]);
                    GLES20.glUniform1f(ek4Var.s, ek4Var.o != 0 ? 1.0f : f);
                    GLES20.glUniform1f(ek4Var.t, (ek4Var.o == 0 || ek4Var.n != 3) ? f : 1.0f);
                }
            }
            model.draw(mMVPMatrix, mRotationMatrix, mWidth, mHeight, gradientStartX, gradientScaleX, gradientStartY, gradientScaleY, white, golden, dt);
        }
    }

    public void onSurfaceChanged(GL10 glUnused, int width, int height) {
        mWidth = width;
        mHeight = height;

        GLES20.glViewport(0, 0, mWidth, mHeight);
        float aspect = (float) width / height;

        final float fov;
        if (type == TYPE_DIAMOND) {
            fov = 12;
        } else {
            fov = 53.13f;
        }
        Matrix.perspectiveM(mProjectionMatrix, 0, fov, aspect, Z_NEAR, Z_FAR);
    }

    public void setBackground(Bitmap gradientTextureBitmap) {
        if (model != null) {
            model.setBackground(gradientTextureBitmap);
        }
        backgroundBitmap = gradientTextureBitmap;
    }

    public void updateColors() {
        night = forceNight || ColorUtils.calculateLuminance(Theme.getColor(Theme.key_dialogBackground)) < 0.5f;
        color1 = ColorUtils.blendARGB(Theme.getColor(colorKey1), Theme.getColor(goldenColorKey1), golden);
        color2 = ColorUtils.blendARGB(Theme.getColor(colorKey2), Theme.getColor(goldenColorKey2), golden);
        isDarkBackground = style == DIALOG_STYLE && ColorUtils.calculateLuminance(Theme.getColor(Theme.key_dialogBackground)) < 0.5f;
    }
}

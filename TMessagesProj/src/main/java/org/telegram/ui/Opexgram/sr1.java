package org.telegram.ui.Opexgram;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;

public final class sr1 implements ov6, qo, ke6, yu3, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final /* synthetic */ xr1 a;

    public sr1(xr1 xr1Var) {
        this.a = xr1Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        xr1 xr1Var = this.a;
        zr0 zr0Var = xr1Var.s0;
        if (zr0Var != null) {
            zr0Var.execute(new b01((Object) this, (Object) surfaceTexture, i, i2, (byte) 1));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        xr1Var.i1(surface);
        xr1Var.U = surface;
        xr1Var.X0(i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        xr1 xr1Var = this.a;
        ArrayList arrayList = xr1Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((dv6) obj).onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        zr0 zr0Var = xr1Var.s0;
        if (zr0Var != null) {
            zr0Var.execute(new mn1(this, surfaceTexture));
            return true;
        }
        xr1Var.i1(null);
        xr1Var.X0(0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        xr1 xr1Var = this.a;
        zr0 zr0Var = xr1Var.s0;
        if (zr0Var != null) {
            zr0Var.execute(new bj(this, surfaceTexture, i, i2));
        } else {
            xr1Var.X0(i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        xr1 xr1Var = this.a;
        zr0 zr0Var = xr1Var.s0;
        if (zr0Var != null) {
            zr0Var.execute(new uk1(this, surfaceTexture, (byte) 9));
            return;
        }
        ArrayList arrayList = xr1Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((dv6) obj).onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.X0(i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        xr1 xr1Var = this.a;
        if (xr1Var.W) {
            xr1Var.i1(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        xr1 xr1Var = this.a;
        if (xr1Var.W) {
            xr1Var.i1(null);
        }
        xr1Var.X0(0, 0);
    }
}

package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;

public final class r88 extends AsyncTask {
    public static final y03 c = new y03("FetchBitmapTask", null);
    public final rr8 a;
    public final wv0 b;

    public r88(Context context, int i, int i2, wv0 wv0Var) {
        rr8 rr8Var;
        this.b = wv0Var;
        Context applicationContext = context.getApplicationContext();
        if7 if7Var = new if7(this);
        y03 y03Var = hg7.a;
        try {
            dh7 b = hg7.b(applicationContext.getApplicationContext());
            p44 p44Var = new p44(applicationContext.getApplicationContext());
            Parcel r = b.r(b.p(), 8);
            int readInt = r.readInt();
            r.recycle();
            rr8Var = readInt >= 233700000 ? b.B(p44Var, new p44(this), if7Var, i, i2) : b.A(new p44(this), if7Var, i, i2);
        } catch (RemoteException | ew3 e) {
            hg7.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", dh7.class.getSimpleName());
            rr8Var = null;
        }
        this.a = rr8Var;
    }

    public static void a(r88 task, Object[] progress) {
        task.publishProgress(progress);
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        rr8 rr8Var;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (rr8Var = this.a) != null) {
            try {
                vf8 vf8Var = (vf8) rr8Var;
                Parcel p = vf8Var.p();
                wp7.c(p, uri);
                Parcel r = CastSdkAdapter.query(vf8Var, p, 1);
                Bitmap bitmap = (Bitmap) wp7.a(r, Bitmap.CREATOR);
                r.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", rr8.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        wv0 wv0Var = this.b;
        if (wv0Var != null) {
            oe7 oe7Var = (oe7) wv0Var.e;
            if (oe7Var != null) {
                oe7Var.c(bitmap);
            }
            wv0Var.d = null;
        }
    }
}

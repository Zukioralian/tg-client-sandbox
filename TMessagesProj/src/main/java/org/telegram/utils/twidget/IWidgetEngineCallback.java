package org.telegram.utils.twidget;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes4.dex */
public interface IWidgetEngineCallback extends IInterface {

    public static abstract class Stub extends Binder implements IWidgetEngineCallback {

        private static class Proxy implements IWidgetEngineCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // org.telegram.utils.twidget.IWidgetEngineCallback
            public byte[] canvasRead(int i, int i2, int i3, int i4, int i5) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngineCallback");
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    obtain.writeInt(i4);
                    obtain.writeInt(i5);
                    this.mRemote.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createByteArray();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngineCallback
            public void canvasRelease(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngineCallback");
                    obtain.writeInt(i);
                    this.mRemote.transact(13, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngineCallback
            public void canvasRun(int i, int i2, int i3, int[] iArr) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngineCallback");
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    obtain.writeIntArray(iArr);
                    this.mRemote.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngineCallback
            public float[] defineFont(int i, byte[] bArr, float f, int i2, boolean z, byte[] bArr2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngineCallback");
                    obtain.writeInt(i);
                    obtain.writeByteArray(bArr);
                    obtain.writeFloat(f);
                    obtain.writeInt(i2);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeByteArray(bArr2);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createFloatArray();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngineCallback
            public void defineImage(int i, int i2, int i3, byte[] bArr) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngineCallback");
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    obtain.writeByteArray(bArr);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngineCallback
            public void deleteFont(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngineCallback");
                    obtain.writeInt(i);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngineCallback
            public void part(byte[] bArr) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngineCallback");
                    obtain.writeByteArray(bArr);
                    this.mRemote.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngineCallback
            public void record(byte[] bArr, byte[] bArr2, double d, int i, int i2, float f, float f2, int i3, int i4) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngineCallback");
                    obtain.writeByteArray(bArr);
                    obtain.writeByteArray(bArr2);
                    obtain.writeDouble(d);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeFloat(f);
                    obtain.writeFloat(f2);
                    obtain.writeInt(i3);
                    obtain.writeInt(i4);
                    this.mRemote.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngineCallback
            public void recordLayer(int i, int i2, byte[] bArr) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngineCallback");
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeByteArray(bArr);
                    this.mRemote.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngineCallback
            public void selectableText(byte[] bArr) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngineCallback");
                    obtain.writeByteArray(bArr);
                    this.mRemote.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngineCallback
            public void signal(int i, byte[] bArr) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngineCallback");
                    obtain.writeInt(i);
                    obtain.writeByteArray(bArr);
                    this.mRemote.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngineCallback
            public void state(int i, float f) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngineCallback");
                    obtain.writeInt(i);
                    obtain.writeFloat(f);
                    this.mRemote.transact(10, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngineCallback
            public float textWidth(int i, byte[] bArr) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngineCallback");
                    obtain.writeInt(i);
                    obtain.writeByteArray(bArr);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readFloat();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "org.telegram.utils.twidget.IWidgetEngineCallback");
        }

        public static IWidgetEngineCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("org.telegram.utils.twidget.IWidgetEngineCallback");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IWidgetEngineCallback)) ? new Proxy(iBinder) : (IWidgetEngineCallback) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("org.telegram.utils.twidget.IWidgetEngineCallback");
            }
            if (i == 1598968902) {
                parcel2.writeString("org.telegram.utils.twidget.IWidgetEngineCallback");
                return true;
            }
            switch (i) {
                case 1:
                    float[] defineFont = defineFont(parcel.readInt(), parcel.createByteArray(), parcel.readFloat(), parcel.readInt(), parcel.readInt() != 0, parcel.createByteArray());
                    parcel2.writeNoException();
                    parcel2.writeFloatArray(defineFont);
                    return true;
                case 2:
                    float textWidth = textWidth(parcel.readInt(), parcel.createByteArray());
                    parcel2.writeNoException();
                    parcel2.writeFloat(textWidth);
                    return true;
                case 3:
                    deleteFont(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 4:
                    defineImage(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.createByteArray());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    part(parcel.createByteArray());
                    parcel2.writeNoException();
                    return true;
                case 6:
                    record(parcel.createByteArray(), parcel.createByteArray(), parcel.readDouble(), parcel.readInt(), parcel.readInt(), parcel.readFloat(), parcel.readFloat(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 7:
                    recordLayer(parcel.readInt(), parcel.readInt(), parcel.createByteArray());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    selectableText(parcel.createByteArray());
                    parcel2.writeNoException();
                    return true;
                case 9:
                    signal(parcel.readInt(), parcel.createByteArray());
                    parcel2.writeNoException();
                    return true;
                case 10:
                    state(parcel.readInt(), parcel.readFloat());
                    return true;
                case 11:
                    canvasRun(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.createIntArray());
                    parcel2.writeNoException();
                    return true;
                case 12:
                    byte[] canvasRead = canvasRead(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeByteArray(canvasRead);
                    return true;
                case 13:
                    canvasRelease(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    byte[] canvasRead(int i, int i2, int i3, int i4, int i5);

    void canvasRelease(int i);

    void canvasRun(int i, int i2, int i3, int[] iArr);

    float[] defineFont(int i, byte[] bArr, float f, int i2, boolean z, byte[] bArr2);

    void defineImage(int i, int i2, int i3, byte[] bArr);

    void deleteFont(int i);

    void part(byte[] bArr);

    void record(byte[] bArr, byte[] bArr2, double d, int i, int i2, float f, float f2, int i3, int i4);

    void recordLayer(int i, int i2, byte[] bArr);

    void selectableText(byte[] bArr);

    void signal(int i, byte[] bArr);

    void state(int i, float f);

    float textWidth(int i, byte[] bArr);
}

package org.telegram.utils.twidget;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import org.telegram.utils.twidget.IWidgetEngineCallback;

/* loaded from: classes4.dex */
public interface IWidgetEngine extends IInterface {

    public static abstract class Stub extends Binder implements IWidgetEngine {

        private static class Proxy implements IWidgetEngine {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // org.telegram.utils.twidget.IWidgetEngine
            public void answerRequest(long j, long j2, int i, byte[] bArr) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngine");
                    obtain.writeLong(j);
                    obtain.writeLong(j2);
                    obtain.writeInt(i);
                    obtain.writeByteArray(bArr);
                    this.mRemote.transact(8, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // org.telegram.utils.twidget.IWidgetEngine
            public long create(byte[] bArr, byte[] bArr2, float f, float f2, int i, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, boolean z, IWidgetEngineCallback iWidgetEngineCallback) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngine");
                    obtain.writeByteArray(bArr);
                    obtain.writeByteArray(bArr2);
                    obtain.writeFloat(f);
                    obtain.writeFloat(f2);
                    obtain.writeInt(i);
                    obtain.writeByteArray(bArr3);
                    obtain.writeByteArray(bArr4);
                    obtain.writeByteArray(bArr5);
                    obtain.writeByteArray(bArr6);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeStrongInterface(iWidgetEngineCallback);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readLong();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngine
            public void data(long j, byte[] bArr) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngine");
                    obtain.writeLong(j);
                    obtain.writeByteArray(bArr);
                    this.mRemote.transact(6, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngine
            public void debug(boolean z, boolean z2, byte[] bArr) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngine");
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeInt(z2 ? 1 : 0);
                    obtain.writeByteArray(bArr);
                    this.mRemote.transact(15, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngine
            public void destroy(long j) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngine");
                    obtain.writeLong(j);
                    this.mRemote.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngine
            public void files(IBinder iBinder) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngine");
                    obtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(14, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngine
            public void hover(long j, int i, float f, float f2, int i2) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngine");
                    obtain.writeLong(j);
                    obtain.writeInt(i);
                    obtain.writeFloat(f);
                    obtain.writeFloat(f2);
                    obtain.writeInt(i2);
                    this.mRemote.transact(12, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngine
            public void repaint(long j) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngine");
                    obtain.writeLong(j);
                    this.mRemote.transact(9, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngine
            public void safeArea(long j, byte[] bArr) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngine");
                    obtain.writeLong(j);
                    obtain.writeByteArray(bArr);
                    this.mRemote.transact(7, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngine
            public void theme(long j, byte[] bArr) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngine");
                    obtain.writeLong(j);
                    obtain.writeByteArray(bArr);
                    this.mRemote.transact(4, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngine
            public void tick(long j, float f, boolean z, boolean z2, boolean z3) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngine");
                    obtain.writeLong(j);
                    obtain.writeFloat(f);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeInt(z2 ? 1 : 0);
                    obtain.writeInt(z3 ? 1 : 0);
                    this.mRemote.transact(10, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngine
            public void touch(long j, int i, float f, float f2, int i2, boolean z, boolean z2, int i3, int i4) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngine");
                    obtain.writeLong(j);
                    obtain.writeInt(i);
                    obtain.writeFloat(f);
                    obtain.writeFloat(f2);
                    obtain.writeInt(i2);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeInt(z2 ? 1 : 0);
                    obtain.writeInt(i3);
                    obtain.writeInt(i4);
                    this.mRemote.transact(11, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngine
            public void visible(long j, boolean z) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngine");
                    obtain.writeLong(j);
                    obtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngine
            public void warmup() {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngine");
                    this.mRemote.transact(13, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // org.telegram.utils.twidget.IWidgetEngine
            public void width(long j, float f) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.telegram.utils.twidget.IWidgetEngine");
                    obtain.writeLong(j);
                    obtain.writeFloat(f);
                    this.mRemote.transact(5, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "org.telegram.utils.twidget.IWidgetEngine");
        }

        public static IWidgetEngine asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("org.telegram.utils.twidget.IWidgetEngine");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IWidgetEngine)) ? new Proxy(iBinder) : (IWidgetEngine) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            Parcel parcel3;
            if (i < 1 || i > 16777215) {
                parcel3 = parcel;
            } else {
                parcel3 = parcel;
                parcel3.enforceInterface("org.telegram.utils.twidget.IWidgetEngine");
            }
            if (i == 1598968902) {
                parcel2.writeString("org.telegram.utils.twidget.IWidgetEngine");
                return true;
            }
            switch (i) {
                case 1:
                    long create = create(parcel.createByteArray(), parcel.createByteArray(), parcel.readFloat(), parcel.readFloat(), parcel.readInt(), parcel.createByteArray(), parcel.createByteArray(), parcel.createByteArray(), parcel.createByteArray(), parcel.readInt() != 0, IWidgetEngineCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeLong(create);
                    return true;
                case 2:
                    destroy(parcel.readLong());
                    return true;
                case 3:
                    boolean z = false;
                    long readLong = parcel.readLong();
                    if (parcel.readInt() != 0) {
                        z = true;
                    }
                    visible(readLong, z);
                    return true;
                case 4:
                    theme(parcel.readLong(), parcel.createByteArray());
                    return true;
                case 5:
                    width(parcel.readLong(), parcel.readFloat());
                    return true;
                case 6:
                    data(parcel.readLong(), parcel.createByteArray());
                    return true;
                case 7:
                    safeArea(parcel.readLong(), parcel.createByteArray());
                    return true;
                case 8:
                    answerRequest(parcel.readLong(), parcel.readLong(), parcel.readInt(), parcel.createByteArray());
                    return true;
                case 9:
                    repaint(parcel.readLong());
                    return true;
                case 10:
                    tick(parcel.readLong(), parcel.readFloat(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0);
                    return true;
                case 11:
                    touch(parcel.readLong(), parcel.readInt(), parcel.readFloat(), parcel.readFloat(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt(), parcel.readInt());
                    return true;
                case 12:
                    hover(parcel3.readLong(), parcel.readInt(), parcel.readFloat(), parcel.readFloat(), parcel.readInt());
                    return true;
                case 13:
                    warmup();
                    return true;
                case 14:
                    files(parcel3.readStrongBinder());
                    parcel2.writeNoException();
                    return true;
                case 15:
                    debug(parcel3.readInt() != 0, parcel3.readInt() != 0, parcel3.createByteArray());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void answerRequest(long j, long j2, int i, byte[] bArr);

    long create(byte[] bArr, byte[] bArr2, float f, float f2, int i, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, boolean z, IWidgetEngineCallback iWidgetEngineCallback);

    void data(long j, byte[] bArr);

    void debug(boolean z, boolean z2, byte[] bArr);

    void destroy(long j);

    void files(IBinder iBinder);

    void hover(long j, int i, float f, float f2, int i2);

    void repaint(long j);

    void safeArea(long j, byte[] bArr);

    void theme(long j, byte[] bArr);

    void tick(long j, float f, boolean z, boolean z2, boolean z3);

    void touch(long j, int i, float f, float f2, int i2, boolean z, boolean z2, int i3, int i4);

    void visible(long j, boolean z);

    void warmup();

    void width(long j, float f);
}

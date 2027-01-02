package org.telegram.ui.Opexgram;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

public final class w7 extends Handler {
    public final /* synthetic */ byte a = 0;
    public WeakReference b;

    public w7(wa5 wa5Var) {
        this.b = new WeakReference(wa5Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        sg3 sg3Var;
        switch (this.a) {
            case 0:
                int i = message.what;
                if (i != -3 && i != -2 && i != -1) {
                    if (i == 1) {
                        ((DialogInterface) message.obj).dismiss();
                        break;
                    }
                } else {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.b.get(), message.what);
                    break;
                }
                break;
            default:
                wa5 wa5Var = (wa5) this.b.get();
                if (wa5Var != null) {
                    SparseArray sparseArray = wa5Var.l;
                    cb5 cb5Var = wa5Var.n;
                    ArrayList arrayList = cb5Var.r;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    xa5 xa5Var = null;
                    xa5 xa5Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == wa5Var.h) {
                                wa5Var.h = 0;
                                if (cb5Var.v == wa5Var) {
                                    cb5Var.q();
                                }
                            }
                            if (((za5) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                za5.a(null, null);
                                break;
                            }
                            break;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (wa5Var.f == 0 && i3 == wa5Var.h && i4 >= 1) {
                                    wa5Var.h = 0;
                                    wa5Var.f = i4;
                                    q02 a = q02.a(bundle);
                                    if (cb5Var.v == wa5Var) {
                                        cb5Var.g(a);
                                    }
                                    if (cb5Var.v == wa5Var) {
                                        cb5Var.w = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((xa5) arrayList.get(i5)).b(cb5Var.v);
                                            i5++;
                                        }
                                        zf3 zf3Var = (zf3) cb5Var.h;
                                        if (zf3Var != null) {
                                            wa5 wa5Var2 = cb5Var.v;
                                            int i6 = wa5Var2.d;
                                            wa5Var2.d = i6 + 1;
                                            wa5Var2.b(10, i6, 0, zf3Var.a, null);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 3:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle2 = (Bundle) obj;
                                za5 za5Var = (za5) sparseArray.get(i3);
                                if (za5Var != null) {
                                    sparseArray.remove(i3);
                                    za5Var.b(bundle2);
                                    break;
                                }
                            }
                            break;
                        case 4:
                            if (obj == null || (obj instanceof Bundle)) {
                                String string = peekData != null ? peekData.getString("error") : null;
                                Bundle bundle3 = (Bundle) obj;
                                if (((za5) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    za5.a(string, bundle3);
                                    break;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (wa5Var.f != 0) {
                                    q02 a2 = q02.a(bundle4);
                                    if (cb5Var.v == wa5Var) {
                                        cb5Var.g(a2);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 6:
                            if (!(obj instanceof Bundle)) {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            } else {
                                Bundle bundle5 = (Bundle) obj;
                                za5 za5Var2 = (za5) sparseArray.get(i3);
                                if (!bundle5.containsKey("routeId")) {
                                    za5Var2.getClass();
                                    za5.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                } else {
                                    sparseArray.remove(i3);
                                    za5Var2.b(bundle5);
                                    break;
                                }
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (wa5Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    xf3 xf3Var = bundle7 != null ? new xf3(bundle7) : null;
                                    ArrayList parcelableArrayList = bundle6.getParcelableArrayList("dynamicRoutes");
                                    ArrayList arrayList2 = new ArrayList();
                                    int size2 = parcelableArrayList.size();
                                    int i7 = 0;
                                    while (i7 < size2) {
                                        Object obj2 = parcelableArrayList.get(i7);
                                        i7++;
                                        Bundle bundle8 = (Bundle) obj2;
                                        if (bundle8 == null) {
                                            sg3Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            sg3Var = new sg3(bundle9 != null ? new xf3(bundle9) : null, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(sg3Var);
                                    }
                                    if (cb5Var.v == wa5Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                xa5 xa5Var3 = (xa5) obj3;
                                                if (xa5Var3.a() == i4) {
                                                    xa5Var2 = xa5Var3;
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                        if (xa5Var2 instanceof ab5) {
                                            ((ab5) xa5Var2).l(xf3Var, arrayList2);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 8:
                            if (cb5Var.v == wa5Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        xa5 xa5Var4 = (xa5) obj4;
                                        if (xa5Var4.a() == i4) {
                                            xa5Var = xa5Var4;
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                                gs4 gs4Var = cb5Var.x;
                                if (gs4Var != null && (xa5Var instanceof ug3)) {
                                    ug3 ug3Var = (ug3) xa5Var;
                                    a82 a82Var = (a82) ((vf1) gs4Var.b).c;
                                    if (a82Var.e == ug3Var) {
                                        a82Var.i(a82Var.c(), 2);
                                    }
                                }
                                arrayList.remove(xa5Var);
                                xa5Var.c();
                                cb5Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = cb5.y;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ w7() {
    }
}

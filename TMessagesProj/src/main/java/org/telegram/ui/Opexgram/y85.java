package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

public final class y85 implements nu2 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ y85(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nu2
    public final void b(qu2 qu2Var, gu2 gu2Var) {
        View view;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yj5 yj5Var = (yj5) obj;
                if (gu2Var != gu2.ON_CREATE) {
                    gk3.d("Next event must be ON_CREATE");
                    return;
                }
                qu2Var.getLifecycle().b(this);
                Bundle a = yj5Var.getSavedStateRegistry().a("androidx.savedstate.Restarter");
                if (a != null) {
                    ArrayList<String> stringArrayList = a.getStringArrayList("classes_to_restore");
                    if (stringArrayList == null) {
                        le6.f("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    int size = stringArrayList.size();
                    int i = 0;
                    while (i < size) {
                        String str = stringArrayList.get(i);
                        i++;
                        String str2 = str;
                        try {
                            Class<? extends uj5> asSubclass = Class.forName(str2, false, y85.class.getClassLoader()).asSubclass(uj5.class);
                            asSubclass.getClass();
                            try {
                                Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                declaredConstructor.setAccessible(true);
                                try {
                                    Object newInstance = declaredConstructor.newInstance(null);
                                    newInstance.getClass();
                                    vw6 viewModelStore = ((ww6) yj5Var).getViewModelStore();
                                    wj5 savedStateRegistry = yj5Var.getSavedStateRegistry();
                                    viewModelStore.getClass();
                                    LinkedHashMap linkedHashMap = viewModelStore.a;
                                    Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                    while (it.hasNext()) {
                                        String str3 = (String) it.next();
                                        str3.getClass();
                                        sw6 sw6Var = (sw6) linkedHashMap.get(str3);
                                        sw6Var.getClass();
                                        kt8.a(sw6Var, savedStateRegistry, yj5Var.getLifecycle());
                                    }
                                    if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                        savedStateRegistry.d();
                                    }
                                } catch (Exception e) {
                                    le6.g(yz4.j("Failed to instantiate ", str2), e);
                                    return;
                                }
                            } catch (NoSuchMethodException e2) {
                                throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                            }
                        } catch (ClassNotFoundException e3) {
                            le6.g(x93.j("Class ", str2, " wasn't found"), e3);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                if (gu2Var != gu2.ON_STOP || (view = ((m12) obj).mView) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
                return;
            case 2:
                s52[] s52VarArr = (s52[]) obj;
                if (s52VarArr.length > 0) {
                    s52 s52Var = s52VarArr[0];
                    throw null;
                }
                if (s52VarArr.length <= 0) {
                    return;
                }
                s52 s52Var2 = s52VarArr[0];
                throw null;
            default:
                if (gu2Var == gu2.ON_CREATE) {
                    qu2Var.getLifecycle().b(this);
                    ((rj5) obj).a();
                    return;
                } else {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + gu2Var).toString());
                }
        }
    }
}

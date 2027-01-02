package org.telegram.ui.Opexgram;

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public abstract class k44 {
    public static final Logger a = Logger.getLogger(k44.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(qa1.class);
        hashSet.add(ji5.class);
        hashSet.add(lu.class);
        hashSet.add(ps1.class);
        hashSet.add(j44.class);
        hashSet.add(m35.class);
        hashSet.add(zo.class);
        hashSet.add(qs1.class);
        hashSet.add(rm1.class);
        hashSet.add(ha1.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            pf1 pf1Var = (pf1) cls.getAnnotation(pf1.class);
            int[] tags = pf1Var.tags();
            int objectTypeIndication = pf1Var.objectTypeIndication();
            Map map = (Map) b.get(Integer.valueOf(objectTypeIndication));
            if (map == null) {
                map = new HashMap();
            }
            for (int i : tags) {
                map.put(Integer.valueOf(i), cls);
            }
            b.put(Integer.valueOf(objectTypeIndication), map);
        }
    }

    public static lu a(int i, ByteBuffer byteBuffer) {
        lu pr6Var;
        int i2 = cs8.i(byteBuffer);
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = b;
        Map map = (Map) hashMap.get(valueOf);
        if (map == null) {
            map = (Map) hashMap.get(-1);
        }
        Class cls = (Class) map.get(Integer.valueOf(i2));
        Logger logger = a;
        if (cls == null || cls.isInterface() || Modifier.isAbstract(cls.getModifiers())) {
            logger.warning("No ObjectDescriptor found for objectTypeIndication " + Integer.toHexString(i) + " and tag " + Integer.toHexString(i2) + " found: " + cls);
            pr6Var = new pr6();
        } else {
            try {
                pr6Var = (lu) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                le6.i(e);
                return null;
            }
        }
        pr6Var.a = i2;
        int a2 = cs8.a(byteBuffer.get());
        pr6Var.b = a2 & 127;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = cs8.a(byteBuffer.get());
            i3++;
            pr6Var.b = (pr6Var.b << 7) | (a2 & 127);
        }
        pr6Var.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(pr6Var.b);
        pr6Var.b(slice);
        byteBuffer.position(byteBuffer.position() + pr6Var.b);
        return pr6Var;
    }
}

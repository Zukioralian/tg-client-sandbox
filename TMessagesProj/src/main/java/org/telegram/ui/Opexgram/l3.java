package org.telegram.ui.Opexgram;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.window.OnBackInvokedDispatcher;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;

public abstract class l3 {
    public static yk4 a(ActionBarPopupWindow actionBarPopupWindow) {
        View contentView = actionBarPopupWindow.getContentView();
        OnBackInvokedDispatcher findOnBackInvokedDispatcher = contentView.getRootView().findOnBackInvokedDispatcher();
        if (findOnBackInvokedDispatcher == null) {
            return null;
        }
        yk4 yk4Var = new yk4(actionBarPopupWindow, contentView, findOnBackInvokedDispatcher);
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(1000000, yk4Var);
        return yk4Var;
    }

    public static im b(AudioManager audioManager, fm fmVar, sj2 sj2Var, List list) {
        List<AudioProfile> directProfilesForAttributes = audioManager.getDirectProfilesForAttributes(fmVar.b());
        HashMap hashMap = new HashMap();
        hashMap.put(2, new HashSet(wr8.a(12)));
        for (int i = 0; i < directProfilesForAttributes.size(); i++) {
            AudioProfile audioProfile = directProfilesForAttributes.get(i);
            if (audioProfile.getEncapsulationType() != 1) {
                int format = audioProfile.getFormat();
                if (et6.N(format) || im.h.containsKey(Integer.valueOf(format))) {
                    if (hashMap.containsKey(Integer.valueOf(format))) {
                        Set set = (Set) hashMap.get(Integer.valueOf(format));
                        set.getClass();
                        set.addAll(wr8.a(audioProfile.getChannelMasks()));
                    } else {
                        hashMap.put(Integer.valueOf(format), new HashSet(wr8.a(audioProfile.getChannelMasks())));
                    }
                }
            }
        }
        pj2 p = sj2.p();
        for (Map.Entry entry : ((Map<?, ?>) hashMap).entrySet()) {
            p.c(new hm(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
        }
        return new im(p.f(), sj2Var, list);
    }

    public static AudioDeviceInfo c(AudioManager audioManager, fm fmVar) {
        audioManager.getClass();
        List<AudioDeviceInfo> audioDevicesForAttributes = audioManager.getAudioDevicesForAttributes(fmVar.b());
        if (audioDevicesForAttributes.isEmpty()) {
            return null;
        }
        return audioDevicesForAttributes.get(0);
    }

    public static Object d(Bundle bundle) {
        return bundle.getParcelable("RESULT_DATA", Intent.class);
    }

    public static String e(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    public static boolean f(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    public static void g(ShortcutInfo.Builder builder) {
        builder.setExcludedFromSurfaces(0);
    }
}

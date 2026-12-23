package org.telegram.ui.Opexgram;

import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.service.chooser.ChooserTarget;
import android.service.chooser.ChooserTargetService;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class OpexgramChooserTargetService extends ChooserTargetService {
    @Override
    public final List<ChooserTarget> onGetChooserTargets(ComponentName componentName, IntentFilter intentFilter) {
        Context context = getApplicationContext();
        if (fm7.a == null) {
            synchronized (fm7.b) {
                if (fm7.a == null) {
                    fm7.a = fm7.c(context);
                }
            }
        }
        ArrayList definitions = fm7.a;
        ArrayList matching = new ArrayList();
        int size = definitions.size();
        for (int index = 0; index < size;) {
            dt5 target = (dt5) definitions.get(index++);
            if (target.b.equals(componentName.getClassName())) {
                for (ct5 data : target.a) {
                    if (intentFilter.hasDataType(data.a)) {
                        matching.add(target);
                        break;
                    }
                }
            }
        }
        if (matching.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        OpexgramShortcutInfoCompatSaver saver = OpexgramShortcutInfoCompatSaver.getInstance(context);
        List<qu5> shortcuts;
        try {
            shortcuts = saver.b();
        } catch (Exception exception) {
            Log.e("ChooserServiceCompat", "Failed to retrieve shortcuts: ", exception);
            return Collections.EMPTY_LIST;
        }
        if (shortcuts == null || shortcuts.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList candidates = new ArrayList();
        for (qu5 shortcut : shortcuts) {
            int count = matching.size();
            for (int index = 0; index < count;) {
                dt5 target = (dt5) matching.get(index++);
                if (shortcut.j.containsAll(Arrays.asList(target.c))) {
                    candidates.add(new at0(shortcut, new ComponentName(context.getPackageName(), target.b)));
                    break;
                }
            }
        }
        if (candidates.isEmpty()) {
            return new ArrayList();
        }
        Collections.sort(candidates);
        ArrayList<ChooserTarget> results = new ArrayList<>();
        int rank = ((at0) candidates.get(0)).a.m;
        int count = candidates.size();
        float score = 1.0f;
        for (int index = 0; index < count;) {
            at0 candidate = (at0) candidates.get(index++);
            qu5 shortcut = candidate.a;
            IconCompat icon;
            try {
                icon = saver.g(shortcut.b);
            } catch (Exception exception) {
                Log.e("ChooserServiceCompat", "Failed to retrieve shortcut icon: ", exception);
                icon = null;
            }
            Bundle extras = new Bundle();
            extras.putString("android.intent.extra.shortcut.ID", shortcut.b);
            int nextRank = shortcut.m;
            if (rank != nextRank) {
                score -= 0.01f;
                rank = nextRank;
            }
            results.add(new ChooserTarget(shortcut.e, icon != null ? icon.toIcon(null) : null,
                    score, candidate.b, extras));
        }
        return results;
    }
}

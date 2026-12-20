package org.telegram.ui.Opexgram;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import java.io.File;

public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent != null) {
            String action = intent.getAction();
            if ("action.INSTALL_PROFILE".equals(action)) {
                vl7.b(context, new p7((byte) 1), new w72(this, (byte) 24), true);
                return;
            }
            if ("action.SKIP_FILE".equals(action)) {
                Bundle extras2 = intent.getExtras();
                if (extras2 != null) {
                    String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                    if (!"WRITE_SKIP_FILE".equals(string)) {
                        if ("DELETE_SKIP_FILE".equals(string)) {
                            new File(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                            Log.d("ProfileInstaller", "RESULT_DELETE_SKIP_FILE_SUCCESS");
                            setResultCode(11);
                            return;
                        }
                        return;
                    }
                    w72 w72Var = new w72(this, (byte) 24);
                    try {
                        vl7.a(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                        w72Var.h(10, null);
                        return;
                    } catch (PackageManager.NameNotFoundException e) {
                        w72Var.h(7, e);
                        return;
                    }
                }
                return;
            }
            if ("action.SAVE_PROFILE".equals(action)) {
                w72 w72Var2 = new w72(this, (byte) 24);
                if (Build.VERSION.SDK_INT < 24) {
                    w72Var2.h(13, null);
                    return;
                } else {
                    Process.sendSignal(Process.myPid(), 10);
                    w72Var2.h(12, null);
                    return;
                }
            }
            if (!"action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                return;
            }
            String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
            w72 w72Var3 = new w72(this, (byte) 24);
            if (!"DROP_SHADER_CACHE".equals(string2)) {
                w72Var3.h(16, null);
                return;
            }
            if (bw7.a(Build.VERSION.SDK_INT >= 24 ? sv.f(context) : context.getCodeCacheDir())) {
                w72Var3.h(14, null);
            } else {
                w72Var3.h(15, null);
            }
        }
    }
}

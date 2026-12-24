package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.content.FileProvider;
import java.io.File;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.ui.DialogsActivity;

public final /* synthetic */ class g75 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i75 b;

    public /* synthetic */ g75(i75 i75Var, byte b) {
        this.a = b;
        this.b = i75Var;
    }

    public final void run(Object obj) {
        switch (this.a) {
            case 0:
                i75 i75Var = this.b;
                a75.d(i75Var.p0(), (File) obj, "image/png");
                i75Var.o0();
                break;
            case 1:
                i75 i75Var2 = this.b;
                File file = (File) obj;
                i75Var2.J = file;
                nk4.b(file, new g75(i75Var2, (byte) 4));
                break;
            case 2:
                i75 i75Var3 = this.b;
                Bundle bundle = new Bundle();
                bundle.putBoolean("onlySelect", true);
                bundle.putInt("dialogsType", 3);
                bundle.putBoolean("canSelectTopics", true);
                bundle.putBoolean("checkCanWrite", true);
                DialogsActivity dialogsActivity = new DialogsActivity(bundle);
                dialogsActivity.setDelegate(new a25(i75Var3, (File) obj, (byte) 5));
                i75Var3.dismiss();
                i75Var3.a.presentFragment(dialogsActivity);
                break;
            case 3:
                i75 i75Var4 = this.b;
                File file2 = (File) obj;
                i75Var4.J = file2;
                Activity parentActivity = i75Var4.a.getParentActivity();
                int[] iArr = a75.a;
                if (parentActivity != null && file2 != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("image/png");
                        intent.putExtra("android.intent.extra.STREAM", FileProvider.getUriForFile(ApplicationLoader.applicationContext, ApplicationLoader.getApplicationId() + ".provider", file2));
                        intent.addFlags(1);
                        parentActivity.startActivity(Intent.createChooser(intent, LocaleController.getString(R.string.ShareFile)));
                        break;
                    } catch (Throwable th) {
                        FileLog.e(th);
                    }
                }
                i75Var4.n0();
                break;
            case 4:
                this.b.q0((Boolean) obj);
                break;
            default:
                i75 i75Var5 = this.b;
                z65 p0 = i75Var5.p0();
                int[] iArr2 = a75.a;
                SendMessagesHelper.prepareSendingPhoto(AccountInstance.getInstance(p0.a), ((File) obj).getAbsolutePath(), null, p0.b, null, p0.c, null, null, null, null, null, 0, null, true, 0, 0, p0.d);
                i75Var5.o0();
                break;
        }
    }
}

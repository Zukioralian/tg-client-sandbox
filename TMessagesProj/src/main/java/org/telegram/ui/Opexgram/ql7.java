package org.telegram.ui.Opexgram;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

public abstract class ql7 {
    public static Task a(BasePendingResult basePendingResult, qu4 qu4Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.addStatusListener(new xc7(basePendingResult, taskCompletionSource, qu4Var));
        return taskCompletionSource.getTask();
    }
}

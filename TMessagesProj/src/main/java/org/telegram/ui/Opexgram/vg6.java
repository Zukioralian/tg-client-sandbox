package org.telegram.ui.Opexgram;

import org.telegram.ui.TodoItemMenu;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes3.dex */
public final /* synthetic */ class vg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TodoItemMenu b;

    public /* synthetic */ vg6(TodoItemMenu todoItemMenu, byte b) {
        this.a = b;
        this.b = todoItemMenu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TodoItemMenu todoItemMenu = this.b;
        switch (b) {
            case 0:
                todoItemMenu.lambda$setupMessageOptions$9();
                break;
            case 1:
                todoItemMenu.lambda$dismiss$14();
                break;
            default:
                todoItemMenu.lambda$setupMessageOptions$10();
                break;
        }
    }
}

package org.telegram.ui.Opexgram;
import android.system.Os;
import java.io.FileDescriptor;

public abstract class br1 {
    public static void a(FileDescriptor fileDescriptor) {
        try {
        Os.close(fileDescriptor);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static FileDescriptor b(FileDescriptor fileDescriptor) {
        try {
        return Os.dup(fileDescriptor);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static long c(FileDescriptor fileDescriptor, long j, int i) {
        try {
        return Os.lseek(fileDescriptor, j, i);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}

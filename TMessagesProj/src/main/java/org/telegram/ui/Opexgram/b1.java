package org.telegram.ui.Opexgram;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class b1 extends d1 {
    public static final Logger f;
    public static final /* synthetic */ j53 h;
    public ByteBuffer e;

    static {
        it1 it1Var = new it1(b1.class, "AbstractDescriptorBox.java");
        it1Var.e(it1Var.d("getData", "com.googlecode.mp4parser.boxes.mp4.AbstractDescriptorBox", "", "", "java.nio.ByteBuffer"));
        it1Var.e(it1Var.d("getDescriptor", "com.googlecode.mp4parser.boxes.mp4.AbstractDescriptorBox", "", "", "com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor"));
        it1Var.e(it1Var.d("getDescriptorAsString", "com.googlecode.mp4parser.boxes.mp4.AbstractDescriptorBox", "", "", "java.lang.String"));
        it1Var.e(it1Var.d("setDescriptor", "com.googlecode.mp4parser.boxes.mp4.AbstractDescriptorBox", "com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor", "descriptor", "void"));
        h = it1Var.e(it1Var.d("setData", "com.googlecode.mp4parser.boxes.mp4.AbstractDescriptorBox", "java.nio.ByteBuffer", "data", "void"));
        f = Logger.getLogger(b1.class.getName());
    }

    @Override // org.telegram.ui.Opexgram.d1, org.telegram.ui.Opexgram.w0
    public final void _parseDetails(ByteBuffer byteBuffer) {
        Logger logger = f;
        f(byteBuffer);
        this.e = byteBuffer.slice();
        byteBuffer.position(byteBuffer.remaining() + byteBuffer.position());
        try { if (false) OpexgramThrow.declare(IOException.class);
            this.e.rewind();
            k44.a(-1, this.e);
        } catch (IOException e) {
            logger.log(Level.WARNING, "Error parsing ObjectDescriptor", (Throwable) e);
        } catch (IndexOutOfBoundsException e2) {
            logger.log(Level.WARNING, "Error parsing ObjectDescriptor", (Throwable) e2);
        }
    }

    @Override // org.telegram.ui.Opexgram.d1, org.telegram.ui.Opexgram.w0
    public final void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
        this.e.rewind();
        byteBuffer.put(this.e);
    }

    @Override // org.telegram.ui.Opexgram.w0
    public final long getContentSize() {
        return this.e.limit() + 4;
    }

    public b1(String str) {
        super(str);
    }

}

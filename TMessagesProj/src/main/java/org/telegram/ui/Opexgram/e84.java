package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.MessageObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public abstract class e84 {
    public static boolean a(MessageObject messageObject) {
        SharedPreferences sharedPreferences = p74.a;
        if (!p74.h("image_ask") || !p74.k() || messageObject == null || messageObject.messageOwner == null || messageObject.isSecretMedia() || messageObject.needDrawBluredPreview() || messageObject.isVideo() || messageObject.isGif() || messageObject.isRoundVideo() || messageObject.isVoice() || messageObject.isMusic() || messageObject.isAnimatedSticker()) {
            return false;
        }
        if (messageObject.isSticker()) {
            return true;
        }
        TLRPC.Document document = messageObject.getDocument();
        if (document == null) {
            return messageObject.messageOwner.media instanceof TLRPC.TL_messageMediaPhoto;
        }
        String str = document.mime_type;
        return str != null && str.startsWith("image/");
    }

    public static byte[] b(File file) {
        if (file == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            return null;
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        int i = 1;
        while (Math.max(options.outWidth, options.outHeight) / i > 2560) {
            i <<= 1;
        }
        options2.inSampleSize = i;
        Bitmap decodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options2);
        if (decodeFile == null) {
            return null;
        }
        int max = Math.max(decodeFile.getWidth(), decodeFile.getHeight());
        if (max > 1280) {
            float f = 1280.0f / max;
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeFile, Math.max(1, Math.round(decodeFile.getWidth() * f)), Math.max(1, Math.round(decodeFile.getHeight() * f)), true);
            if (createScaledBitmap != decodeFile) {
                decodeFile.recycle();
            }
            decodeFile = createScaledBitmap;
        }
        if (decodeFile.hasAlpha()) {
            Bitmap createBitmap = Bitmap.createBitmap(decodeFile.getWidth(), decodeFile.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawColor(-1);
            canvas.drawBitmap(decodeFile, 0.0f, 0.0f, (Paint) null);
            decodeFile.recycle();
            decodeFile = createBitmap;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        decodeFile.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream);
        decodeFile.recycle();
        return byteArrayOutputStream.toByteArray();
    }

    public static File c(File file) {
        if (file == null) {
            return null;
        }
        if (file.exists() && file.length() > 0) {
            return file;
        }
        File file2 = new File(FileLoader.getDirectory(4), file.getName());
        if (!file2.exists() || file2.length() <= 0) {
            return null;
        }
        return file2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0013, code lost:

        if (r1.exists() == false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File d(int i, MessageObject messageObject) {
        File file;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TLObject closestPhotoSizeWithSize;
        String str = messageObject.messageOwner.attachPath;
        if (!TextUtils.isEmpty(str)) {
            file = new File(str);
        }
        file = null;
        if (file == null) {
            file = c(FileLoader.getInstance(i).getPathToMessage(messageObject.messageOwner));
        }
        return (file != null || (arrayList = messageObject.photoThumbs) == null || (closestPhotoSizeWithSize = FileLoader.getClosestPhotoSizeWithSize(arrayList, 1280)) == null) ? file : c(FileLoader.getInstance(i).getPathToAttach(closestPhotoSizeWithSize, true));
    }

    public static String e(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        if (str.length() > 600) {
            str = str.substring(0, 600).concat("\u2026");
        }
        return "The image was sent with this caption: " + str + "\n\n" + str2;
    }
}

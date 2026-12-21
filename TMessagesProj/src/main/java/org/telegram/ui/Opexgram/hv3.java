package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.ImageLocation;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.audioinfo.AudioInfo;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.AnimatedFloat;
import org.telegram.ui.Components.BackupImageView;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.PlayPauseDrawable;

public final class hv3 extends BackupImageView {
    public static final /* synthetic */ int f = 0;
    public final Paint a;
    public final RectF b;
    public final PlayPauseDrawable c;
    public final AnimatedFloat d;
    public boolean e;

    public hv3(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new RectF();
        PlayPauseDrawable playPauseDrawable = new PlayPauseDrawable(11);
        this.c = playPauseDrawable;
        this.d = new AnimatedFloat(this, 0L, 220L, CubicBezierInterpolator.DEFAULT);
        setRoundRadius(AndroidUtilities.dp(6.0f));
        paint.setColor(TLObject.FLAG_31);
        playPauseDrawable.setParent(this);
        playPauseDrawable.setColor(-1);
        playPauseDrawable.setPause(false, false);
    }

    public final boolean b(MessageObject messageObject) {
        ImageLocation forPath;
        if (messageObject == null) {
            setImageDrawable(null);
            return false;
        }
        AudioInfo audioInfo = MediaController.getInstance().getAudioInfo();
        if (audioInfo != null && audioInfo.getCover() != null) {
            setImageBitmap(audioInfo.getCover());
            return true;
        }
        String artworkUrl = messageObject.getArtworkUrl(false);
        TLRPC.Document document = messageObject.getDocument();
        TLRPC.PhotoSize closestPhotoSizeWithSize = document != null ? FileLoader.getClosestPhotoSizeWithSize(document.thumbs, 360) : null;
        if (!(closestPhotoSizeWithSize instanceof TLRPC.TL_photoSize) && !(closestPhotoSizeWithSize instanceof TLRPC.TL_photoSizeProgressive)) {
            closestPhotoSizeWithSize = null;
        }
        if (closestPhotoSizeWithSize != null) {
            forPath = ImageLocation.getForDocument(closestPhotoSizeWithSize, document);
        } else {
            String artworkUrl2 = messageObject.getArtworkUrl(true);
            forPath = artworkUrl2 != null ? ImageLocation.getForPath(artworkUrl2) : null;
        }
        if (!TextUtils.isEmpty(artworkUrl)) {
            setImage(ImageLocation.getForPath(artworkUrl), "56_56", forPath, "56_56", (String) null, 0L, 1, messageObject);
            return true;
        }
        ImageLocation imageLocation = forPath;
        if (imageLocation != null) {
            setImage((ImageLocation) null, (String) null, imageLocation, "56_56", (String) null, 0L, 1, messageObject);
            return true;
        }
        setImageDrawable(null);
        return false;
    }

    @Override // org.telegram.ui.Components.BackupImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f2 = this.d.set(this.e ? 1.0f : 0.0f);
        if (f2 <= 0.01f) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = this.a;
        paint.setAlpha((int) (128.0f * f2));
        canvas.drawRoundRect(rectF, AndroidUtilities.dp(6.0f), AndroidUtilities.dp(6.0f), paint);
        int dp = AndroidUtilities.dp(11.0f);
        int width2 = (getWidth() - dp) / 2;
        int height2 = (getHeight() - dp) / 2;
        int width3 = (getWidth() + dp) / 2;
        int height3 = (getHeight() + dp) / 2;
        PlayPauseDrawable playPauseDrawable = this.c;
        playPauseDrawable.setBounds(width2, height2, width3, height3);
        playPauseDrawable.setAlpha((int) (f2 * 255.0f));
        playPauseDrawable.draw(canvas);
    }
}

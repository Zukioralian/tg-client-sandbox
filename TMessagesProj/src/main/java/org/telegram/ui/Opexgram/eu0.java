package org.telegram.ui.Opexgram;
import android.view.MotionEvent;
import android.view.View;

public interface eu0 {
    long getLongPressDuration();

    boolean needCancelTouchBySlopMove();

    boolean needClickAt(View view, float f, float f2);

    boolean needLongPress(float f, float f2);

    void onClickAt(View view, float f, float f2);

    void onClickTouchDown(View view, float f, float f2);

    void onClickTouchMove(View view, float f, float f2);

    void onClickTouchUp(View view, float f, float f2);

    void onLongPressCancelled(View view, float f, float f2);

    void onLongPressFinish(View view, float f, float f2);

    void onLongPressMove(View view, MotionEvent motionEvent, float f, float f2, float f3, float f4);

    boolean onLongPressRequestedAt(View view, float f, float f2);
}

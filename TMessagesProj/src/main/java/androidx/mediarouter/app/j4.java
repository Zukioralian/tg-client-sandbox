package androidx.mediarouter.app;

import org.telegram.ui.Opexgram.a82;
import org.telegram.ui.Opexgram.ch3;
import org.telegram.ui.Opexgram.eh3;
import org.telegram.ui.Opexgram.em3;
import org.telegram.ui.Opexgram.fg3;
import org.telegram.ui.Opexgram.j53;
import org.telegram.ui.Opexgram.jg3;
import org.telegram.ui.Opexgram.jk6;
import org.telegram.ui.Opexgram.qg3;
import org.telegram.ui.Opexgram.sg3;
import org.telegram.ui.Opexgram.tg3;
import org.telegram.ui.Opexgram.v5;
import org.telegram.ui.Opexgram.y7;
import androidx.recyclerview.widget.RecyclerView;
import android.graphics.drawable.AnimationDrawable;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.mediarouter.app.MediaRouteExpandCollapseButton;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public final class j4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        sg3 sg3Var;
        sg3 sg3Var2;
        sg3 sg3Var3;
        byte b = this.a;
        Message message2 = null;
        message2 = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((v5) obj).b();
                break;
            case 1:
                y7 y7Var = (y7) obj;
                if (view == y7Var.i && (message = y7Var.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                y7Var.z.obtainMessage(1, y7Var.b).sendToTarget();
                break;
            case 2:
                ((fg3) obj).dismiss();
                break;
            case 3:
                ig3 ig3Var = (ig3) obj;
                qg3 qg3Var = ig3Var.d;
                if (qg3Var.H != null) {
                    qg3Var.y.removeMessages(2);
                }
                qg3Var.H = ig3Var.a;
                boolean isActivated = view.isActivated();
                boolean z = !isActivated;
                int r6 = 0;
                if (isActivated) {
                    Integer num = (Integer) qg3Var.I.get(ig3Var.a.c);
                    r6 = num == null ? 1 : Math.max(1, num.intValue());
                }
                ig3Var.b(z);
                ig3Var.c.setProgress(r6);
                ig3Var.a.j(r6);
                qg3Var.y.sendEmptyMessageDelayed(2, 500L);
                break;
            case 4:
                jg3 jg3Var = (jg3) obj;
                eh3 eh3Var = jg3Var.g.p.e;
                ch3 ch3Var = jg3Var.f;
                eh3Var.getClass();
                if (ch3Var != null) {
                    eh3.b();
                    a82 c = eh3.c();
                    if (c.e instanceof tg3) {
                        j53 b2 = c.d.b(ch3Var);
                        if (b2 == null || (sg3Var = (sg3) b2.b) == null || !sg3Var.e) {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        } else {
                            ((tg3) c.e).o(Collections.singletonList(ch3Var.b));
                        }
                        jg3Var.b.setVisibility(4);
                        jg3Var.c.setVisibility(0);
                        break;
                    } else {
                        throw new IllegalStateException("There is no currently selected dynamic group route.");
                        break;
                    }
                } else {
                    throw new NullPointerException("route must not be null");
                    break;
                }
                break;
            case 5:
                ng3 ng3Var = (ng3) obj;
                boolean c2 = ng3Var.c(ng3Var.a);
                boolean z2 = !c2;
                boolean e = ng3Var.a.e();
                og3 og3Var = ng3Var.n;
                if (!c2) {
                    eh3 eh3Var2 = og3Var.p.e;
                    ch3 ch3Var2 = ng3Var.a;
                    eh3Var2.getClass();
                    if (ch3Var2 == null) {
                        throw new NullPointerException("route must not be null");
                        break;
                    } else {
                        eh3.b();
                        a82 c3 = eh3.c();
                        if (!(c3.e instanceof tg3)) {
                            throw new IllegalStateException("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            j53 b3 = c3.d.b(ch3Var2);
                            if (Collections.unmodifiableList(c3.d.v).contains(ch3Var2) || b3 == null || (sg3Var3 = (sg3) b3.b) == null || !sg3Var3.d) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + ch3Var2);
                            } else {
                                ((tg3) c3.e).m(ch3Var2.b);
                            }
                        }
                    }
                } else {
                    eh3 eh3Var3 = og3Var.p.e;
                    ch3 ch3Var3 = ng3Var.a;
                    eh3Var3.getClass();
                    if (ch3Var3 == null) {
                        throw new NullPointerException("route must not be null");
                        break;
                    } else {
                        eh3.b();
                        a82 c4 = eh3.c();
                        if (!(c4.e instanceof tg3)) {
                            throw new IllegalStateException("There is no currently selected dynamic group route.");
                            break;
                        } else {
                            j53 b4 = c4.d.b(ch3Var3);
                            if (!Collections.unmodifiableList(c4.d.v).contains(ch3Var3) || b4 == null || ((sg3Var2 = (sg3) b4.b) != null && !sg3Var2.c)) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + ch3Var3);
                            } else if (Collections.unmodifiableList(c4.d.v).size() <= 1) {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                            } else {
                                ((tg3) c4.e).n(ch3Var3.b);
                            }
                        }
                    }
                }
                ng3Var.d(z2, !e);
                if (e) {
                    List unmodifiableList = Collections.unmodifiableList(og3Var.p.l.v);
                    for (Object route : Collections.unmodifiableList(ng3Var.a.v)) {
                        ch3 ch3Var4 = (ch3) route;
                        if (unmodifiableList.contains(ch3Var4) != z2) {
                            ig3 ig3Var2 = (ig3) og3Var.p.G.get(ch3Var4.c);
                            if (ig3Var2 instanceof ng3) {
                                ((ng3) ig3Var2).d(z2, true);
                            }
                        }
                    }
                }
                qg3 qg3Var2 = og3Var.p;
                ch3 ch3Var5 = ng3Var.a;
                List unmodifiableList2 = Collections.unmodifiableList(qg3Var2.l.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (ch3Var5.e()) {
                    Iterator it = Collections.unmodifiableList(ch3Var5.v).iterator();
                    while (it.hasNext()) {
                        if (unmodifiableList2.contains((ch3) it.next()) != z2) {
                            max += !c2 ? 1 : -1;
                        }
                    }
                } else {
                    max += c2 ? -1 : 1;
                }
                boolean z3 = qg3Var2.d0 && Collections.unmodifiableList(qg3Var2.l.v).size() > 1;
                boolean z4 = qg3Var2.d0 && max >= 2;
                if (z3 != z4) {
                    RecyclerView.ViewHolder findViewHolderForAdapterPosition = qg3Var2.z.findViewHolderForAdapterPosition(0);
                    if (findViewHolderForAdapterPosition instanceof kg3) {
                        kg3 kg3Var = (kg3) findViewHolderForAdapterPosition;
                        og3Var.a(z4 ? kg3Var.f : 0, kg3Var.itemView);
                        break;
                    }
                }
                break;
            case 6:
                MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = (MediaRouteExpandCollapseButton) obj;
                AnimationDrawable animationDrawable = mediaRouteExpandCollapseButton.getExpandAnimation();
                AnimationDrawable animationDrawable2 = mediaRouteExpandCollapseButton.getCollapseAnimation();
                boolean z5 = mediaRouteExpandCollapseButton.isExpanded();
                mediaRouteExpandCollapseButton.setExpanded(!z5);
                if (z5) {
                    mediaRouteExpandCollapseButton.setImageDrawable(animationDrawable);
                    animationDrawable.start();
                    mediaRouteExpandCollapseButton.setContentDescription(mediaRouteExpandCollapseButton.getCollapseContentDescription());
                } else {
                    mediaRouteExpandCollapseButton.setImageDrawable(animationDrawable2);
                    animationDrawable2.start();
                    mediaRouteExpandCollapseButton.setContentDescription(mediaRouteExpandCollapseButton.getExpandContentDescription());
                }
                View.OnClickListener onClickListener = mediaRouteExpandCollapseButton.getOnClickListener();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            default:
                jk6 jk6Var = ((Toolbar) obj).getMenu();
                em3 em3Var = jk6Var != null ? jk6Var.b : null;
                if (em3Var != null) {
                    em3Var.collapseActionView();
                    break;
                }
                break;
        }
    }
}

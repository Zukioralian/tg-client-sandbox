package org.telegram.ui.Opexgram;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

public final class ti3 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ wi3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti3(wi3 wi3Var, Looper looper) {
        super(looper);
        this.c = wi3Var;
        this.a = true;
        this.b = true;
    }

    public final void a(boolean z, boolean z2) {
        boolean z3 = false;
        this.a = this.a && z;
        if (this.b && z2) {
            z3 = true;
        }
        this.b = z3;
        if (hasMessages(1)) {
            return;
        }
        sendEmptyMessage(1);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        wi3 owner = this.c;
        rk3 session = owner.g;
        if (message.what != 1) {
            f67.g(message.what, "Invalid message what=");
            return;
        }
        gy4 previous = owner.s;
        owner.t();
        kg6 timeline = owner.t.L0();
        owner.t();
        gy4 current = previous.c(timeline, owner.t.J0(), owner.s.k);
        owner.s = current;
        boolean excludeTimeline = this.a;
        boolean excludeTracks = this.b;
        gy4 adjusted = session.z(current);
        di controllers = session.b;
        gy4 update = session.y(adjusted);
        nm6 tracks = update.F;
        kg6 updatedTimeline = update.j;
        sj2 connected = controllers.z();
        qi states = (qi) controllers.c;
        for (int index = 0; index < connected.size(); index++) {
            rh3 controller = (rh3) connected.get(index);
            try {
                if (!controllers.K(controller)) {
                    continue;
                }
                controllers.Z();
                qz0 timelineState = (qz0) states.get(controller);
                timelineState.getClass();
                kg6 previousTimeline = timelineState.h;
                controllers.Z();
                qz0 tracksState = (qz0) states.get(controller);
                tracksState.getClass();
                nm6 previousTracks = tracksState.i;
                boolean omitTimeline = excludeTimeline && updatedTimeline.equals(previousTimeline);
                boolean omitTracks = excludeTracks && tracks.equals(previousTracks);
                v30 sequencer = controllers.E(controller);
                int sequence;
                if (sequencer != null) {
                    sequence = sequencer.b();
                } else if (!owner.g(controller)) {
                    break;
                } else {
                    sequence = 0;
                }
                controllers.Z();
                qz0 ignoredTimelineState = (qz0) states.get(controller);
                controllers.Z();
                qz0 ignoredTracksState = (qz0) states.get(controller);
                controllers.Z();
                qz0 commandState = (qz0) states.get(controller);
                vx4 commands = commandState != null ? commandState.e : null;
                owner.t();
                vx4 availableCommands = uv8.a(commands, owner.t.i());
                qh3 callback = controller.e;
                callback.getClass();
                callback.h(sequence, update, availableCommands, omitTimeline, omitTracks);
                kg6 deliveredTimeline = omitTimeline ? previousTimeline : updatedTimeline;
                nm6 deliveredTracks = omitTracks ? previousTracks : tracks;
                controllers.Z();
                qz0 state = (qz0) states.get(controller);
                if (state != null) {
                    state.h = deliveredTimeline;
                    state.i = deliveredTracks;
                }
            } catch (DeadObjectException error) {
                session.b.S(controller);
            } catch (RemoteException error) {
                ak7.g("MediaSessionImpl", "Exception in " + controller, error);
            }
        }
        this.a = true;
        this.b = true;
    }
}

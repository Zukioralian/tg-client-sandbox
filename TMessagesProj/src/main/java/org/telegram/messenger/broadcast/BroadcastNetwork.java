package org.telegram.messenger.broadcast;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;

import java.util.ArrayList;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Opexgram.g40;
import org.telegram.ui.Opexgram.qg5;
import org.telegram.ui.Opexgram.v20;

/**
 * Broadcast parts and the live edge over MTProto: upload.getFile on
 * inputGroupCallStream and phone.getGroupCallStreamChannels, with the server's
 * answers mapped as the controller expects. Answers are posted to the executor.
 */
public final class BroadcastNetwork {
    public static void c(BroadcastController.PartCallback callback, BroadcastController.PartAnswer answer) {
        callback.onAnswer(answer);
    }

    public interface StreamChannelsListener {
        /** Called on the executor with every successful getGroupCallStreamChannels answer. */
        void onStreamChannels(ArrayList<TLGen_GroupCallStreamChannel> channels);
    }

    private static final int AUDIO_PART_LIMIT = 128 * 1024;
    private static final int VIDEO_PART_LIMIT = 512 * 1024;

    private final int currentAccount;
    private final TLGen_InputGroupCall inputCall;
    private final int datacenterId;
    private final boolean isUnified;
    private final Executor executor;
    private final StreamChannelsListener channelsListener;

    public BroadcastNetwork(int currentAccount, TLGen_InputGroupCall inputCall, int datacenterId, boolean isUnified, Executor executor, StreamChannelsListener channelsListener) {
        this.currentAccount = currentAccount;
        this.inputCall = inputCall;
        this.datacenterId = datacenterId;
        this.isUnified = isUnified;
        this.executor = executor;
        this.channelsListener = channelsListener;
    }

    private ConnectionsManager connections() {
        return ConnectionsManager.getInstance(currentAccount);
    }

    /**
     * Listener format: the server's current time. Unified format: the newest
     * part's start + 1000, or 0 (no edge, ask again) when the call fails.
     */
    public void requestLiveEdge(BroadcastController.LiveEdgeCallback callback) {
        if (!isUnified) {
            final long now = connections().getCurrentTimeMillis();
            executor.execute(() -> callback.onLiveEdge(now));
            return;
        }
        final TLMethod_phone_getGroupCallStreamChannels req = new TLMethod_phone_getGroupCallStreamChannels();
        req.call = inputCall;
        connections().sendRequest(req, (response, error, responseTime) -> {
            long edge;
            ArrayList<TLGen_GroupCallStreamChannel> channels = null;
            if (response instanceof TLGen_phone_GroupCallStreamChannels) {
                channels = ((TLGen_phone_GroupCallStreamChannels) response).channels;
                edge = channels.isEmpty() || channels.get(0).last_timestamp_ms <= 0 ? 0 : channels.get(0).last_timestamp_ms + BroadcastController.PART_MS;
            } else {
                // a failed answer (a flood wait, the network) gives no edge: the controller asks
                // again; the server's clock is not on the stream's timeline
                edge = 0;
            }
            final long result = edge;
            final ArrayList<TLGen_GroupCallStreamChannel> resultChannels = channels;
            executor.execute(() -> {
                if (resultChannels != null && channelsListener != null) {
                    channelsListener.onStreamChannels(resultChannels);
                }
                callback.onLiveEdge(result);
            });
        }, ConnectionsManager.RequestFlagFailOnServerErrors, ConnectionsManager.ConnectionTypeDownload, datacenterId);
    }

    public BroadcastController.Cancellable loadPart(BroadcastController.PartRequest request, BroadcastController.PartCallback callback) {
        final TLMethod_upload_getFile req = new TLMethod_upload_getFile();
        final TLGen_InputFileLocation_inputGroupCallStream location = new TLGen_InputFileLocation_inputGroupCallStream();
        location.call = inputCall;
        location.time_ms = request.timestampMs;
        location.scale = 0;
        if (request.videoChannel != 0) {
            location.flags |= 1;
            location.video_channel = request.videoChannel;
            location.video_quality = request.videoQuality;
        }
        req.location = location;
        req.offset = 0;
        req.limit = request.videoChannel != 0 ? VIDEO_PART_LIMIT : AUDIO_PART_LIMIT;
        // no automatic flood-wait handling: the controller retries itself
        final int requestId = connections().sendRequest(req, (response, error, responseTime) -> {
            final BroadcastController.PartAnswer answer = mapAnswer(response, error, responseTime);
            executor.execute(() -> callback.onAnswer(answer));
        }, ConnectionsManager.RequestFlagFailOnServerErrors, ConnectionsManager.ConnectionTypeDownload, datacenterId);
        return () -> connections().cancelRequest(requestId, true);
    }

    // responseTime is the server time of the answer in ms (from its message id).
    static BroadcastController.PartAnswer mapAnswer(Object response, TLRPC.TL_error error, long responseTime) {
        if (response instanceof TLGen_upload_File_file) {
            final TLGen_upload_File_file file = (TLGen_upload_File_file) response;
            final int length = file.bytes != null ? file.bytes.limit() : 0;
            final byte[] data = new byte[length];
            if (length > 0) {
                file.bytes.position(0);
                file.bytes.readBytes(data, false);
            }
            return BroadcastController.PartAnswer.data(data, length, responseTime);
        }
        if (response instanceof TLGen_upload_File_fileCdnRedirect) {
            return BroadcastController.PartAnswer.notReady(responseTime);
        }
        final String text = error != null && error.text != null ? error.text : "";
        if (text.startsWith("FLOOD_WAIT") || "TIME_TOO_BIG".equals(text)) {
            return BroadcastController.PartAnswer.notReady(responseTime);
        }
        if ("GROUPCALL_JOIN_MISSING".equals(text)) {
            return BroadcastController.PartAnswer.rejoin();
        }
        // TIME_INVALID, TIME_TOO_SMALL, any CHANNEL_INVALID, any other error
        return BroadcastController.PartAnswer.resync(responseTime);
    }


        public /* synthetic */ void opex_lambda$loadPart$5(int i) {
        connections().cancelRequest(i, true);
    }


        public void opex_lambda$requestLiveEdge$1(ArrayList arrayList, BroadcastController.LiveEdgeCallback liveEdgeCallback, long j) {
        StreamChannelsListener streamChannelsListener;
        if (arrayList != null && (streamChannelsListener = this.channelsListener) != null) {
            ((RtmpStreamPlayer) ((qg5) streamChannelsListener).b).opex_lambda$new$0(arrayList);
        }
        liveEdgeCallback.onLiveEdge(j);
    }


        public /* synthetic */ void opex_lambda$loadPart$4(BroadcastController.PartCallback partCallback, TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        this.executor.execute(new v20(partCallback, mapAnswer(tLObject, tL_error, j), (byte) 6));
    }


        public /* synthetic */ void opex_lambda$requestLiveEdge$2(BroadcastController.LiveEdgeCallback liveEdgeCallback, TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<TL_phone.TL_groupCallStreamChannel> arrayList;
        long j2 = 0;
        if (tLObject instanceof TL_phone.groupCallStreamChannels) {
            arrayList = ((TL_phone.groupCallStreamChannels) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        this.executor.execute(new g40((Object) this, (Object) arrayList, (Object) liveEdgeCallback, j2, (byte) 0));
    }
}

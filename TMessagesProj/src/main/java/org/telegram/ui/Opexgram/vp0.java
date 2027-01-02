package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import org.telegram.messenger.FileLog;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;









import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tlgen.*;

public final class vp0 {
    public final xp0 a;
    public final long b;
    public final aq0 c;
    public final up0 d;
    public ArrayList e;
    public TLRPC.Message f;

    public vp0(xp0 xp0Var, long j, aq0 aq0Var, up0 up0Var) {
        this.a = xp0Var;
        this.b = j;
        this.c = aq0Var;
        this.d = up0Var;
    }

    public static String a(TLGen_MessageAction_messageActionPhoneCall tL_messageActionPhoneCall) {
        StringBuilder sb = new StringBuilder(li7.a(((TLGen_MessageAction) tL_messageActionPhoneCall).video ? -89371700237864L : -89418944878120L));
        if (((TLGen_MessageAction) tL_messageActionPhoneCall).duration > 0) {
            sb.append(" (");
            sb.append(jp0.g(((TLGen_MessageAction) tL_messageActionPhoneCall).duration));
            sb.append(")");
        } else {
            TLGen_PhoneCallDiscardReason phoneCallDiscardReason = ((TLGen_MessageAction) tL_messageActionPhoneCall).reason;
            if (phoneCallDiscardReason instanceof TLGen_PhoneCallDiscardReason_phoneCallDiscardReasonMissed) {
                sb.append(" (missed)");
            } else if (phoneCallDiscardReason instanceof TLGen_PhoneCallDiscardReason_phoneCallDiscardReasonBusy) {
                sb.append(" (declined)");
            } else if (phoneCallDiscardReason instanceof TLGen_PhoneCallDiscardReason_phoneCallDiscardReasonHangup) {
                sb.append(" (cancelled)");
            }
        }
        return sb.toString();
    }

    public static String b(String str) {
        return str != null ? str : "";
    }

    public static yo0 d(TLGen_GeoPoint geoPoint, int i) {
        yo0 yo0Var = new yo0();
        yo0Var.d = i;
        if (geoPoint instanceof TLGen_GeoPoint_geoPoint) {
            yo0Var.a = geoPoint.lat;
            yo0Var.b = geoPoint._long;
            yo0Var.c = true;
        }
        return yo0Var;
    }

    public static v30 h(TLRPC.TL_messageMediaPoll tL_messageMediaPoll) {
        v30 v30Var = new v30((byte) 1);
        ArrayList arrayList = (ArrayList) v30Var.d;
        TLGen_Poll poll = tL_messageMediaPoll.poll;
        if (poll != null) {
            TLRPC.TL_textWithEntities tL_textWithEntities = poll.question;
            v30Var.c = tL_textWithEntities != null ? b(tL_textWithEntities.text) : "";
            TLGen_Poll poll2 = tL_messageMediaPoll.poll;
            v30Var.b = poll2.closed;
            ArrayList arrayList2 = poll2.answers;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    ep0 ep0Var = new ep0();
                    ep0Var.a = "";
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = ((TLRPC.PollAnswer) obj).text;
                    ep0Var.a = tL_textWithEntities2 != null ? b(tL_textWithEntities2.text) : "";
                    arrayList.add(ep0Var);
                }
            }
        }
        TLGen_PollResults pollResults = tL_messageMediaPoll.results;
        if (pollResults != null) {
            v30Var.a = pollResults.total_voters;
            if (pollResults.results != null) {
                for (int i2 = 0; i2 < tL_messageMediaPoll.results.results.size() && i2 < arrayList.size(); i2++) {
                    TLGen_PollAnswerVoters pollAnswerVoters = (TLGen_PollAnswerVoters) tL_messageMediaPoll.results.results.get(i2);
                    ((ep0) arrayList.get(i2)).b = pollAnswerVoters.voters;
                    ((ep0) arrayList.get(i2)).c = pollAnswerVoters.chosen;
                }
            }
        }
        return v30Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00fa, code lost:
    
        if (java.lang.Character.isLowSurrogate(r17.charAt(r13)) != false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList i(String str, List list) {
        int i;
        String a;
        ArrayList arrayList = new ArrayList();
        if (str != null && !str.isEmpty()) {
            int length = str.length();
            ArrayList arrayList2 = new ArrayList();
            TreeSet treeSet = new TreeSet();
            int i2 = 0;
            treeSet.add(0);
            treeSet.add(Integer.valueOf(length));
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    TLRPC.MessageEntity tL_messageEntityPre = (TLRPC.MessageEntity) it.next();
                    if (tL_messageEntityPre != null) {
                        int i3 = ((TLRPC.MessageEntity) tL_messageEntityPre).offset;
                        int i4 = ((TLRPC.MessageEntity) tL_messageEntityPre).length;
                        if (i3 >= 0 && i4 > 0 && i4 <= length - i3) {
                            gp0 gp0Var = new gp0();
                            gp0Var.a = tL_messageEntityPre instanceof TLRPC.TL_messageEntityMention ? (byte) 2 : tL_messageEntityPre instanceof TLRPC.TL_messageEntityHashtag ? (byte) 3 : tL_messageEntityPre instanceof TLRPC.TL_messageEntityBotCommand ? (byte) 4 : tL_messageEntityPre instanceof TLRPC.TL_messageEntityUrl ? (byte) 5 : tL_messageEntityPre instanceof TLRPC.TL_messageEntityEmail ? (byte) 6 : tL_messageEntityPre instanceof TLRPC.TL_messageEntityBold ? (byte) 7 : tL_messageEntityPre instanceof TLRPC.TL_messageEntityItalic ? (byte) 8 : tL_messageEntityPre instanceof TLRPC.TL_messageEntityCode ? (byte) 9 : tL_messageEntityPre instanceof TLRPC.TL_messageEntityPre ? (byte) 10 : tL_messageEntityPre instanceof TLRPC.TL_messageEntityTextUrl ? (byte) 11 : tL_messageEntityPre instanceof TLRPC.TL_messageEntityMentionName ? (byte) 12 : tL_messageEntityPre instanceof TLRPC.TL_messageEntityPhone ? (byte) 13 : tL_messageEntityPre instanceof TLRPC.TL_messageEntityCashtag ? (byte) 14 : tL_messageEntityPre instanceof TLRPC.TL_messageEntityUnderline ? (byte) 15 : tL_messageEntityPre instanceof TLRPC.TL_messageEntityStrike ? (byte) 16 : tL_messageEntityPre instanceof TLRPC.TL_messageEntityBlockquote ? (byte) 17 : tL_messageEntityPre instanceof TLRPC.TL_messageEntityBankCard ? (byte) 18 : tL_messageEntityPre instanceof TLRPC.TL_messageEntitySpoiler ? (byte) 19 : tL_messageEntityPre instanceof TLRPC.TL_messageEntityCustomEmoji ? (byte) 20 : (byte) 1;
                            if (i3 > 0 && i3 < str.length()) {
                                i = i3 - 1;
                                if (Character.isHighSurrogate(str.charAt(i))) {
                                }
                            }
                            i = i3;
                            gp0Var.b = i;
                            int i5 = i3 + i4;
                            if (i5 > 0 && i5 < str.length() && Character.isHighSurrogate(str.charAt(i5 - 1)) && Character.isLowSurrogate(str.charAt(i5))) {
                                i5++;
                            }
                            gp0Var.c = i5;
                            gp0Var.d = str.substring(gp0Var.b, i5);
                            if (tL_messageEntityPre instanceof TLRPC.TL_messageEntityPre) {
                                a = ((TLRPC.MessageEntity) tL_messageEntityPre).language;
                                if (a == null) {
                                    a = "";
                                }
                            } else if (tL_messageEntityPre instanceof TLRPC.TL_messageEntityTextUrl) {
                                a = ((TLRPC.MessageEntity) ((TLRPC.TL_messageEntityTextUrl) tL_messageEntityPre)).url;
                                if (a == null) {
                                    a = "";
                                }
                            } else if (tL_messageEntityPre instanceof TLRPC.TL_messageEntityMentionName) {
                                a = String.valueOf(((TLRPC.TL_messageEntityMentionName) tL_messageEntityPre).user_id);
                            } else if (tL_messageEntityPre instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                a = String.valueOf(((TLRPC.TL_messageEntityCustomEmoji) tL_messageEntityPre).document_id);
                            } else if (tL_messageEntityPre instanceof TLRPC.TL_messageEntityBlockquote) {
                                a = li7.a(((TLRPC.MessageEntity) ((TLRPC.TL_messageEntityBlockquote) tL_messageEntityPre)).collapsed ? -84084595496488L : -84093185431080L);
                            } else {
                                a = "";
                            }
                            gp0Var.e = a;
                            arrayList2.add(gp0Var);
                            treeSet.add(Integer.valueOf(gp0Var.b));
                            treeSet.add(Integer.valueOf(gp0Var.c));
                        }
                    }
                }
            }
            Collections.sort(arrayList2, new mm((byte) 16));
            Iterator it2 = treeSet.iterator();
            int i6 = -1;
            while (it2.hasNext()) {
                int intValue = ((Integer) it2.next()).intValue();
                if (i6 >= 0) {
                    hp0 hp0Var = new hp0(str.substring(i6, intValue));
                    int size = arrayList2.size();
                    int i7 = i2;
                    while (true) {
                        ArrayList arrayList3 = hp0Var.d;
                        if (i7 < size) {
                            Object obj = arrayList2.get(i7);
                            i7++;
                            gp0 gp0Var2 = (gp0) obj;
                            if (gp0Var2.b <= i6 && gp0Var2.c >= intValue) {
                                arrayList3.add(gp0Var2);
                            }
                        } else {
                            if (!arrayList3.isEmpty()) {
                                gp0 gp0Var3 = (gp0) arrayList3.get(i2);
                                int size2 = arrayList3.size();
                                int i8 = i2;
                                while (i8 < size2) {
                                    Object obj2 = arrayList3.get(i8);
                                    i8++;
                                    gp0 gp0Var4 = (gp0) obj2;
                                    byte b = gp0Var4.a;
                                    if (b != 1 && b != 19 && b != 7 && b != 8) {
                                        switch (b) {
                                            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                                            case 16:
                                            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                                                break;
                                            default:
                                                gp0Var3 = gp0Var4;
                                                break;
                                        }
                                    }
                                }
                                hp0Var.a = gp0Var3.a;
                                hp0Var.c = gp0Var3.e;
                            }
                            arrayList.add(hp0Var);
                        }
                    }
                }
                i6 = intValue;
                i2 = 0;
            }
        }
        return arrayList;
    }

    public static long j(TLGen_Peer peer) {
        if (peer == null) {
            return 0L;
        }
        long j = peer.user_id;
        if (j != 0) {
            return j;
        }
        long j2 = peer.chat_id;
        return j2 != 0 ? -j2 : -peer.channel_id;
    }

    public final wo0 c(TLRPC.Document document, boolean z, TLRPC.Message message) {
        String str;
        int[] a;
        TLObject photo = null;
        if (document == null) {
            return null;
        }
        wo0 wo0Var = new wo0();
        wo0Var.a = document.date;
        wo0Var.c = b(document.mime_type);
        wo0Var.p = z;
        long j = document.size;
        xo0 xo0Var = wo0Var.s;
        xo0Var.b = j;
        ArrayList arrayList = document.attributes;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute tL_documentAttributeImageSize = (TLRPC.DocumentAttribute) obj;
                if (tL_documentAttributeImageSize instanceof TLRPC.TL_documentAttributeFilename) {
                    wo0Var.b = b(((TLRPC.DocumentAttribute) ((TLRPC.TL_documentAttributeFilename) tL_documentAttributeImageSize)).file_name);
                } else if (tL_documentAttributeImageSize instanceof TLRPC.TL_documentAttributeSticker) {
                    wo0Var.g = true;
                    wo0Var.m = b(((TLRPC.DocumentAttribute) ((TLRPC.TL_documentAttributeSticker) tL_documentAttributeImageSize)).alt);
                } else if (tL_documentAttributeImageSize instanceof TLRPC.TL_documentAttributeAnimated) {
                    wo0Var.h = true;
                } else if (tL_documentAttributeImageSize instanceof TLRPC.TL_documentAttributeVideo) {
                    TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) tL_documentAttributeImageSize;
                    wo0Var.d = ((TLRPC.DocumentAttribute) tL_documentAttributeVideo).w;
                    wo0Var.e = ((TLRPC.DocumentAttribute) tL_documentAttributeVideo).h;
                    wo0Var.f = (int) ((TLRPC.DocumentAttribute) tL_documentAttributeVideo).duration;
                    boolean z2 = ((TLRPC.DocumentAttribute) tL_documentAttributeVideo).round_message;
                    wo0Var.i = z2;
                    wo0Var.k = !z2;
                } else if (tL_documentAttributeImageSize instanceof TLRPC.TL_documentAttributeAudio) {
                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) tL_documentAttributeImageSize;
                    wo0Var.f = (int) ((TLRPC.DocumentAttribute) tL_documentAttributeAudio).duration;
                    boolean z3 = ((TLRPC.DocumentAttribute) tL_documentAttributeAudio).voice;
                    wo0Var.j = z3;
                    wo0Var.l = !z3;
                    wo0Var.n = b(((TLRPC.DocumentAttribute) tL_documentAttributeAudio).performer);
                    wo0Var.o = b(((TLRPC.DocumentAttribute) tL_documentAttributeAudio).title);
                } else if (tL_documentAttributeImageSize instanceof TLRPC.TL_documentAttributeImageSize) {
                    TLRPC.DocumentAttribute tL_documentAttributeImageSize2 = tL_documentAttributeImageSize;
                    wo0Var.d = ((TLRPC.DocumentAttribute) tL_documentAttributeImageSize2).w;
                    wo0Var.e = ((TLRPC.DocumentAttribute) tL_documentAttributeImageSize2).h;
                }
            }
        }
        int i2 = wo0Var.g ? 16 : wo0Var.i ? 8 : wo0Var.j ? 4 : wo0Var.h ? 32 : wo0Var.k ? 2 : 64;
        aq0 aq0Var = this.c;
        byte b = (aq0Var.b & i2) != 0 ? xo0Var.b > aq0Var.c ? (byte) 3 : (byte) 0 : (byte) 2;
        xo0Var.c = b;
        if (b == 0) {
            int i3 = message.date;
            if (i3 == 0) {
                i3 = wo0Var.a;
            }
            StringBuilder sb = new StringBuilder();
            x93.w(-83036623476264L, wo0Var.k ? "video_files" : wo0Var.h ? "animations" : wo0Var.g ? "stickers" : wo0Var.j ? "voice_messages" : wo0Var.i ? "round_video_messages" : "files", sb);
            up0 up0Var = this.d;
            tp0 tp0Var = up0Var.a;
            if (!wo0Var.b.isEmpty()) {
                String str2 = wo0Var.b;
                StringBuilder sb2 = new StringBuilder(str2.length());
                for (int i4 = 0; i4 < str2.length(); i4++) {
                    char charAt = str2.charAt(i4);
                    if (charAt == '/' || charAt == '\\' || charAt == ':' || charAt == '*' || charAt == '?' || charAt == '\"' || charAt == '<' || charAt == '>' || charAt == '|' || charAt < ' ') {
                        sb2.append('_');
                    } else {
                        sb2.append(charAt);
                    }
                }
                str = sb2.toString().trim();
                while (str.startsWith(".")) {
                    str = str.substring(1);
                }
                if (str.isEmpty()) {
                    str = "file";
                }
            } else if (wo0Var.j) {
                tp0Var.c++;
                boolean equalsIgnoreCase = "audio/mp3".equalsIgnoreCase(wo0Var.c);
                StringBuilder sb3 = new StringBuilder("audio_");
                sb3.append(tp0Var.c);
                sb3.append(up0.a(i3));
                sb3.append(li7.a(equalsIgnoreCase ? -83225602037288L : -83247076873768L));
                str = sb3.toString();
            } else if (wo0Var.k) {
                tp0Var.b++;
                str = "video_" + tp0Var.b + up0.a(i3) + up0.b(wo0Var.c, ".mov");
            } else {
                tp0Var.d++;
                str = "file_" + tp0Var.d + up0.a(i3) + up0.b(wo0Var.c, ".unknown");
            }
            sb.append(str);
            xo0Var.a = up0Var.d(sb.toString());
            if (wo0Var.g && (a = cz7.a(wo0Var.d, wo0Var.e, 384, 384, 80, 80)) != null) {
                wo0Var.q = a[0];
                wo0Var.r = a[1];
            }
            String str3 = xo0Var.a;
            int i5 = wo0Var.q;
            int i6 = wo0Var.r;
            ArrayList arrayList2 = this.e;
            if (arrayList2 != null && this.f != null) {
                TLRPC.MessageMedia tL_messageMediaPhoto = message.media;
                if (tL_messageMediaPhoto instanceof TLRPC.TL_messageMediaPhoto) {
                    photo = ((TLRPC.MessageMedia) tL_messageMediaPhoto).photo;
                } else if (tL_messageMediaPhoto instanceof TLRPC.TL_messageMediaDocument) {
                    photo = ((TLRPC.MessageMedia) ((TLRPC.TL_messageMediaDocument) tL_messageMediaPhoto)).document;
                }
                if (photo != null) {
                    rp0 rp0Var = new rp0();
                    rp0Var.a = str3;
                    rp0Var.b = photo;
                    rp0Var.d = message;
                    if (i5 > 0) {
                        rp0Var.e = (short) 384;
                        rp0Var.f = (short) 384;
                        rp0Var.g = (byte) 80;
                        rp0Var.h = (byte) 80;
                        rp0Var.i = i5;
                        rp0Var.j = i6;
                        rp0Var.l = true;
                    }
                    arrayList2.add(rp0Var);
                }
            }
        }
        return wo0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final cp0 e(TLRPC.Message message) {
        ArrayList arrayList;
        ArrayList arrayList2;
        String concat;
        String concat2;
        String str;
        String concat3;
        String sb;
        cp0 cp0Var = new cp0();
        cp0Var.a = message.id;
        cp0Var.b = message.date;
        cp0Var.c = message.edit_date;
        long j = j(message.peer_id);
        cp0Var.e = j;
        TLGen_Peer peer = message.from_id;
        if (peer != null) {
            j = j(peer);
        }
        cp0Var.d = j;
        String str2 = message.post_author;
        if (str2 != null) {
            cp0Var.n = str2;
        }
        cp0Var.m = message.via_bot_id;
        TLGen_MessageFwdHeader messageFwdHeader = message.fwd_from;
        byte b = 1;
        byte b2 = 0;
        boolean objArr = false;
        if (messageFwdHeader != null) {
            cp0Var.f = true;
            cp0Var.j = messageFwdHeader.date;
            TLGen_Peer peer2 = messageFwdHeader.from_id;
            cp0Var.h = peer2 != null ? j(peer2) : 0L;
            String str3 = messageFwdHeader.from_name;
            if (str3 == null) {
                str3 = "";
            }
            cp0Var.i = str3;
            cp0Var.g = cp0Var.e == this.b && messageFwdHeader.saved_from_peer != null;
        }
        TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
        if (messageReplyHeader != null) {
            cp0Var.k = messageReplyHeader.reply_to_msg_id;
            TLGen_Peer peer3 = messageReplyHeader.reply_to_peer_id;
            if (peer3 != null) {
                cp0Var.l = j(peer3);
            }
        }
        byte b3 = 2;
        if (message instanceof TLRPC.TL_messageService) {
            ni3 ni3Var = new ni3((byte) 14, objArr);
            ni3Var.b = "";
            TLGen_MessageAction tL_messageActionChatCreate = message.action;
            if (tL_messageActionChatCreate != null) {
                long j2 = cp0Var.d;
                xp0 xp0Var = this.a;
                String a = xp0Var.a(j2).a();
                String a2 = a.isEmpty() ? "Deleted" : jp0.l(a);
                try {
                    if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionChatCreate) {
                        ni3Var.b = a2 + " created group &laquo;" + jp0.l(((TLGen_MessageAction) tL_messageActionChatCreate).title) + "&raquo;";
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionChannelCreate) {
                        ni3Var.b = "Channel &laquo;" + jp0.l(((TLGen_MessageAction) ((TLGen_MessageAction_messageActionChannelCreate) tL_messageActionChatCreate)).title) + "&raquo; created";
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionChatEditTitle) {
                        ni3Var.b = a2 + " changed group title to &laquo;" + jp0.l(((TLGen_MessageAction) ((TLGen_MessageAction_messageActionChatEditTitle) tL_messageActionChatCreate)).title) + "&raquo;";
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionChatEditPhoto) {
                        ni3Var.b = a2.concat(" changed group photo");
                        ni3Var.c = g(((TLGen_MessageAction) ((TLGen_MessageAction_messageActionChatEditPhoto) tL_messageActionChatCreate)).photo, false, message);
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionChatDeletePhoto) {
                        ni3Var.b = a2.concat(" deleted group photo");
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionChatAddUser) {
                        ArrayList arrayList3 = ((TLGen_MessageAction) ((TLGen_MessageAction_messageActionChatAddUser) tL_messageActionChatCreate)).users;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(a2);
                        sb2.append(" invited ");
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        sb2.append(xp0Var.b(arrayList3));
                        ni3Var.b = sb2.toString();
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionChatDeleteUser) {
                        long j3 = ((TLGen_MessageAction) ((TLGen_MessageAction_messageActionChatDeleteUser) tL_messageActionChatCreate)).user_id;
                        if (j3 == cp0Var.d) {
                            sb = a2.concat(" left group");
                        } else {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(a2);
                            sb3.append(" removed ");
                            String a3 = xp0Var.a(j3).a();
                            sb3.append(a3.isEmpty() ? "Deleted Account" : jp0.l(a3));
                            sb = sb3.toString();
                        }
                        ni3Var.b = sb;
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionChatJoinedByLink) {
                        ni3Var.b = a2.concat(" joined group by link");
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionChatJoinedByRequest) {
                        ni3Var.b = a2.concat(" joined group by request");
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionChatMigrateTo) {
                        ni3Var.b = a2.concat(" converted this group to a supergroup");
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionChannelMigrateFrom) {
                        ni3Var.b = a2.concat(" converted a basic group to this supergroup");
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionPinMessage) {
                        ni3Var.b = a2.concat(" pinned this message");
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionHistoryClear) {
                        ni3Var.b = "History cleared";
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionGameScore) {
                        ni3Var.b = a2 + " scored " + ((TLGen_MessageAction) ((TLGen_MessageAction_messageActionGameScore) tL_messageActionChatCreate)).score + " in a game";
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionPaymentSent) {
                        TLGen_MessageAction_messageActionPaymentSent tL_messageActionPaymentSent = (TLGen_MessageAction_messageActionPaymentSent) tL_messageActionChatCreate;
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(a2);
                        sb4.append(" sent a payment of ");
                        long j4 = ((TLGen_MessageAction) tL_messageActionPaymentSent).total_amount;
                        String str4 = ((TLGen_MessageAction) tL_messageActionPaymentSent).currency;
                        sb4.append(jp0.l((str4 == null || str4.isEmpty()) ? String.valueOf(j4) : String.format(Locale.US, "%.2f %s", Double.valueOf(j4 / 100.0d), str4)));
                        ni3Var.b = sb4.toString();
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionPhoneCall) {
                        ni3Var.b = a((TLGen_MessageAction_messageActionPhoneCall) tL_messageActionChatCreate);
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionScreenshotTaken) {
                        ni3Var.b = a2.concat(" took a screenshot");
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionCustomAction) {
                        ni3Var.b = jp0.l(b(((TLGen_MessageAction) ((TLGen_MessageAction_messageActionCustomAction) tL_messageActionChatCreate)).message));
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionContactSignUp) {
                        ni3Var.b = a2.concat(" joined Telegram");
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionGeoProximityReached) {
                        ni3Var.b = "A user is now within proximity of another user";
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionGroupCall) {
                        ni3Var.b = a2.concat(" started a group call");
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionInviteToGroupCall) {
                        ArrayList arrayList4 = ((TLGen_MessageAction) ((TLGen_MessageAction_messageActionInviteToGroupCall) tL_messageActionChatCreate)).users;
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(a2);
                        sb5.append(" invited ");
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        sb5.append(xp0Var.b(arrayList4));
                        sb5.append(" to the group call");
                        ni3Var.b = sb5.toString();
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionGroupCallScheduled) {
                        ni3Var.b = a2.concat(" scheduled a group call");
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionSetMessagesTTL) {
                        int i = ((TLGen_MessageAction_messageActionSetMessagesTTL) tL_messageActionChatCreate).period;
                        if (i > 0) {
                            concat3 = a2 + " set messages to auto-delete in " + jp0.g(i);
                        } else {
                            concat3 = a2.concat(" disabled message auto-deletion");
                        }
                        ni3Var.b = concat3;
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionSetChatTheme) {
                        TLGen_ChatTheme tL_chatTheme = ((TLGen_MessageAction_messageActionSetChatTheme) tL_messageActionChatCreate).theme;
                        String b4 = tL_chatTheme instanceof TLGen_ChatTheme_chatTheme ? b(((TLGen_ChatTheme_chatTheme) tL_chatTheme).emoticon) : "";
                        if (b4.isEmpty()) {
                            str = a2.concat(" disabled the chat theme");
                        } else {
                            str = a2 + " changed the chat theme to " + jp0.l(b4);
                        }
                        ni3Var.b = str;
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionSetChatWallPaper) {
                        ni3Var.b = a2.concat(" set a new background for this chat");
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionTopicCreate) {
                        ni3Var.b = a2 + " created topic &laquo;" + jp0.l(((TLGen_MessageAction) ((TLGen_MessageAction_messageActionTopicCreate) tL_messageActionChatCreate)).title) + "&raquo;";
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionTopicEdit) {
                        TLGen_MessageAction_messageActionTopicEdit tL_messageActionTopicEdit = (TLGen_MessageAction_messageActionTopicEdit) tL_messageActionChatCreate;
                        String str5 = ((TLGen_MessageAction) tL_messageActionTopicEdit).title;
                        if (str5 == null || str5.isEmpty()) {
                            concat2 = a2.concat(" changed the topic");
                        } else {
                            concat2 = a2 + " changed topic title to &laquo;" + jp0.l(((TLGen_MessageAction) tL_messageActionTopicEdit).title) + "&raquo;";
                        }
                        ni3Var.b = concat2;
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionSuggestProfilePhoto) {
                        ni3Var.b = a2.concat(" suggested a profile photo");
                        ni3Var.c = g(((TLGen_MessageAction) ((TLGen_MessageAction_messageActionSuggestProfilePhoto) tL_messageActionChatCreate)).photo, false, message);
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionGiftPremium) {
                        ni3Var.b = a2.concat(" sent a Telegram Premium gift");
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionGiftCode) {
                        ni3Var.b = a2.concat(" sent a Telegram Premium gift code");
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionGiftStars) {
                        ni3Var.b = a2.concat(" sent a Telegram Stars gift");
                    } else if ((tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionStarGift) || (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionStarGiftUnique)) {
                        ni3Var.b = a2.concat(" sent a gift");
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionGiveawayLaunch) {
                        ni3Var.b = "Giveaway started";
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionGiveawayResults) {
                        ni3Var.b = "Giveaway finished";
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionBoostApply) {
                        ni3Var.b = a2.concat(" boosted the group");
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionRequestedPeer) {
                        ni3Var.b = a2.concat(" shared a peer");
                    } else if (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionBotAllowed) {
                        ni3Var.b = "You allowed this bot to message you";
                    } else if ((tL_messageActionChatCreate instanceof TLRPC.TL_messageActionUserJoined) || (tL_messageActionChatCreate instanceof TLGen_MessageAction_messageActionContactSignUp)) {
                        ni3Var.b = a2.concat(" joined Telegram");
                    } else if (tL_messageActionChatCreate instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                        ni3Var.b = a2.concat(" updated profile photo");
                    } else if (tL_messageActionChatCreate instanceof TLRPC.TL_messageActionTTLChange) {
                        int i2 = ((TLGen_MessageAction) ((TLRPC.TL_messageActionTTLChange) tL_messageActionChatCreate)).ttl;
                        if (i2 > 0) {
                            concat = a2 + " set self-destruct timer to " + jp0.g(i2);
                        } else {
                            concat = a2.concat(" disabled the self-destruct timer");
                        }
                        ni3Var.b = concat;
                    }
                } catch (Throwable th) {
                    FileLog.e("ChatExport: service action parse failed for message " + message.id, th);
                }
            }
            cp0Var.s = ni3Var;
            if (((String) ni3Var.b).isEmpty()) {
                cp0Var.s.b = "Service message";
            }
        } else {
            cp0Var.o.addAll(i(message.message, message.entities));
            f(cp0Var, message);
            TLGen_MessageReactions_messageReactions tL_messageReactions = message.reactions;
            if (tL_messageReactions != null && (arrayList2 = ((TLGen_MessageReactions) tL_messageReactions).results) != null) {
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    TLRPC.ReactionCount reactionCount = (TLRPC.ReactionCount) obj;
                    fp0 fp0Var = new fp0();
                    fp0Var.d = reactionCount.count;
                    TLRPC.Reaction tL_reactionEmoji = reactionCount.reaction;
                    if (tL_reactionEmoji instanceof TLRPC.TL_reactionEmoji) {
                        fp0Var.a = b2;
                        fp0Var.b = b(((TLRPC.TL_reactionEmoji) tL_reactionEmoji).emoticon);
                    } else if (tL_reactionEmoji instanceof TLRPC.TL_reactionCustomEmoji) {
                        fp0Var.a = b;
                        fp0Var.c = String.valueOf(((TLRPC.TL_reactionCustomEmoji) tL_reactionEmoji).document_id);
                    } else if (tL_reactionEmoji instanceof TLRPC.TL_reactionPaid) {
                        fp0Var.a = b3;
                    } else {
                        b3 = 2;
                    }
                    ArrayList arrayList5 = ((TLGen_MessageReactions) message.reactions).recent_reactions;
                    if (arrayList5 != null) {
                        int size2 = arrayList5.size();
                        int i4 = b2;
                        while (i4 < size2) {
                            Object obj2 = arrayList5.get(i4);
                            i4++;
                            TLGen_MessagePeerReaction messagePeerReaction = (TLGen_MessagePeerReaction) obj2;
                            TLRPC.Reaction tL_reactionEmoji2 = messagePeerReaction.reaction;
                            TLRPC.Reaction tL_reactionEmoji3 = reactionCount.reaction;
                            if (((tL_reactionEmoji2 instanceof TLRPC.TL_reactionEmoji) && (tL_reactionEmoji3 instanceof TLRPC.TL_reactionEmoji)) ? b(((TLRPC.TL_reactionEmoji) tL_reactionEmoji2).emoticon).equals(b(((TLRPC.TL_reactionEmoji) tL_reactionEmoji3).emoticon)) : !((tL_reactionEmoji2 instanceof TLRPC.TL_reactionCustomEmoji) && (tL_reactionEmoji3 instanceof TLRPC.TL_reactionCustomEmoji)) ? !((tL_reactionEmoji2 instanceof TLRPC.TL_reactionPaid) && (tL_reactionEmoji3 instanceof TLRPC.TL_reactionPaid)) : ((TLRPC.TL_reactionCustomEmoji) tL_reactionEmoji2).document_id != ((TLRPC.TL_reactionCustomEmoji) tL_reactionEmoji3).document_id) {
                                fp0Var.e.add(Long.valueOf(j(messagePeerReaction.peer_id)));
                            }
                        }
                    }
                    cp0Var.p.add(fp0Var);
                    b = 1;
                    b2 = 0;
                    b3 = 2;
                }
            }
            TLRPC.ReplyMarkup tL_replyInlineMarkup = message.reply_markup;
            if ((tL_replyInlineMarkup instanceof TLRPC.TL_replyInlineMarkup) && (arrayList = ((TLRPC.TL_replyInlineMarkup) tL_replyInlineMarkup).rows) != null) {
                int size3 = arrayList.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = arrayList.get(i5);
                    i5++;
                    TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow = (TL_keyboard.KeyboardInlineButtonRow) obj3;
                    ArrayList arrayList6 = keyboardInlineButtonRow.buttons;
                    if (arrayList6 != null && !arrayList6.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList(keyboardInlineButtonRow.buttons.size());
                        ArrayList arrayList8 = keyboardInlineButtonRow.buttons;
                        int size4 = arrayList8.size();
                        int i6 = 0;
                        while (i6 < size4) {
                            Object obj4 = arrayList8.get(i6);
                            i6++;
                            TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj4;
                            ap0 ap0Var = new ap0();
                            ap0Var.a = (byte) 0;
                            ap0Var.b = "";
                            ap0Var.c = "";
                            ap0Var.d = "";
                            ap0Var.b = b(keyboardInlineButton.text);
                            TL_keyboard.InlineButtonType tL_inlineButtonTypeUrl = keyboardInlineButton.type;
                            if (tL_inlineButtonTypeUrl instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
                                ap0Var.a = (byte) 1;
                                ap0Var.c = b(((TL_keyboard.TL_inlineButtonTypeUrl) tL_inlineButtonTypeUrl).url);
                            } else if (tL_inlineButtonTypeUrl instanceof TL_keyboard.TL_inlineButtonTypeCallback) {
                                ap0Var.a = (byte) 2;
                                byte[] bArr = ((TL_keyboard.TL_inlineButtonTypeCallback) tL_inlineButtonTypeUrl).data;
                                ap0Var.c = bArr == null ? "" : new String(bArr, StandardCharsets.UTF_8);
                            } else if (tL_inlineButtonTypeUrl instanceof TL_keyboard.TL_inlineButtonTypeSwitchInline) {
                                TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) tL_inlineButtonTypeUrl;
                                ap0Var.a = tL_inlineButtonTypeSwitchInline.same_peer ? (byte) 4 : (byte) 3;
                                ap0Var.c = b(tL_inlineButtonTypeSwitchInline.query);
                            } else if (tL_inlineButtonTypeUrl instanceof TL_keyboard.TL_inlineButtonTypeGame) {
                                ap0Var.a = (byte) 5;
                            } else if (tL_inlineButtonTypeUrl instanceof TL_keyboard.TL_inlineButtonTypeBuy) {
                                ap0Var.a = (byte) 6;
                            } else if (tL_inlineButtonTypeUrl instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                                ap0Var.a = (byte) 10;
                            } else if (tL_inlineButtonTypeUrl instanceof TL_keyboard.TL_inlineButtonTypeWebView) {
                                ap0Var.a = (byte) 11;
                                ap0Var.c = b(((TL_keyboard.TL_inlineButtonTypeWebView) tL_inlineButtonTypeUrl).url);
                            } else if (tL_inlineButtonTypeUrl instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
                                ap0Var.a = (byte) 13;
                                ap0Var.c = b(((TL_keyboard.TL_inlineButtonTypeCopy) tL_inlineButtonTypeUrl).copy_text);
                            }
                            arrayList7.add(ap0Var);
                        }
                        cp0Var.q.add(arrayList7);
                    }
                }
            }
        }
        return cp0Var;
    }

    public final void f(cp0 cp0Var, TLRPC.Message message) {
        TLRPC.MessageMedia tL_messageMediaPhoto = message.media;
        if (tL_messageMediaPhoto == null || (tL_messageMediaPhoto instanceof TLRPC.TL_messageMediaEmpty)) {
            return;
        }
        bp0 bp0Var = cp0Var.r;
        try {
            if (tL_messageMediaPhoto instanceof TLRPC.TL_messageMediaPhoto) {
                TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto2 = (TLRPC.TL_messageMediaPhoto) tL_messageMediaPhoto;
                bp0Var.a = g(((TLRPC.MessageMedia) tL_messageMediaPhoto2).photo, ((TLRPC.MessageMedia) tL_messageMediaPhoto2).spoiler, message);
                return;
            }
            if (tL_messageMediaPhoto instanceof TLRPC.TL_messageMediaDocument) {
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tL_messageMediaPhoto;
                bp0Var.b = c(((TLRPC.MessageMedia) tL_messageMediaDocument).document, ((TLRPC.MessageMedia) tL_messageMediaDocument).spoiler, message);
                return;
            }
            if (tL_messageMediaPhoto instanceof TLRPC.TL_messageMediaContact) {
                TLRPC.TL_messageMediaContact tL_messageMediaContact = (TLRPC.TL_messageMediaContact) tL_messageMediaPhoto;
                ir5 ir5Var = new ir5((byte) 7);
                xo0 xo0Var = (xo0) ir5Var.e;
                ir5Var.b = b(((TLRPC.MessageMedia) tL_messageMediaContact).first_name);
                ir5Var.c = b(((TLRPC.MessageMedia) tL_messageMediaContact).last_name);
                ir5Var.d = b(((TLRPC.MessageMedia) tL_messageMediaContact).phone_number);
                String str = ((TLRPC.MessageMedia) tL_messageMediaContact).vcard;
                if (str != null && !str.isEmpty()) {
                    up0 up0Var = this.d;
                    if (this.e != null) {
                        int i = message.date;
                        tp0 tp0Var = up0Var.a;
                        tp0Var.e++;
                        String d = up0Var.d("contacts/contact_" + tp0Var.e + up0.a(i) + ".vcard");
                        xo0Var.a = d;
                        rp0 rp0Var = new rp0();
                        rp0Var.a = d;
                        rp0Var.k = ((TLRPC.MessageMedia) tL_messageMediaContact).vcard.getBytes(StandardCharsets.UTF_8);
                        xo0Var.b = rp0Var.k.length;
                        this.e.add(rp0Var);
                    }
                }
                bp0Var.c = ir5Var;
                return;
            }
            boolean z = false;
            if (tL_messageMediaPhoto instanceof TLRPC.TL_messageMediaGeo) {
                bp0Var.d = d(((TLRPC.MessageMedia) ((TLRPC.TL_messageMediaGeo) tL_messageMediaPhoto)).geo, 0);
                return;
            }
            if (tL_messageMediaPhoto instanceof TLRPC.TL_messageMediaGeoLive) {
                TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = (TLRPC.TL_messageMediaGeoLive) tL_messageMediaPhoto;
                bp0Var.d = d(((TLRPC.MessageMedia) tL_messageMediaGeoLive).geo, Math.max(1, ((TLRPC.MessageMedia) tL_messageMediaGeoLive).period));
                return;
            }
            if (tL_messageMediaPhoto instanceof TLRPC.TL_messageMediaVenue) {
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) tL_messageMediaPhoto;
                di diVar = new di((byte) 11);
                yo0 d2 = d(((TLRPC.MessageMedia) tL_messageMediaVenue).geo, 0);
                yo0 yo0Var = (yo0) diVar.b;
                yo0Var.a = d2.a;
                yo0Var.b = d2.b;
                yo0Var.c = d2.c;
                diVar.c = b(((TLRPC.MessageMedia) tL_messageMediaVenue).title);
                diVar.d = b(((TLRPC.MessageMedia) tL_messageMediaVenue).address);
                bp0Var.e = diVar;
                return;
            }
            if (tL_messageMediaPhoto instanceof TLRPC.TL_messageMediaGame) {
                TLRPC.TL_messageMediaGame tLRPC$TL_messageMediaGame = (TLRPC.TL_messageMediaGame) tL_messageMediaPhoto;
                di diVar2 = new di((byte) 10, z);
                diVar2.b = "";
                diVar2.c = "";
                diVar2.d = "";
                TLGen_Game tLRPC$TL_game = ((TLRPC.MessageMedia) tLRPC$TL_messageMediaGame).game;
                if (tLRPC$TL_game != null) {
                    diVar2.b = b(tLRPC$TL_game.title);
                    diVar2.c = b(((TLRPC.MessageMedia) tLRPC$TL_messageMediaGame).game.description);
                }
                bp0Var.f = diVar2;
                return;
            }
            if (!(tL_messageMediaPhoto instanceof TLRPC.TL_messageMediaInvoice)) {
                if (tL_messageMediaPhoto instanceof TLRPC.TL_messageMediaPoll) {
                    bp0Var.h = h((TLRPC.TL_messageMediaPoll) tL_messageMediaPhoto);
                    return;
                } else {
                    if ((tL_messageMediaPhoto instanceof TLRPC.TL_messageMediaWebPage) || !(tL_messageMediaPhoto instanceof TLRPC.TL_messageMediaUnsupported)) {
                        return;
                    }
                    bp0Var.i = new wv3((byte) 14);
                    return;
                }
            }
            TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice = (TLRPC.TL_messageMediaInvoice) tL_messageMediaPhoto;
            zo0 zo0Var = new zo0();
            zo0Var.a = "";
            zo0Var.b = "";
            zo0Var.c = "";
            zo0Var.a = b(((TLRPC.MessageMedia) tL_messageMediaInvoice).title);
            zo0Var.b = b(((TLRPC.MessageMedia) tL_messageMediaInvoice).description);
            zo0Var.c = b(((TLRPC.MessageMedia) tL_messageMediaInvoice).currency);
            zo0Var.d = ((TLRPC.MessageMedia) tL_messageMediaInvoice).total_amount;
            bp0Var.g = zo0Var;
        } catch (Throwable th) {
            FileLog.e("ChatExport: media parse failed for message " + message.id, th);
        }
    }

    public final dp0 g(TLRPC.Photo photo, boolean z, TLRPC.Message message) {
        ArrayList arrayList;
        ArrayList arrayList2;
        TLRPC.PhotoSize photoSize = null;
        if (photo == null) {
            return null;
        }
        dp0 dp0Var = new dp0();
        tx txVar = dp0Var.b;
        xo0 xo0Var = (xo0) txVar.c;
        dp0Var.a = photo.date;
        dp0Var.c = z;
        ArrayList arrayList3 = photo.sizes;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) obj;
                if (photoSize != null) {
                    arrayList2 = arrayList3;
                    if (photoSize2.w * photoSize2.h <= photoSize.w * photoSize.h) {
                        arrayList3 = arrayList2;
                    }
                } else {
                    arrayList2 = arrayList3;
                }
                photoSize = photoSize2;
                arrayList3 = arrayList2;
            }
        }
        if (photoSize != null) {
            txVar.a = photoSize.w;
            txVar.b = photoSize.h;
            xo0Var.b = photoSize.size;
        }
        aq0 aq0Var = this.c;
        if ((aq0Var.b & 1) == 0) {
            xo0Var.c = (byte) 2;
        } else if (xo0Var.b > aq0Var.c) {
            xo0Var.c = (byte) 3;
        } else {
            xo0Var.c = (byte) 0;
        }
        if (xo0Var.c == 0) {
            int i2 = message.date;
            if (i2 == 0) {
                i2 = dp0Var.a;
            }
            up0 up0Var = this.d;
            tp0 tp0Var = up0Var.a;
            tp0Var.a++;
            xo0Var.a = up0Var.d("photos/photo_" + tp0Var.a + up0.a(i2) + ".jpg");
            int[] a = cz7.a(txVar.a, txVar.b, 520, 520, 80, 80);
            if (a != null) {
                dp0Var.d = a[0];
                dp0Var.e = a[1];
            }
            if (photoSize != null && (arrayList = this.e) != null) {
                rp0 rp0Var = new rp0();
                rp0Var.a = xo0Var.a;
                rp0Var.b = photoSize;
                rp0Var.c = photo;
                rp0Var.d = message;
                if (dp0Var.d > 0) {
                    rp0Var.e = (short) 520;
                    rp0Var.f = (short) 520;
                    rp0Var.g = (byte) 80;
                    rp0Var.h = (byte) 80;
                }
                arrayList.add(rp0Var);
            }
        }
        return dp0Var;
    }
}

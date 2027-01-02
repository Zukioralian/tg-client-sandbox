package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tlgen.*;

public class TL_takeout {

    public static class account_finishTakeoutSession extends TLObject {
        public static final int constructor = 489050862;
        public int flags;
        public boolean success;

        @Override
        public TLObject deserializeResponse(InputSerializedData stream, int constructor, boolean exception) {
            return TLEnumObject<TLGen_Bool>.TLdeserialize(stream, constructor, exception);
        }

        @Override
        public void serializeToStream(OutputSerializedData stream) {
            stream.writeInt32(constructor);
            int flags = TLObject.setFlag(this.flags, 1, this.success);
            this.flags = flags;
            stream.writeInt32(flags);
        }
    }

    public static class account_initTakeoutSession extends TLObject {
        public static final int constructor = -1896617296;
        public boolean contacts;
        public long file_max_size;
        public boolean files;
        public int flags;
        public boolean message_channels;
        public boolean message_chats;
        public boolean message_megagroups;
        public boolean message_users;

        @Override
        public TLObject deserializeResponse(InputSerializedData stream, int constructor, boolean exception) {
            return account_takeout.TLdeserialize(stream, constructor, exception);
        }

        @Override
        public void serializeToStream(OutputSerializedData stream) {
            stream.writeInt32(constructor);
            int flags = TLObject.setFlag(this.flags, 1, this.contacts);
            this.flags = flags;
            flags = TLObject.setFlag(flags, 2, this.message_users);
            this.flags = flags;
            flags = TLObject.setFlag(flags, 4, this.message_chats);
            this.flags = flags;
            flags = TLObject.setFlag(flags, 8, this.message_megagroups);
            this.flags = flags;
            flags = TLObject.setFlag(flags, 16, this.message_channels);
            this.flags = flags;
            flags = TLObject.setFlag(flags, 32, this.files);
            this.flags = flags;
            stream.writeInt32(flags);
            if (TLObject.hasFlag(this.flags, 32)) {
                stream.writeInt64(this.file_max_size);
            }
        }
    }

    public static class account_takeout extends TLObject {
        public static final int constructor = 1304052993;
        public long id;

        public static account_takeout TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
            if (constructor != account_takeout.constructor) {
                if (exception) {
                    throw new RuntimeException(String.format("can't parse magic %x in account_takeout", constructor));
                }
                return null;
            }
            account_takeout result = new account_takeout();
            result.readParams(stream, exception);
            return result;
        }

        @Override
        public void readParams(InputSerializedData stream, boolean exception) {
            this.id = stream.readInt64(exception);
        }

        @Override
        public void serializeToStream(OutputSerializedData stream) {
            stream.writeInt32(constructor);
            stream.writeInt64(this.id);
        }
    }

    public static class invokeWithTakeout extends TLObject {
        public static final int constructor = -1398145746;
        public TLObject query;
        public long takeout_id;

        @Override
        public TLObject deserializeResponse(InputSerializedData stream, int constructor, boolean exception) {
            return this.query.deserializeResponse(stream, constructor, exception);
        }

        @Override
        public void freeResources() {
            TLObject query = this.query;
            if (query != null) {
                query.freeResources();
            }
        }

        @Override
        public void serializeToStream(OutputSerializedData stream) {
            stream.writeInt32(constructor);
            stream.writeInt64(this.takeout_id);
            this.query.serializeToStream(stream);
        }

        @Override
        public String toString() {
            return "invokeWithTakeout(" + this.takeout_id + ", " + this.query + ")";
        }
    }

    public static int parseInitDelay(TLRPC.TL_error error) {
        String text;
        int index;
        if (error == null || (text = error.text) == null || (index = text.indexOf("TAKEOUT_INIT_DELAY_")) < 0) {
            return 0;
        }
        try {
            return Integer.parseInt(error.text.substring(index + 19).trim());
        } catch (NumberFormatException ignored) {
            return 0;
        }
    }

    public static invokeWithTakeout wrap(long takeoutId, TLObject query) {
        invokeWithTakeout result = new invokeWithTakeout();
        result.takeout_id = takeoutId;
        result.query = query;
        return result;
    }
}

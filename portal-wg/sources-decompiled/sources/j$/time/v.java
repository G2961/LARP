package j$.time;

import androidx.datastore.preferences.PreferencesProto$Value;
import java.io.Externalizable;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class v implements Externalizable {
    private static final long serialVersionUID = -7683839454370182990L;
    public byte a;
    public Object b;

    public v() {
    }

    public v(byte b, Object obj) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        byte b = this.a;
        Object obj = this.b;
        objectOutput.writeByte(b);
        switch (b) {
            case 1:
                Duration duration = (Duration) obj;
                objectOutput.writeLong(duration.a);
                objectOutput.writeInt(duration.b);
                return;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                Instant instant = (Instant) obj;
                objectOutput.writeLong(instant.a);
                objectOutput.writeInt(instant.b);
                return;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                h hVar = (h) obj;
                objectOutput.writeInt(hVar.a);
                objectOutput.writeByte(hVar.b);
                objectOutput.writeByte(hVar.c);
                return;
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                ((l) obj).b0(objectOutput);
                return;
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                j jVar = (j) obj;
                h hVar2 = jVar.a;
                objectOutput.writeInt(hVar2.a);
                objectOutput.writeByte(hVar2.b);
                objectOutput.writeByte(hVar2.c);
                jVar.b.b0(objectOutput);
                return;
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                e0 e0Var = (e0) obj;
                j jVar2 = e0Var.a;
                h hVar3 = jVar2.a;
                objectOutput.writeInt(hVar3.a);
                objectOutput.writeByte(hVar3.b);
                objectOutput.writeByte(hVar3.c);
                jVar2.b.b0(objectOutput);
                e0Var.b.X(objectOutput);
                e0Var.c.P(objectOutput);
                return;
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                objectOutput.writeUTF(((c0) obj).a);
                return;
            case 8:
                ((b0) obj).X(objectOutput);
                return;
            case 9:
                t tVar = (t) obj;
                tVar.a.b0(objectOutput);
                tVar.b.X(objectOutput);
                return;
            case 10:
                r rVar = (r) obj;
                j jVar3 = rVar.a;
                h hVar4 = jVar3.a;
                objectOutput.writeInt(hVar4.a);
                objectOutput.writeByte(hVar4.b);
                objectOutput.writeByte(hVar4.c);
                jVar3.b.b0(objectOutput);
                rVar.b.X(objectOutput);
                return;
            case 11:
                objectOutput.writeInt(((x) obj).a);
                return;
            case 12:
                z zVar = (z) obj;
                objectOutput.writeInt(zVar.a);
                objectOutput.writeByte(zVar.b);
                return;
            case 13:
                p pVar = (p) obj;
                objectOutput.writeByte(pVar.a);
                objectOutput.writeByte(pVar.b);
                return;
            case 14:
                u uVar = (u) obj;
                objectOutput.writeInt(uVar.a);
                objectOutput.writeInt(uVar.b);
                objectOutput.writeInt(uVar.c);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        byte readByte = objectInput.readByte();
        this.a = readByte;
        this.b = a(readByte, objectInput);
    }

    public static Object a(byte b, ObjectInput objectInput) {
        switch (b) {
            case 1:
                Duration duration = Duration.c;
                return Duration.F(objectInput.readLong(), objectInput.readInt());
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                Instant instant = Instant.EPOCH;
                return Instant.F(objectInput.readLong(), objectInput.readInt());
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                h hVar = h.d;
                return h.X(objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                return l.W(objectInput);
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                j jVar = j.c;
                h hVar2 = h.d;
                return j.M(h.X(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), l.W(objectInput));
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                j jVar2 = j.c;
                h hVar3 = h.d;
                j M = j.M(h.X(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), l.W(objectInput));
                b0 W = b0.W(objectInput);
                a0 a0Var = (a0) a(objectInput.readByte(), objectInput);
                Objects.requireNonNull(a0Var, "zone");
                if (!(a0Var instanceof b0) || W.equals(a0Var)) {
                    return new e0(M, a0Var, W);
                }
                throw new IllegalArgumentException("ZoneId must match ZoneOffset");
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                int i = c0.c;
                String readUTF = objectInput.readUTF();
                Objects.requireNonNull(readUTF, "zoneId");
                return (readUTF.length() <= 1 || readUTF.startsWith("+") || readUTF.startsWith("-")) ? b0.S(readUTF) : (readUTF.startsWith("UTC") || readUTF.startsWith("GMT")) ? a0.M(readUTF, 3) : readUTF.startsWith("UT") ? a0.M(readUTF, 2) : c0.R(readUTF);
            case 8:
                return b0.W(objectInput);
            case 9:
                int i2 = t.c;
                return new t(l.W(objectInput), b0.W(objectInput));
            case 10:
                int i3 = r.c;
                h hVar4 = h.d;
                return new r(j.M(h.X(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), l.W(objectInput)), b0.W(objectInput));
            case 11:
                int i4 = x.b;
                return x.s(objectInput.readInt());
            case 12:
                int i5 = z.c;
                int readInt = objectInput.readInt();
                byte readByte = objectInput.readByte();
                j$.time.temporal.a.YEAR.R(readInt);
                j$.time.temporal.a.MONTH_OF_YEAR.R(readByte);
                return new z(readInt, readByte);
            case 13:
                int i6 = p.c;
                byte readByte2 = objectInput.readByte();
                byte readByte3 = objectInput.readByte();
                n M2 = n.M(readByte2);
                Objects.requireNonNull(M2, "month");
                j$.time.temporal.a.DAY_OF_MONTH.R(readByte3);
                if (readByte3 <= M2.F()) {
                    return new p(M2.getValue(), readByte3);
                }
                throw new RuntimeException("Illegal value for DayOfMonth field, value " + ((int) readByte3) + " is not valid for month " + M2.name());
            case 14:
                u uVar = u.d;
                int readInt2 = objectInput.readInt();
                int readInt3 = objectInput.readInt();
                int readInt4 = objectInput.readInt();
                return ((readInt2 | readInt3) | readInt4) == 0 ? u.d : new u(readInt2, readInt3, readInt4);
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
    }

    private Object readResolve() {
        return this.b;
    }
}

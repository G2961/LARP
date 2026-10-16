package com.google.zxing.pdf417.decoder;

import androidx.datastore.preferences.PreferencesProto$Value;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Codeword {
    public final /* synthetic */ int $r8$classId;
    public int bucket;
    public int endX;
    public int rowNumber;
    public int startX;
    public int value;

    public boolean boundsMatch() {
        int i;
        int i2;
        int i3;
        int i4 = this.startX;
        int i5 = 2;
        if ((i4 & 7) != 0) {
            int i6 = this.value;
            int i7 = this.endX;
            if (i6 > i7) {
                i3 = 1;
            } else if (i6 == i7) {
                i3 = 2;
            } else {
                i3 = 4;
            }
            if ((i3 & i4) == 0) {
                return false;
            }
        }
        if ((i4 & 112) != 0) {
            int i8 = this.value;
            int i9 = this.bucket;
            if (i8 > i9) {
                i2 = 1;
            } else if (i8 == i9) {
                i2 = 2;
            } else {
                i2 = 4;
            }
            if (((i2 << 4) & i4) == 0) {
                return false;
            }
        }
        if ((i4 & 1792) != 0) {
            int i10 = this.rowNumber;
            int i11 = this.endX;
            if (i10 > i11) {
                i = 1;
            } else if (i10 == i11) {
                i = 2;
            } else {
                i = 4;
            }
            if (((i << 8) & i4) == 0) {
                return false;
            }
        }
        if ((i4 & 28672) != 0) {
            int i12 = this.rowNumber;
            int i13 = this.bucket;
            if (i12 > i13) {
                i5 = 1;
            } else if (i12 != i13) {
                i5 = 4;
            }
            if ((i4 & (i5 << 12)) == 0) {
                return false;
            }
        }
        return true;
    }

    public boolean isValidRowNumber(int i) {
        if (i != -1 && this.bucket == (i % 3) * 3) {
            return true;
        }
        return false;
    }

    public void setRowNumberAsRowIndicatorColumn() {
        this.rowNumber = (this.bucket / 3) + ((this.value / 30) * 3);
    }

    public String toString() {
        switch (this.$r8$classId) {
            case 0:
                return this.rowNumber + "|" + this.value;
            default:
                return super.toString();
        }
    }

    public Codeword(int i, int i2, int i3, int i4, int i5) {
        this.$r8$classId = i5;
        switch (i5) {
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                this.startX = i;
                this.endX = i4;
                this.bucket = i2;
                this.value = i3;
                this.rowNumber = i2 + i3;
                return;
            default:
                this.rowNumber = -1;
                this.startX = i;
                this.endX = i2;
                this.bucket = i3;
                this.value = i4;
                return;
        }
    }
}

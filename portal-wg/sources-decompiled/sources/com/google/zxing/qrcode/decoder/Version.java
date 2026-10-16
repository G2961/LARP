package com.google.zxing.qrcode.decoder;

import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.recyclerview.widget.RecyclerView;
import com.google.zxing.ResultPoint;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Version {
    public final int[] alignmentPatternCenters;
    public final AlertDialog.Builder[] ecBlocks;
    public final int totalCodewords;
    public final int versionNumber;
    public static final int[] VERSION_DECODE_INFO = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final Version[] VERSIONS = buildVersions();

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class ECB {
        public final /* synthetic */ int $r8$classId;
        public int count;
        public int dataCodewords;

        public /* synthetic */ ECB(int i) {
            this.$r8$classId = i;
        }

        public void setFrom(RecyclerView.ViewHolder viewHolder) {
            View view = viewHolder.itemView;
            this.count = view.getLeft();
            this.dataCodewords = view.getTop();
            view.getRight();
            view.getBottom();
        }

        public ResultPoint toResultPoint() {
            return new ResultPoint(this.count, this.dataCodewords);
        }

        public String toString() {
            switch (this.$r8$classId) {
                case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                    return "<" + this.count + ' ' + this.dataCodewords + '>';
                default:
                    return super.toString();
            }
        }

        public /* synthetic */ ECB(int i, int i2, int i3) {
            this.$r8$classId = i3;
            this.count = i;
            this.dataCodewords = i2;
        }
    }

    public Version(int i, int[] iArr, AlertDialog.Builder... builderArr) {
        this.versionNumber = i;
        this.alignmentPatternCenters = iArr;
        this.ecBlocks = builderArr;
        AlertDialog.Builder builder = builderArr[0];
        int i2 = builder.mTheme;
        int i3 = 0;
        for (ECB ecb : (ECB[]) builder.P) {
            i3 += (ecb.dataCodewords + i2) * ecb.count;
        }
        this.totalCodewords = i3;
    }

    public static Version[] buildVersions() {
        int i = 0;
        int i2 = 1;
        int i3 = 16;
        int i4 = 10;
        int i5 = 13;
        int i6 = 17;
        Version version = new Version(1, new int[0], new AlertDialog.Builder(7, new ECB[]{new ECB(i2, 19, i)}), new AlertDialog.Builder(i4, new ECB[]{new ECB(i2, i3, i)}), new AlertDialog.Builder(i5, new ECB[]{new ECB(i2, i5, i)}), new AlertDialog.Builder(i6, new ECB[]{new ECB(i2, 9, i)}));
        int i7 = 28;
        int i8 = 22;
        AlertDialog.Builder[] builderArr = {new AlertDialog.Builder(i4, new ECB[]{new ECB(i2, 34, i)}), new AlertDialog.Builder(i3, new ECB[]{new ECB(i2, i7, i)}), new AlertDialog.Builder(i8, new ECB[]{new ECB(i2, i8, i)}), new AlertDialog.Builder(i7, new ECB[]{new ECB(i2, i3, i)})};
        int i9 = 2;
        Version version2 = new Version(2, new int[]{6, 18}, builderArr);
        int i10 = 26;
        Version version3 = new Version(3, new int[]{6, 22}, new AlertDialog.Builder(15, new ECB[]{new ECB(i2, 55, i)}), new AlertDialog.Builder(i10, new ECB[]{new ECB(i2, 44, i)}), new AlertDialog.Builder(18, new ECB[]{new ECB(i9, i6, i)}), new AlertDialog.Builder(i8, new ECB[]{new ECB(i9, 13, i)}));
        Version version4 = new Version(4, new int[]{6, 26}, new AlertDialog.Builder(20, new ECB[]{new ECB(i2, 80, i)}), new AlertDialog.Builder(18, new ECB[]{new ECB(i9, 32, i)}), new AlertDialog.Builder(i10, new ECB[]{new ECB(i9, 24, i)}), new AlertDialog.Builder(16, new ECB[]{new ECB(4, 9, i)}));
        int i11 = 2;
        Version version5 = new Version(5, new int[]{6, 30}, new AlertDialog.Builder(i10, new ECB[]{new ECB(i2, 108, i)}), new AlertDialog.Builder(24, new ECB[]{new ECB(i11, 43, i)}), new AlertDialog.Builder(18, new ECB[]{new ECB(i11, 15, i), new ECB(i11, 16, i)}), new AlertDialog.Builder(22, new ECB[]{new ECB(i11, 11, i), new ECB(i11, 12, i)}));
        int i12 = 4;
        Version version6 = new Version(6, new int[]{6, 34}, new AlertDialog.Builder(18, new ECB[]{new ECB(i11, 68, i)}), new AlertDialog.Builder(16, new ECB[]{new ECB(i12, 27, i)}), new AlertDialog.Builder(24, new ECB[]{new ECB(i12, 19, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(i12, 15, i)}));
        int i13 = 4;
        Version version7 = new Version(7, new int[]{6, 22, 38}, new AlertDialog.Builder(20, new ECB[]{new ECB(2, 78, i)}), new AlertDialog.Builder(18, new ECB[]{new ECB(i13, 31, i)}), new AlertDialog.Builder(18, new ECB[]{new ECB(2, 14, i), new ECB(i13, 15, i)}), new AlertDialog.Builder(26, new ECB[]{new ECB(i13, 13, i), new ECB(1, 14, i)}));
        int i14 = 2;
        Version version8 = new Version(8, new int[]{6, 24, 42}, new AlertDialog.Builder(24, new ECB[]{new ECB(i14, 97, i)}), new AlertDialog.Builder(22, new ECB[]{new ECB(i14, 38, i), new ECB(i14, 39, i)}), new AlertDialog.Builder(22, new ECB[]{new ECB(4, 18, i), new ECB(i14, 19, i)}), new AlertDialog.Builder(26, new ECB[]{new ECB(4, 14, i), new ECB(2, 15, i)}));
        int i15 = 2;
        int i16 = 4;
        Version version9 = new Version(9, new int[]{6, 26, 46}, new AlertDialog.Builder(30, new ECB[]{new ECB(i15, 116, i)}), new AlertDialog.Builder(22, new ECB[]{new ECB(3, 36, i), new ECB(i15, 37, i)}), new AlertDialog.Builder(20, new ECB[]{new ECB(i16, 16, i), new ECB(i16, 17, i)}), new AlertDialog.Builder(24, new ECB[]{new ECB(i16, 12, i), new ECB(i16, 13, i)}));
        int i17 = 2;
        Version version10 = new Version(10, new int[]{6, 28, 50}, new AlertDialog.Builder(18, new ECB[]{new ECB(i17, 68, i), new ECB(i17, 69, i)}), new AlertDialog.Builder(26, new ECB[]{new ECB(4, 43, i), new ECB(1, 44, i)}), new AlertDialog.Builder(24, new ECB[]{new ECB(6, 19, i), new ECB(2, 20, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(6, 15, i), new ECB(2, 16, i)}));
        int i18 = 4;
        Version version11 = new Version(11, new int[]{6, 30, 54}, new AlertDialog.Builder(20, new ECB[]{new ECB(i18, 81, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(1, 50, i), new ECB(i18, 51, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(i18, 22, i), new ECB(i18, 23, i)}), new AlertDialog.Builder(24, new ECB[]{new ECB(3, 12, i), new ECB(8, 13, i)}));
        int i19 = 2;
        int i20 = 6;
        int i21 = 4;
        Version version12 = new Version(12, new int[]{6, 32, 58}, new AlertDialog.Builder(24, new ECB[]{new ECB(i19, 92, i), new ECB(i19, 93, i)}), new AlertDialog.Builder(22, new ECB[]{new ECB(i20, 36, i), new ECB(i19, 37, i)}), new AlertDialog.Builder(26, new ECB[]{new ECB(4, 20, i), new ECB(i20, 21, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(7, 14, i), new ECB(i21, 15, i)}));
        AlertDialog.Builder builder = new AlertDialog.Builder(26, new ECB[]{new ECB(i21, 107, i)});
        int i22 = 8;
        AlertDialog.Builder builder2 = new AlertDialog.Builder(22, new ECB[]{new ECB(i22, 37, i), new ECB(1, 38, i)});
        AlertDialog.Builder builder3 = new AlertDialog.Builder(24, new ECB[]{new ECB(i22, 20, i), new ECB(4, 21, i)});
        int i23 = 12;
        Version version13 = new Version(13, new int[]{6, 34, 62}, builder, builder2, builder3, new AlertDialog.Builder(22, new ECB[]{new ECB(i23, 11, i), new ECB(4, i23, i)}));
        AlertDialog.Builder builder4 = new AlertDialog.Builder(30, new ECB[]{new ECB(3, 115, i), new ECB(1, 116, i)});
        ECB ecb = new ECB(4, 40, i);
        int i24 = 5;
        Version version14 = new Version(14, new int[]{6, 26, 46, 66}, builder4, new AlertDialog.Builder(24, new ECB[]{ecb, new ECB(i24, 41, i)}), new AlertDialog.Builder(20, new ECB[]{new ECB(11, 16, i), new ECB(i24, 17, i)}), new AlertDialog.Builder(24, new ECB[]{new ECB(11, 12, i), new ECB(5, 13, i)}));
        int i25 = 5;
        int i26 = 24;
        Version version15 = new Version(15, new int[]{6, 26, 48, 70}, new AlertDialog.Builder(22, new ECB[]{new ECB(i25, 87, i), new ECB(1, 88, i)}), new AlertDialog.Builder(i26, new ECB[]{new ECB(i25, 41, i), new ECB(i25, 42, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(i25, i26, i), new ECB(7, 25, i)}), new AlertDialog.Builder(24, new ECB[]{new ECB(11, 12, i), new ECB(7, 13, i)}));
        Version version16 = new Version(16, new int[]{6, 26, 50, 74}, new AlertDialog.Builder(24, new ECB[]{new ECB(5, 98, i), new ECB(1, 99, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(7, 45, i), new ECB(3, 46, i)}), new AlertDialog.Builder(24, new ECB[]{new ECB(15, 19, i), new ECB(2, 20, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(3, 15, i), new ECB(13, 16, i)}));
        int i27 = 1;
        int i28 = 28;
        Version version17 = new Version(17, new int[]{6, 30, 54, 78}, new AlertDialog.Builder(i28, new ECB[]{new ECB(i27, 107, i), new ECB(5, 108, i)}), new AlertDialog.Builder(i28, new ECB[]{new ECB(10, 46, i), new ECB(i27, 47, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(i27, 22, i), new ECB(15, 23, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(2, 14, i), new ECB(17, 15, i)}));
        Version version18 = new Version(18, new int[]{6, 30, 56, 82}, new AlertDialog.Builder(30, new ECB[]{new ECB(5, 120, i), new ECB(1, 121, i)}), new AlertDialog.Builder(26, new ECB[]{new ECB(9, 43, i), new ECB(4, 44, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(17, 22, i), new ECB(1, 23, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(2, 14, i), new ECB(19, 15, i)}));
        int i29 = 3;
        Version version19 = new Version(19, new int[]{6, 30, 58, 86}, new AlertDialog.Builder(28, new ECB[]{new ECB(i29, 113, i), new ECB(4, 114, i)}), new AlertDialog.Builder(26, new ECB[]{new ECB(i29, 44, i), new ECB(11, 45, i)}), new AlertDialog.Builder(26, new ECB[]{new ECB(17, 21, i), new ECB(4, 22, i)}), new AlertDialog.Builder(26, new ECB[]{new ECB(9, 13, i), new ECB(16, 14, i)}));
        int i30 = 3;
        AlertDialog.Builder builder5 = new AlertDialog.Builder(28, new ECB[]{new ECB(i30, 107, i), new ECB(5, 108, i)});
        AlertDialog.Builder builder6 = new AlertDialog.Builder(26, new ECB[]{new ECB(i30, 41, i), new ECB(13, 42, i)});
        AlertDialog.Builder builder7 = new AlertDialog.Builder(30, new ECB[]{new ECB(15, 24, i), new ECB(5, 25, i)});
        int i31 = 15;
        ECB[] ecbArr = {new ECB(i31, i31, i), new ECB(10, 16, i)};
        int i32 = 28;
        Version version20 = new Version(20, new int[]{6, 34, 62, 90}, builder5, builder6, builder7, new AlertDialog.Builder(i32, ecbArr));
        int i33 = 4;
        int i34 = 17;
        Version version21 = new Version(21, new int[]{6, 28, 50, 72, 94}, new AlertDialog.Builder(i32, new ECB[]{new ECB(i33, 116, i), new ECB(i33, 117, i)}), new AlertDialog.Builder(26, new ECB[]{new ECB(i34, 42, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(i34, 22, i), new ECB(6, 23, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(19, 16, i), new ECB(6, 17, i)}));
        int i35 = 7;
        ECB[] ecbArr2 = {new ECB(2, 111, i), new ECB(i35, 112, i)};
        int i36 = 28;
        Version version22 = new Version(22, new int[]{6, 26, 50, 74, 98}, new AlertDialog.Builder(i36, ecbArr2), new AlertDialog.Builder(i36, new ECB[]{new ECB(17, 46, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(i35, 24, i), new ECB(16, 25, i)}), new AlertDialog.Builder(24, new ECB[]{new ECB(34, 13, i)}));
        AlertDialog.Builder builder8 = new AlertDialog.Builder(30, new ECB[]{new ECB(4, 121, i), new ECB(5, 122, i)});
        AlertDialog.Builder builder9 = new AlertDialog.Builder(28, new ECB[]{new ECB(4, 47, i), new ECB(14, 48, i)});
        AlertDialog.Builder builder10 = new AlertDialog.Builder(30, new ECB[]{new ECB(11, 24, i), new ECB(14, 25, i)});
        int i37 = 16;
        Version version23 = new Version(23, new int[]{6, 30, 54, 78, 102}, builder8, builder9, builder10, new AlertDialog.Builder(30, new ECB[]{new ECB(i37, 15, i), new ECB(14, i37, i)}));
        int i38 = 6;
        AlertDialog.Builder builder11 = new AlertDialog.Builder(30, new ECB[]{new ECB(i38, 117, i), new ECB(4, 118, i)});
        AlertDialog.Builder builder12 = new AlertDialog.Builder(28, new ECB[]{new ECB(i38, 45, i), new ECB(14, 46, i)});
        int i39 = 16;
        int i40 = 30;
        Version version24 = new Version(24, new int[]{6, 28, 54, 80, 106}, builder11, builder12, new AlertDialog.Builder(i40, new ECB[]{new ECB(11, 24, i), new ECB(i39, 25, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(i40, i39, i), new ECB(2, 17, i)}));
        int i41 = 8;
        int i42 = 22;
        Version version25 = new Version(25, new int[]{6, 32, 58, 84, 110}, new AlertDialog.Builder(26, new ECB[]{new ECB(i41, 106, i), new ECB(4, 107, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(i41, 47, i), new ECB(13, 48, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(7, 24, i), new ECB(i42, 25, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(i42, 15, i), new ECB(13, 16, i)}));
        int i43 = 28;
        Version version26 = new Version(26, new int[]{6, 30, 58, 86, 114}, new AlertDialog.Builder(i43, new ECB[]{new ECB(10, 114, i), new ECB(2, 115, i)}), new AlertDialog.Builder(i43, new ECB[]{new ECB(19, 46, i), new ECB(4, 47, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(i43, 22, i), new ECB(6, 23, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(33, 16, i), new ECB(4, 17, i)}));
        int i44 = 30;
        Version version27 = new Version(27, new int[]{6, 34, 62, 90, 118}, new AlertDialog.Builder(i44, new ECB[]{new ECB(8, 122, i), new ECB(4, 123, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(22, 45, i), new ECB(3, 46, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(8, 23, i), new ECB(26, 24, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(12, 15, i), new ECB(28, 16, i)}));
        int i45 = 3;
        Version version28 = new Version(28, new int[]{6, 26, 50, 74, 98, 122}, new AlertDialog.Builder(30, new ECB[]{new ECB(i45, 117, i), new ECB(10, 118, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(i45, 45, i), new ECB(23, 46, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(4, 24, i), new ECB(31, 25, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(11, 15, i), new ECB(31, 16, i)}));
        int i46 = 7;
        Version version29 = new Version(29, new int[]{6, 30, 54, 78, 102, 126}, new AlertDialog.Builder(30, new ECB[]{new ECB(i46, 116, i), new ECB(i46, 117, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(21, 45, i), new ECB(i46, 46, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(1, 23, i), new ECB(37, 24, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(19, 15, i), new ECB(26, 16, i)}));
        int i47 = 10;
        AlertDialog.Builder builder13 = new AlertDialog.Builder(30, new ECB[]{new ECB(5, 115, i), new ECB(i47, 116, i)});
        AlertDialog.Builder builder14 = new AlertDialog.Builder(28, new ECB[]{new ECB(19, 47, i), new ECB(i47, 48, i)});
        int i48 = 15;
        int i49 = 25;
        int i50 = 30;
        Version version30 = new Version(30, new int[]{6, 26, 52, 78, 104, 130}, builder13, builder14, new AlertDialog.Builder(30, new ECB[]{new ECB(i48, 24, i), new ECB(i49, i49, i)}), new AlertDialog.Builder(i50, new ECB[]{new ECB(23, i48, i), new ECB(25, 16, i)}));
        int i51 = 30;
        Version version31 = new Version(31, new int[]{6, 30, 56, 82, 108, 134}, new AlertDialog.Builder(i50, new ECB[]{new ECB(13, 115, i), new ECB(3, 116, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(2, 46, i), new ECB(29, 47, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(42, 24, i), new ECB(1, 25, i)}), new AlertDialog.Builder(i51, new ECB[]{new ECB(23, 15, i), new ECB(28, 16, i)}));
        int i52 = 10;
        Version version32 = new Version(32, new int[]{6, 34, 60, 86, 112, 138}, new AlertDialog.Builder(i51, new ECB[]{new ECB(17, 115, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(i52, 46, i), new ECB(23, 47, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(i52, 24, i), new ECB(35, 25, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(19, 15, i), new ECB(35, 16, i)}));
        int i53 = 30;
        Version version33 = new Version(33, new int[]{6, 30, 58, 86, 114, 142}, new AlertDialog.Builder(i53, new ECB[]{new ECB(17, 115, i), new ECB(1, 116, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(14, 46, i), new ECB(21, 47, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(29, 24, i), new ECB(19, 25, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(11, 15, i), new ECB(46, 16, i)}));
        Version version34 = new Version(34, new int[]{6, 34, 62, 90, 118, 146}, new AlertDialog.Builder(30, new ECB[]{new ECB(13, 115, i), new ECB(6, 116, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(14, 46, i), new ECB(23, 47, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(44, 24, i), new ECB(7, 25, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(59, 16, i), new ECB(1, 17, i)}));
        int i54 = 12;
        Version version35 = new Version(35, new int[]{6, 30, 54, 78, 102, 126, 150}, new AlertDialog.Builder(30, new ECB[]{new ECB(i54, 121, i), new ECB(7, 122, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(i54, 47, i), new ECB(26, 48, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(39, 24, i), new ECB(14, 25, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(22, 15, i), new ECB(41, 16, i)}));
        int i55 = 6;
        int i56 = 30;
        Version version36 = new Version(36, new int[]{6, 24, 50, 76, 102, 128, 154}, new AlertDialog.Builder(i56, new ECB[]{new ECB(i55, 121, i), new ECB(14, 122, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(i55, 47, i), new ECB(34, 48, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(46, 24, i), new ECB(10, 25, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(2, 15, i), new ECB(64, 16, i)}));
        int i57 = 30;
        Version version37 = new Version(37, new int[]{6, 28, 54, 80, 106, 132, 158}, new AlertDialog.Builder(i57, new ECB[]{new ECB(17, 122, i), new ECB(4, 123, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(29, 46, i), new ECB(14, 47, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(49, 24, i), new ECB(10, 25, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(24, 15, i), new ECB(46, 16, i)}));
        Version version38 = new Version(38, new int[]{6, 32, 58, 84, 110, 136, 162}, new AlertDialog.Builder(30, new ECB[]{new ECB(4, 122, i), new ECB(18, 123, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(13, 46, i), new ECB(32, 47, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(48, 24, i), new ECB(14, 25, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(42, 15, i), new ECB(32, 16, i)}));
        Version version39 = new Version(39, new int[]{6, 26, 54, 82, 110, 138, 166}, new AlertDialog.Builder(30, new ECB[]{new ECB(20, 117, i), new ECB(4, 118, i)}), new AlertDialog.Builder(28, new ECB[]{new ECB(40, 47, i), new ECB(7, 48, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(43, 24, i), new ECB(22, 25, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(10, 15, i), new ECB(67, 16, i)}));
        int i58 = 30;
        AlertDialog.Builder builder15 = new AlertDialog.Builder(i58, new ECB[]{new ECB(19, 118, i), new ECB(6, 119, i)});
        int i59 = 34;
        return new Version[]{version, version2, version3, version4, version5, version6, version7, version8, version9, version10, version11, version12, version13, version14, version15, version16, version17, version18, version19, version20, version21, version22, version23, version24, version25, version26, version27, version28, version29, version30, version31, version32, version33, version34, version35, version36, version37, version38, version39, new Version(40, new int[]{6, 30, 58, 86, 114, 142, 170}, builder15, new AlertDialog.Builder(28, new ECB[]{new ECB(18, 47, i), new ECB(31, 48, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(i59, 24, i), new ECB(i59, 25, i)}), new AlertDialog.Builder(30, new ECB[]{new ECB(20, 15, i), new ECB(61, 16, i)}))};
    }

    public static Version decodeVersionInformation(int i) {
        int i2 = Integer.MAX_VALUE;
        int i3 = 0;
        for (int i4 = 0; i4 < 34; i4++) {
            int i5 = VERSION_DECODE_INFO[i4];
            if (i5 == i) {
                return getVersionForNumber(i4 + 7);
            }
            int bitCount = Integer.bitCount(i5 ^ i);
            if (bitCount < i2) {
                i3 = i4 + 7;
                i2 = bitCount;
            }
        }
        if (i2 <= 3) {
            return getVersionForNumber(i3);
        }
        return null;
    }

    public static Version getVersionForNumber(int i) {
        if (i > 0 && i <= 40) {
            return VERSIONS[i - 1];
        }
        throw new IllegalArgumentException();
    }

    public final String toString() {
        return String.valueOf(this.versionNumber);
    }
}

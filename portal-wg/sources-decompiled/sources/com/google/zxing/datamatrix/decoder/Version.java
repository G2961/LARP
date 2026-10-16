package com.google.zxing.datamatrix.decoder;

import androidx.appcompat.app.AlertDialog;
import com.google.zxing.qrcode.decoder.Version;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class Version {
    public static final Version[] VERSIONS;
    public final int dataRegionSizeColumns;
    public final int dataRegionSizeRows;
    public final AlertDialog.Builder ecBlocks;
    public final int symbolSizeColumns;
    public final int symbolSizeRows;
    public final int totalCodewords;
    public final int versionNumber;

    /* JADX WARN: Type inference failed for: r1v25, types: [java.lang.Object, androidx.appcompat.app.AlertDialog$Builder] */
    static {
        Version version = new Version(1, 10, 10, 8, 8, new AlertDialog.Builder(5, new Version.ECB(1, 3, 4)));
        Version version2 = new Version(2, 12, 12, 10, 10, new AlertDialog.Builder(7, new Version.ECB(1, 5, 4)));
        Version version3 = new Version(3, 14, 14, 12, 12, new AlertDialog.Builder(10, new Version.ECB(1, 8, 4)));
        Version version4 = new Version(4, 16, 16, 14, 14, new AlertDialog.Builder(12, new Version.ECB(1, 12, 4)));
        Version version5 = new Version(5, 18, 18, 16, 16, new AlertDialog.Builder(14, new Version.ECB(1, 18, 4)));
        Version version6 = new Version(6, 20, 20, 18, 18, new AlertDialog.Builder(18, new Version.ECB(1, 22, 4)));
        Version version7 = new Version(7, 22, 22, 20, 20, new AlertDialog.Builder(20, new Version.ECB(1, 30, 4)));
        Version version8 = new Version(8, 24, 24, 22, 22, new AlertDialog.Builder(24, new Version.ECB(1, 36, 4)));
        Version version9 = new Version(9, 26, 26, 24, 24, new AlertDialog.Builder(28, new Version.ECB(1, 44, 4)));
        Version version10 = new Version(10, 32, 32, 14, 14, new AlertDialog.Builder(36, new Version.ECB(1, 62, 4)));
        Version version11 = new Version(11, 36, 36, 16, 16, new AlertDialog.Builder(42, new Version.ECB(1, 86, 4)));
        Version version12 = new Version(12, 40, 40, 18, 18, new AlertDialog.Builder(48, new Version.ECB(1, 114, 4)));
        Version version13 = new Version(13, 44, 44, 20, 20, new AlertDialog.Builder(56, new Version.ECB(1, 144, 4)));
        Version version14 = new Version(14, 48, 48, 22, 22, new AlertDialog.Builder(68, new Version.ECB(1, 174, 4)));
        Version version15 = new Version(15, 52, 52, 24, 24, new AlertDialog.Builder(42, new Version.ECB(2, 102, 4)));
        Version version16 = new Version(16, 64, 64, 14, 14, new AlertDialog.Builder(56, new Version.ECB(2, 140, 4)));
        Version version17 = new Version(17, 72, 72, 16, 16, new AlertDialog.Builder(36, new Version.ECB(4, 92, 4)));
        Version version18 = new Version(18, 80, 80, 18, 18, new AlertDialog.Builder(48, new Version.ECB(4, 114, 4)));
        Version version19 = new Version(19, 88, 88, 20, 20, new AlertDialog.Builder(56, new Version.ECB(4, 144, 4)));
        Version version20 = new Version(20, 96, 96, 22, 22, new AlertDialog.Builder(68, new Version.ECB(4, 174, 4)));
        Version version21 = new Version(21, 104, 104, 24, 24, new AlertDialog.Builder(56, new Version.ECB(6, 136, 4)));
        Version version22 = new Version(22, 120, 120, 18, 18, new AlertDialog.Builder(68, new Version.ECB(6, 175, 4)));
        Version version23 = new Version(23, 132, 132, 20, 20, new AlertDialog.Builder(62, new Version.ECB(8, 163, 4)));
        Version.ECB ecb = new Version.ECB(8, 156, 4);
        Version.ECB ecb2 = new Version.ECB(2, 155, 4);
        ?? obj = new Object();
        obj.mTheme = 62;
        obj.P = new Version.ECB[]{ecb, ecb2};
        VERSIONS = new Version[]{version, version2, version3, version4, version5, version6, version7, version8, version9, version10, version11, version12, version13, version14, version15, version16, version17, version18, version19, version20, version21, version22, version23, new Version(24, 144, 144, 22, 22, obj), new Version(25, 8, 18, 6, 16, new AlertDialog.Builder(7, new Version.ECB(1, 5, 4))), new Version(26, 8, 32, 6, 14, new AlertDialog.Builder(11, new Version.ECB(1, 10, 4))), new Version(27, 12, 26, 10, 24, new AlertDialog.Builder(14, new Version.ECB(1, 16, 4))), new Version(28, 12, 36, 10, 16, new AlertDialog.Builder(18, new Version.ECB(1, 22, 4))), new Version(29, 16, 36, 14, 16, new AlertDialog.Builder(24, new Version.ECB(1, 32, 4))), new Version(30, 16, 48, 14, 22, new AlertDialog.Builder(28, new Version.ECB(1, 49, 4)))};
    }

    public Version(int i, int i2, int i3, int i4, int i5, AlertDialog.Builder builder) {
        this.versionNumber = i;
        this.symbolSizeRows = i2;
        this.symbolSizeColumns = i3;
        this.dataRegionSizeRows = i4;
        this.dataRegionSizeColumns = i5;
        this.ecBlocks = builder;
        int i6 = builder.mTheme;
        int i7 = 0;
        for (Version.ECB ecb : (Version.ECB[]) builder.P) {
            i7 += (ecb.dataCodewords + i6) * ecb.count;
        }
        this.totalCodewords = i7;
    }

    public final String toString() {
        return String.valueOf(this.versionNumber);
    }
}

package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import androidx.collection.internal.Lock;
import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class Encoding {
    public static final Lock EMPTY_DIAGNOSTICS = new Lock(26);
    public static final byte[] MAGIC_PROF = {112, 114, 111, 0};
    public static final byte[] MAGIC_PROFM = {112, 114, 109, 0};
    public static final byte[] V015_S = {48, 49, 53, 0};
    public static final byte[] V010_P = {48, 49, 48, 0};
    public static final byte[] V009_O_MR1 = {48, 48, 57, 0};
    public static final byte[] V005_O = {48, 48, 53, 0};
    public static final byte[] V001_N = {48, 48, 49, 0};
    public static final byte[] METADATA_V001_N = {48, 48, 49, 0};
    public static final byte[] METADATA_V002 = {48, 48, 50, 0};

    public static byte[] compress(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    public static byte[] createCompressibleBody(DexProfileData[] dexProfileDataArr, byte[] bArr) {
        int i = 0;
        for (DexProfileData dexProfileData : dexProfileDataArr) {
            i += ((((dexProfileData.numMethodIds * 2) + 7) & (-8)) / 8) + (dexProfileData.classSetSize * 2) + generateDexKey(dexProfileData.apkName, dexProfileData.dexName, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + dexProfileData.hotMethodRegionSize;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i);
        if (Arrays.equals(bArr, V009_O_MR1)) {
            for (DexProfileData dexProfileData2 : dexProfileDataArr) {
                writeLineHeader(byteArrayOutputStream, dexProfileData2, generateDexKey(dexProfileData2.apkName, dexProfileData2.dexName, bArr));
                writeMethodsWithInlineCaches(byteArrayOutputStream, dexProfileData2);
                int[] iArr = dexProfileData2.classes;
                int length = iArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = iArr[i2];
                    writeUInt16(byteArrayOutputStream, i4 - i3);
                    i2++;
                    i3 = i4;
                }
                writeMethodBitmap(byteArrayOutputStream, dexProfileData2);
            }
        } else {
            for (DexProfileData dexProfileData3 : dexProfileDataArr) {
                writeLineHeader(byteArrayOutputStream, dexProfileData3, generateDexKey(dexProfileData3.apkName, dexProfileData3.dexName, bArr));
            }
            for (DexProfileData dexProfileData4 : dexProfileDataArr) {
                writeMethodsWithInlineCaches(byteArrayOutputStream, dexProfileData4);
                int[] iArr2 = dexProfileData4.classes;
                int length2 = iArr2.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length2) {
                    int i7 = iArr2[i5];
                    writeUInt16(byteArrayOutputStream, i7 - i6);
                    i5++;
                    i6 = i7;
                }
                writeMethodBitmap(byteArrayOutputStream, dexProfileData4);
            }
        }
        if (byteArrayOutputStream.size() == i) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i);
    }

    public static boolean deleteFilesRecursively(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return false;
            }
            boolean z = true;
            for (File file2 : listFiles) {
                if (deleteFilesRecursively(file2) && z) {
                    z = true;
                } else {
                    z = false;
                }
            }
            return z;
        }
        file.delete();
        return true;
    }

    public static String generateDexKey(String str, String str2, byte[] bArr) {
        Object obj;
        byte[] bArr2 = V001_N;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = V005_O;
        String str3 = "!";
        if (!equals && !Arrays.equals(bArr, bArr3)) {
            obj = "!";
        } else {
            obj = ":";
        }
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (!str2.contains("!") && !str2.contains(":")) {
                if (!str2.endsWith(".apk")) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    if (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) {
                        str3 = ":";
                    }
                    sb.append(str3);
                    sb.append(str2);
                    return sb.toString();
                }
            } else {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            }
        }
        return str2;
    }

    public static void noteProfileWrittenFor(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    public static byte[] read(InputStream inputStream, int i) {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int read = inputStream.read(bArr, i2, i - i2);
            if (read >= 0) {
                i2 += read;
            } else {
                throw new IllegalStateException(Fragment$$ExternalSyntheticOutline0.m("Not enough bytes to read: ", i));
            }
        }
        return bArr;
    }

    public static int[] readClasses(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += (int) readUInt(byteArrayInputStream, 2);
            iArr[i3] = i2;
        }
        return iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if (r0.finished() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        throw new java.lang.IllegalStateException("Inflater did not finish");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] readCompressed(FileInputStream fileInputStream, int i, int i2) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[2048];
            int i3 = 0;
            int i4 = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
                int read = fileInputStream.read(bArr2);
                if (read >= 0) {
                    inflater.setInput(bArr2, 0, read);
                    try {
                        i4 += inflater.inflate(bArr, i4, i2 - i4);
                        i3 += read;
                    } catch (DataFormatException e) {
                        throw new IllegalStateException(e.getMessage());
                    }
                } else {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i + " bytes");
                }
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i + " actual=" + i3);
        } finally {
            inflater.end();
        }
    }

    public static DexProfileData[] readMeta(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, DexProfileData[] dexProfileDataArr) {
        byte[] bArr3 = METADATA_V001_N;
        if (Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(V015_S, bArr2)) {
                if (Arrays.equals(bArr, bArr3)) {
                    int readUInt = (int) readUInt(fileInputStream, 1);
                    byte[] readCompressed = readCompressed(fileInputStream, (int) readUInt(fileInputStream, 4), (int) readUInt(fileInputStream, 4));
                    if (fileInputStream.read() <= 0) {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(readCompressed);
                        try {
                            DexProfileData[] readMetadataForNBody = readMetadataForNBody(byteArrayInputStream, readUInt, dexProfileDataArr);
                            byteArrayInputStream.close();
                            return readMetadataForNBody;
                        } catch (Throwable th) {
                            try {
                                byteArrayInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    throw new IllegalStateException("Content found after the end of file");
                }
                throw new IllegalStateException("Unsupported meta version");
            }
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (Arrays.equals(bArr, METADATA_V002)) {
            int readUInt2 = (int) readUInt(fileInputStream, 2);
            byte[] readCompressed2 = readCompressed(fileInputStream, (int) readUInt(fileInputStream, 4), (int) readUInt(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(readCompressed2);
                try {
                    DexProfileData[] readMetadataV002Body = readMetadataV002Body(byteArrayInputStream2, bArr2, readUInt2, dexProfileDataArr);
                    byteArrayInputStream2.close();
                    return readMetadataV002Body;
                } catch (Throwable th3) {
                    try {
                        byteArrayInputStream2.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
            throw new IllegalStateException("Content found after the end of file");
        }
        throw new IllegalStateException("Unsupported meta version");
    }

    public static DexProfileData[] readMetadataForNBody(ByteArrayInputStream byteArrayInputStream, int i, DexProfileData[] dexProfileDataArr) {
        if (byteArrayInputStream.available() == 0) {
            return new DexProfileData[0];
        }
        if (i == dexProfileDataArr.length) {
            String[] strArr = new String[i];
            int[] iArr = new int[i];
            for (int i2 = 0; i2 < i; i2++) {
                int readUInt = (int) readUInt(byteArrayInputStream, 2);
                iArr[i2] = (int) readUInt(byteArrayInputStream, 2);
                strArr[i2] = new String(read(byteArrayInputStream, readUInt), StandardCharsets.UTF_8);
            }
            for (int i3 = 0; i3 < i; i3++) {
                DexProfileData dexProfileData = dexProfileDataArr[i3];
                if (dexProfileData.dexName.equals(strArr[i3])) {
                    int i4 = iArr[i3];
                    dexProfileData.classSetSize = i4;
                    dexProfileData.classes = readClasses(byteArrayInputStream, i4);
                } else {
                    throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
                }
            }
            return dexProfileDataArr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static DexProfileData[] readMetadataV002Body(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, DexProfileData[] dexProfileDataArr) {
        String str;
        if (byteArrayInputStream.available() == 0) {
            return new DexProfileData[0];
        }
        if (i == dexProfileDataArr.length) {
            for (int i2 = 0; i2 < i; i2++) {
                readUInt(byteArrayInputStream, 2);
                String str2 = new String(read(byteArrayInputStream, (int) readUInt(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
                long readUInt = readUInt(byteArrayInputStream, 4);
                int readUInt2 = (int) readUInt(byteArrayInputStream, 2);
                DexProfileData dexProfileData = null;
                if (dexProfileDataArr.length > 0) {
                    int indexOf = str2.indexOf("!");
                    if (indexOf < 0) {
                        indexOf = str2.indexOf(":");
                    }
                    if (indexOf > 0) {
                        str = str2.substring(indexOf + 1);
                    } else {
                        str = str2;
                    }
                    int i3 = 0;
                    while (true) {
                        if (i3 >= dexProfileDataArr.length) {
                            break;
                        }
                        if (dexProfileDataArr[i3].dexName.equals(str)) {
                            dexProfileData = dexProfileDataArr[i3];
                            break;
                        }
                        i3++;
                    }
                }
                if (dexProfileData != null) {
                    dexProfileData.mTypeIdCount = readUInt;
                    int[] readClasses = readClasses(byteArrayInputStream, readUInt2);
                    if (Arrays.equals(bArr, V001_N)) {
                        dexProfileData.classSetSize = readUInt2;
                        dexProfileData.classes = readClasses;
                    }
                } else {
                    throw new IllegalStateException("Missing profile key: ".concat(str2));
                }
            }
            return dexProfileDataArr;
        }
        throw new IllegalStateException("Mismatched number of dex files found in metadata");
    }

    public static DexProfileData[] readProfile(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (Arrays.equals(bArr, V010_P)) {
            int readUInt = (int) readUInt(fileInputStream, 1);
            byte[] readCompressed = readCompressed(fileInputStream, (int) readUInt(fileInputStream, 4), (int) readUInt(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(readCompressed);
                try {
                    DexProfileData[] readUncompressedBody = readUncompressedBody(byteArrayInputStream, str, readUInt);
                    byteArrayInputStream.close();
                    return readUncompressedBody;
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            throw new IllegalStateException("Content found after the end of file");
        }
        throw new IllegalStateException("Unsupported version");
    }

    public static long readUInt(InputStream inputStream, int i) {
        byte[] read = read(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += (read[i2] & 255) << (i2 * 8);
        }
        return j;
    }

    public static DexProfileData[] readUncompressedBody(ByteArrayInputStream byteArrayInputStream, String str, int i) {
        int i2;
        int i3 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new DexProfileData[0];
        }
        DexProfileData[] dexProfileDataArr = new DexProfileData[i];
        for (int i4 = 0; i4 < i; i4++) {
            int readUInt = (int) readUInt(byteArrayInputStream, 2);
            int readUInt2 = (int) readUInt(byteArrayInputStream, 2);
            dexProfileDataArr[i4] = new DexProfileData(str, new String(read(byteArrayInputStream, readUInt), StandardCharsets.UTF_8), readUInt(byteArrayInputStream, 4), readUInt2, (int) readUInt(byteArrayInputStream, 4), (int) readUInt(byteArrayInputStream, 4), new int[readUInt2], new TreeMap());
        }
        int i5 = 0;
        while (i5 < i) {
            DexProfileData dexProfileData = dexProfileDataArr[i5];
            int available = byteArrayInputStream.available();
            int i6 = dexProfileData.hotMethodRegionSize;
            int i7 = dexProfileData.numMethodIds;
            TreeMap treeMap = dexProfileData.methods;
            int i8 = available - i6;
            int i9 = i3;
            while (byteArrayInputStream.available() > i8) {
                i9 += (int) readUInt(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(i9), 1);
                int readUInt3 = (int) readUInt(byteArrayInputStream, 2);
                while (readUInt3 > 0) {
                    readUInt(byteArrayInputStream, 2);
                    int readUInt4 = (int) readUInt(byteArrayInputStream, 1);
                    if (readUInt4 != 6 && readUInt4 != 7) {
                        while (readUInt4 > 0) {
                            readUInt(byteArrayInputStream, 1);
                            int i10 = i3;
                            int i11 = i5;
                            for (int readUInt5 = (int) readUInt(byteArrayInputStream, 1); readUInt5 > 0; readUInt5--) {
                                readUInt(byteArrayInputStream, 2);
                            }
                            readUInt4--;
                            i3 = i10;
                            i5 = i11;
                        }
                    }
                    readUInt3--;
                    i3 = i3;
                    i5 = i5;
                }
            }
            int i12 = i3;
            int i13 = i5;
            if (byteArrayInputStream.available() == i8) {
                dexProfileData.classes = readClasses(byteArrayInputStream, dexProfileData.classSetSize);
                BitSet valueOf = BitSet.valueOf(read(byteArrayInputStream, (((i7 * 2) + 7) & (-8)) / 8));
                for (int i14 = i12; i14 < i7; i14++) {
                    if (valueOf.get(i14)) {
                        i2 = 2;
                    } else {
                        i2 = i12;
                    }
                    if (valueOf.get(i14 + i7)) {
                        i2 |= 4;
                    }
                    if (i2 != 0) {
                        Integer num = (Integer) treeMap.get(Integer.valueOf(i14));
                        if (num == null) {
                            num = Integer.valueOf(i12);
                        }
                        treeMap.put(Integer.valueOf(i14), Integer.valueOf(i2 | num.intValue()));
                    }
                }
                i5 = i13 + 1;
                i3 = i12;
            } else {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
        }
        return dexProfileDataArr;
    }

    /* JADX WARN: Finally extract failed */
    public static boolean transcodeAndWriteBody(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, DexProfileData[] dexProfileDataArr) {
        long j;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = V015_S;
        int i = 0;
        if (Arrays.equals(bArr, bArr2)) {
            ArrayList arrayList2 = new ArrayList(3);
            ArrayList arrayList3 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                writeUInt16(byteArrayOutputStream2, dexProfileDataArr.length);
                int i2 = 2;
                int i3 = 2;
                for (DexProfileData dexProfileData : dexProfileDataArr) {
                    writeUInt(byteArrayOutputStream2, dexProfileData.dexChecksum, 4);
                    writeUInt(byteArrayOutputStream2, dexProfileData.mTypeIdCount, 4);
                    writeUInt(byteArrayOutputStream2, dexProfileData.numMethodIds, 4);
                    String generateDexKey = generateDexKey(dexProfileData.apkName, dexProfileData.dexName, bArr2);
                    Charset charset = StandardCharsets.UTF_8;
                    int length2 = generateDexKey.getBytes(charset).length;
                    writeUInt16(byteArrayOutputStream2, length2);
                    i3 = i3 + 14 + length2;
                    byteArrayOutputStream2.write(generateDexKey.getBytes(charset));
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                if (i3 == byteArray.length) {
                    WritableFileSection writableFileSection = new WritableFileSection(1, byteArray, false);
                    byteArrayOutputStream2.close();
                    arrayList2.add(writableFileSection);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < dexProfileDataArr.length) {
                        try {
                            DexProfileData dexProfileData2 = dexProfileDataArr[i4];
                            writeUInt16(byteArrayOutputStream3, i4);
                            writeUInt16(byteArrayOutputStream3, dexProfileData2.classSetSize);
                            i5 = i5 + 4 + (dexProfileData2.classSetSize * i2);
                            int[] iArr = dexProfileData2.classes;
                            int length3 = iArr.length;
                            int i6 = i;
                            int i7 = i2;
                            int i8 = i6;
                            while (i8 < length3) {
                                int i9 = iArr[i8];
                                writeUInt16(byteArrayOutputStream3, i9 - i6);
                                i8++;
                                i6 = i9;
                            }
                            i4++;
                            i2 = i7;
                            i = 0;
                        } catch (Throwable th) {
                        }
                    }
                    byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
                    if (i5 == byteArray2.length) {
                        WritableFileSection writableFileSection2 = new WritableFileSection(3, byteArray2, true);
                        byteArrayOutputStream3.close();
                        arrayList2.add(writableFileSection2);
                        byteArrayOutputStream3 = new ByteArrayOutputStream();
                        int i10 = 0;
                        int i11 = 0;
                        while (i10 < dexProfileDataArr.length) {
                            try {
                                DexProfileData dexProfileData3 = dexProfileDataArr[i10];
                                Iterator it = dexProfileData3.methods.entrySet().iterator();
                                int i12 = 0;
                                while (it.hasNext()) {
                                    i12 |= ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
                                }
                                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                                try {
                                    writeMethodBitmap(byteArrayOutputStream4, dexProfileData3);
                                    byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                                    byteArrayOutputStream4.close();
                                    byteArrayOutputStream4 = new ByteArrayOutputStream();
                                    try {
                                        writeMethodsWithInlineCaches(byteArrayOutputStream4, dexProfileData3);
                                        byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                                        byteArrayOutputStream4.close();
                                        writeUInt16(byteArrayOutputStream3, i10);
                                        int length4 = byteArray3.length + 2 + byteArray4.length;
                                        int i13 = i11 + 6;
                                        ArrayList arrayList4 = arrayList3;
                                        writeUInt(byteArrayOutputStream3, length4, 4);
                                        writeUInt16(byteArrayOutputStream3, i12);
                                        byteArrayOutputStream3.write(byteArray3);
                                        byteArrayOutputStream3.write(byteArray4);
                                        i11 = i13 + length4;
                                        i10++;
                                        arrayList3 = arrayList4;
                                    } finally {
                                    }
                                } finally {
                                }
                            } finally {
                                try {
                                    byteArrayOutputStream3.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                        }
                        ArrayList arrayList5 = arrayList3;
                        byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
                        if (i11 == byteArray5.length) {
                            WritableFileSection writableFileSection3 = new WritableFileSection(4, byteArray5, true);
                            byteArrayOutputStream3.close();
                            arrayList2.add(writableFileSection3);
                            long j2 = 4;
                            long size = j2 + j2 + 4 + (arrayList2.size() * 16);
                            writeUInt(byteArrayOutputStream, arrayList2.size(), 4);
                            int i14 = 0;
                            while (i14 < arrayList2.size()) {
                                WritableFileSection writableFileSection4 = (WritableFileSection) arrayList2.get(i14);
                                int i15 = writableFileSection4.mType;
                                byte[] bArr3 = writableFileSection4.mContents;
                                if (i15 != 1) {
                                    if (i15 != 2) {
                                        if (i15 != 3) {
                                            if (i15 != 4) {
                                                if (i15 == 5) {
                                                    j = 4;
                                                } else {
                                                    throw null;
                                                }
                                            } else {
                                                j = 3;
                                            }
                                        } else {
                                            j = 2;
                                        }
                                    } else {
                                        j = 1;
                                    }
                                } else {
                                    j = 0;
                                }
                                writeUInt(byteArrayOutputStream, j, 4);
                                writeUInt(byteArrayOutputStream, size, 4);
                                if (writableFileSection4.mNeedsCompression) {
                                    long length5 = bArr3.length;
                                    byte[] compress = compress(bArr3);
                                    arrayList = arrayList5;
                                    arrayList.add(compress);
                                    writeUInt(byteArrayOutputStream, compress.length, 4);
                                    writeUInt(byteArrayOutputStream, length5, 4);
                                    length = compress.length;
                                } else {
                                    arrayList = arrayList5;
                                    arrayList.add(bArr3);
                                    writeUInt(byteArrayOutputStream, bArr3.length, 4);
                                    writeUInt(byteArrayOutputStream, 0L, 4);
                                    length = bArr3.length;
                                }
                                size += length;
                                i14++;
                                arrayList5 = arrayList;
                            }
                            ArrayList arrayList6 = arrayList5;
                            for (int i16 = 0; i16 < arrayList6.size(); i16++) {
                                byteArrayOutputStream.write((byte[]) arrayList6.get(i16));
                            }
                            return true;
                        }
                        throw new IllegalStateException("Expected size " + i11 + ", does not match actual size " + byteArray5.length);
                    }
                    throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray2.length);
                }
                throw new IllegalStateException("Expected size " + i3 + ", does not match actual size " + byteArray.length);
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream2.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        }
        byte[] bArr4 = V010_P;
        if (Arrays.equals(bArr, bArr4)) {
            byte[] createCompressibleBody = createCompressibleBody(dexProfileDataArr, bArr4);
            writeUInt(byteArrayOutputStream, dexProfileDataArr.length, 1);
            writeUInt(byteArrayOutputStream, createCompressibleBody.length, 4);
            byte[] compress2 = compress(createCompressibleBody);
            writeUInt(byteArrayOutputStream, compress2.length, 4);
            byteArrayOutputStream.write(compress2);
            return true;
        }
        byte[] bArr5 = V005_O;
        if (Arrays.equals(bArr, bArr5)) {
            writeUInt(byteArrayOutputStream, dexProfileDataArr.length, 1);
            for (DexProfileData dexProfileData4 : dexProfileDataArr) {
                int size2 = dexProfileData4.methods.size() * 4;
                String generateDexKey2 = generateDexKey(dexProfileData4.apkName, dexProfileData4.dexName, bArr5);
                Charset charset2 = StandardCharsets.UTF_8;
                writeUInt16(byteArrayOutputStream, generateDexKey2.getBytes(charset2).length);
                writeUInt16(byteArrayOutputStream, dexProfileData4.classes.length);
                writeUInt(byteArrayOutputStream, size2, 4);
                writeUInt(byteArrayOutputStream, dexProfileData4.dexChecksum, 4);
                byteArrayOutputStream.write(generateDexKey2.getBytes(charset2));
                Iterator it2 = dexProfileData4.methods.keySet().iterator();
                while (it2.hasNext()) {
                    writeUInt16(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                    writeUInt16(byteArrayOutputStream, 0);
                }
                for (int i17 : dexProfileData4.classes) {
                    writeUInt16(byteArrayOutputStream, i17);
                }
            }
            return true;
        }
        byte[] bArr6 = V009_O_MR1;
        if (Arrays.equals(bArr, bArr6)) {
            byte[] createCompressibleBody2 = createCompressibleBody(dexProfileDataArr, bArr6);
            writeUInt(byteArrayOutputStream, dexProfileDataArr.length, 1);
            writeUInt(byteArrayOutputStream, createCompressibleBody2.length, 4);
            byte[] compress3 = compress(createCompressibleBody2);
            writeUInt(byteArrayOutputStream, compress3.length, 4);
            byteArrayOutputStream.write(compress3);
            return true;
        }
        byte[] bArr7 = V001_N;
        if (Arrays.equals(bArr, bArr7)) {
            writeUInt16(byteArrayOutputStream, dexProfileDataArr.length);
            for (DexProfileData dexProfileData5 : dexProfileDataArr) {
                String str = dexProfileData5.apkName;
                TreeMap treeMap = dexProfileData5.methods;
                String generateDexKey3 = generateDexKey(str, dexProfileData5.dexName, bArr7);
                Charset charset3 = StandardCharsets.UTF_8;
                writeUInt16(byteArrayOutputStream, generateDexKey3.getBytes(charset3).length);
                writeUInt16(byteArrayOutputStream, treeMap.size());
                writeUInt16(byteArrayOutputStream, dexProfileData5.classes.length);
                writeUInt(byteArrayOutputStream, dexProfileData5.dexChecksum, 4);
                byteArrayOutputStream.write(generateDexKey3.getBytes(charset3));
                Iterator it3 = treeMap.keySet().iterator();
                while (it3.hasNext()) {
                    writeUInt16(byteArrayOutputStream, ((Integer) it3.next()).intValue());
                }
                for (int i18 : dexProfileData5.classes) {
                    writeUInt16(byteArrayOutputStream, i18);
                }
            }
            return true;
        }
        return false;
    }

    public static void writeLineHeader(ByteArrayOutputStream byteArrayOutputStream, DexProfileData dexProfileData, String str) {
        Charset charset = StandardCharsets.UTF_8;
        writeUInt16(byteArrayOutputStream, str.getBytes(charset).length);
        writeUInt16(byteArrayOutputStream, dexProfileData.classSetSize);
        writeUInt(byteArrayOutputStream, dexProfileData.hotMethodRegionSize, 4);
        writeUInt(byteArrayOutputStream, dexProfileData.dexChecksum, 4);
        writeUInt(byteArrayOutputStream, dexProfileData.numMethodIds, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void writeMethodBitmap(ByteArrayOutputStream byteArrayOutputStream, DexProfileData dexProfileData) {
        byte[] bArr = new byte[(((dexProfileData.numMethodIds * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : dexProfileData.methods.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i = intValue / 8;
                bArr[i] = (byte) (bArr[i] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i2 = intValue + dexProfileData.numMethodIds;
                int i3 = i2 / 8;
                bArr[i3] = (byte) ((1 << (i2 % 8)) | bArr[i3]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void writeMethodsWithInlineCaches(ByteArrayOutputStream byteArrayOutputStream, DexProfileData dexProfileData) {
        int i = 0;
        for (Map.Entry entry : dexProfileData.methods.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                writeUInt16(byteArrayOutputStream, intValue - i);
                writeUInt16(byteArrayOutputStream, 0);
                i = intValue;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:63:0x014d. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0272 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01af A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void writeProfile(Context context, Executor executor, ProfileInstaller$DiagnosticsCallback profileInstaller$DiagnosticsCallback, boolean z) {
        FileInputStream fileInputStream;
        byte[] bArr;
        ?? r7;
        DexProfileData[] dexProfileDataArr;
        DexProfileData[] dexProfileDataArr2;
        DexProfileData[] dexProfileDataArr3;
        byte[] bArr2;
        ?? r72;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ByteArrayOutputStream byteArrayOutputStream;
        int i;
        DeviceProfileWriter deviceProfileWriter;
        FileInputStream openStreamFromAssets;
        boolean z6;
        boolean z7;
        boolean z8;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long readLong = dataInputStream.readLong();
                            dataInputStream.close();
                            if (readLong == packageInfo.lastUpdateTime) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (z8) {
                                profileInstaller$DiagnosticsCallback.onResultReceived(2, null);
                            }
                        } finally {
                        }
                    } catch (IOException unused) {
                    }
                    if (z8) {
                        Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                        ProfileVerifier.writeProfileVerification(context, false);
                        return;
                    }
                }
                z8 = false;
                if (z8) {
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            int i2 = Build.VERSION.SDK_INT;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            DeviceProfileWriter deviceProfileWriter2 = new DeviceProfileWriter(assets, executor, profileInstaller$DiagnosticsCallback, name, file2);
            byte[] bArr3 = deviceProfileWriter2.mDesiredVersion;
            if (bArr3 == null) {
                deviceProfileWriter2.result(3, Integer.valueOf(i2));
            } else if (!file2.canWrite()) {
                deviceProfileWriter2.result(4, null);
            } else {
                deviceProfileWriter2.mDeviceSupportsAotProfile = true;
                try {
                    try {
                        fileInputStream = deviceProfileWriter2.openStreamFromAssets(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e) {
                        profileInstaller$DiagnosticsCallback.onResultReceived(6, e);
                        fileInputStream = null;
                        bArr = MAGIC_PROF;
                        r7 = 8;
                        r72 = 8;
                        if (fileInputStream != null) {
                        }
                        dexProfileDataArr2 = deviceProfileWriter2.mProfile;
                        if (dexProfileDataArr2 != null) {
                            if (i != 24) {
                                switch (i) {
                                }
                            }
                            try {
                                openStreamFromAssets = deviceProfileWriter2.openStreamFromAssets(assets, "dexopt/baseline.profm");
                                if (openStreamFromAssets == null) {
                                }
                            } catch (FileNotFoundException e2) {
                                profileInstaller$DiagnosticsCallback.onResultReceived(9, e2);
                            } catch (IOException e3) {
                                profileInstaller$DiagnosticsCallback.onResultReceived(7, e3);
                            } catch (IllegalStateException e4) {
                                deviceProfileWriter2.mProfile = null;
                                profileInstaller$DiagnosticsCallback.onResultReceived(8, e4);
                            }
                        }
                        ProfileInstaller$DiagnosticsCallback profileInstaller$DiagnosticsCallback2 = deviceProfileWriter2.mDiagnostics;
                        dexProfileDataArr3 = deviceProfileWriter2.mProfile;
                        byte[] bArr4 = deviceProfileWriter2.mDesiredVersion;
                        if (dexProfileDataArr3 != null) {
                            if (!deviceProfileWriter2.mDeviceSupportsAotProfile) {
                            }
                        }
                        bArr2 = deviceProfileWriter2.mTranscodedProfile;
                        if (bArr2 == null) {
                        }
                        if (z3) {
                        }
                        z5 = z3;
                        z6 = z4;
                        if (!z5) {
                        }
                        z7 = false;
                        ProfileVerifier.writeProfileVerification(context, z7);
                    } catch (IOException e5) {
                        profileInstaller$DiagnosticsCallback.onResultReceived(7, e5);
                        fileInputStream = null;
                        bArr = MAGIC_PROF;
                        r7 = 8;
                        r72 = 8;
                        if (fileInputStream != null) {
                        }
                        dexProfileDataArr2 = deviceProfileWriter2.mProfile;
                        if (dexProfileDataArr2 != null) {
                        }
                        ProfileInstaller$DiagnosticsCallback profileInstaller$DiagnosticsCallback22 = deviceProfileWriter2.mDiagnostics;
                        dexProfileDataArr3 = deviceProfileWriter2.mProfile;
                        byte[] bArr42 = deviceProfileWriter2.mDesiredVersion;
                        if (dexProfileDataArr3 != null) {
                        }
                        bArr2 = deviceProfileWriter2.mTranscodedProfile;
                        if (bArr2 == null) {
                        }
                        if (z3) {
                        }
                        z5 = z3;
                        z6 = z4;
                        if (!z5) {
                        }
                        z7 = false;
                        ProfileVerifier.writeProfileVerification(context, z7);
                    }
                    if (fileInputStream != null) {
                        try {
                        } catch (IOException e6) {
                            profileInstaller$DiagnosticsCallback.onResultReceived(7, e6);
                            try {
                                fileInputStream.close();
                            } catch (IOException e7) {
                                profileInstaller$DiagnosticsCallback.onResultReceived(7, e7);
                            }
                            dexProfileDataArr = null;
                            deviceProfileWriter2.mProfile = dexProfileDataArr;
                            dexProfileDataArr2 = deviceProfileWriter2.mProfile;
                            if (dexProfileDataArr2 != null) {
                            }
                            ProfileInstaller$DiagnosticsCallback profileInstaller$DiagnosticsCallback222 = deviceProfileWriter2.mDiagnostics;
                            dexProfileDataArr3 = deviceProfileWriter2.mProfile;
                            byte[] bArr422 = deviceProfileWriter2.mDesiredVersion;
                            if (dexProfileDataArr3 != null) {
                            }
                            bArr2 = deviceProfileWriter2.mTranscodedProfile;
                            if (bArr2 == null) {
                            }
                            if (z3) {
                            }
                            z5 = z3;
                            z6 = z4;
                            if (!z5) {
                            }
                            z7 = false;
                            ProfileVerifier.writeProfileVerification(context, z7);
                        } catch (IllegalStateException e8) {
                            profileInstaller$DiagnosticsCallback.onResultReceived(8, e8);
                            fileInputStream.close();
                            dexProfileDataArr = null;
                            deviceProfileWriter2.mProfile = dexProfileDataArr;
                            dexProfileDataArr2 = deviceProfileWriter2.mProfile;
                            if (dexProfileDataArr2 != null) {
                            }
                            ProfileInstaller$DiagnosticsCallback profileInstaller$DiagnosticsCallback2222 = deviceProfileWriter2.mDiagnostics;
                            dexProfileDataArr3 = deviceProfileWriter2.mProfile;
                            byte[] bArr4222 = deviceProfileWriter2.mDesiredVersion;
                            if (dexProfileDataArr3 != null) {
                            }
                            bArr2 = deviceProfileWriter2.mTranscodedProfile;
                            if (bArr2 == null) {
                            }
                            if (z3) {
                            }
                            z5 = z3;
                            z6 = z4;
                            if (!z5) {
                            }
                            z7 = false;
                            ProfileVerifier.writeProfileVerification(context, z7);
                        }
                        if (Arrays.equals(bArr, read(fileInputStream, 4))) {
                            dexProfileDataArr = readProfile(fileInputStream, read(fileInputStream, 4), deviceProfileWriter2.mApkName);
                            try {
                                fileInputStream.close();
                            } catch (IOException e9) {
                                profileInstaller$DiagnosticsCallback.onResultReceived(7, e9);
                            }
                            deviceProfileWriter2.mProfile = dexProfileDataArr;
                        } else {
                            throw new IllegalStateException("Invalid magic");
                        }
                    }
                    dexProfileDataArr2 = deviceProfileWriter2.mProfile;
                    if (dexProfileDataArr2 != null && (i = Build.VERSION.SDK_INT) <= 33) {
                        if (i != 24 && i != 25) {
                            switch (i) {
                            }
                        }
                        openStreamFromAssets = deviceProfileWriter2.openStreamFromAssets(assets, "dexopt/baseline.profm");
                        if (openStreamFromAssets == null) {
                            try {
                                if (Arrays.equals(MAGIC_PROFM, read(openStreamFromAssets, 4))) {
                                    deviceProfileWriter2.mProfile = readMeta(openStreamFromAssets, read(openStreamFromAssets, 4), bArr3, dexProfileDataArr2);
                                    openStreamFromAssets.close();
                                    deviceProfileWriter = deviceProfileWriter2;
                                    if (deviceProfileWriter != null) {
                                        deviceProfileWriter2 = deviceProfileWriter;
                                    }
                                } else {
                                    throw new IllegalStateException("Invalid magic");
                                }
                            } finally {
                            }
                        } else {
                            if (openStreamFromAssets != null) {
                                openStreamFromAssets.close();
                            }
                            deviceProfileWriter = null;
                            if (deviceProfileWriter != null) {
                            }
                        }
                    }
                    ProfileInstaller$DiagnosticsCallback profileInstaller$DiagnosticsCallback22222 = deviceProfileWriter2.mDiagnostics;
                    dexProfileDataArr3 = deviceProfileWriter2.mProfile;
                    byte[] bArr42222 = deviceProfileWriter2.mDesiredVersion;
                    if (dexProfileDataArr3 != null && bArr42222 != null) {
                        if (!deviceProfileWriter2.mDeviceSupportsAotProfile) {
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byteArrayOutputStream.write(bArr);
                                    byteArrayOutputStream.write(bArr42222);
                                } finally {
                                }
                            } catch (IOException e10) {
                                profileInstaller$DiagnosticsCallback22222.onResultReceived(7, e10);
                            } catch (IllegalStateException e11) {
                                profileInstaller$DiagnosticsCallback22222.onResultReceived(8, e11);
                            }
                            if (!transcodeAndWriteBody(byteArrayOutputStream, bArr42222, dexProfileDataArr3)) {
                                profileInstaller$DiagnosticsCallback22222.onResultReceived(5, null);
                                deviceProfileWriter2.mProfile = null;
                                byteArrayOutputStream.close();
                            } else {
                                deviceProfileWriter2.mTranscodedProfile = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                                deviceProfileWriter2.mProfile = null;
                            }
                        } else {
                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                        }
                    }
                    bArr2 = deviceProfileWriter2.mTranscodedProfile;
                    if (bArr2 == null) {
                        z3 = false;
                        z4 = true;
                    } else {
                        try {
                            if (deviceProfileWriter2.mDeviceSupportsAotProfile) {
                                try {
                                    try {
                                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                        try {
                                            FileOutputStream fileOutputStream = new FileOutputStream(deviceProfileWriter2.mCurProfile);
                                            try {
                                                try {
                                                    byte[] bArr5 = new byte[512];
                                                    while (true) {
                                                        int read = byteArrayInputStream.read(bArr5);
                                                        if (read > 0) {
                                                            fileOutputStream.write(bArr5, 0, read);
                                                        } else {
                                                            z4 = true;
                                                            try {
                                                                deviceProfileWriter2.result(1, null);
                                                                fileOutputStream.close();
                                                                byteArrayInputStream.close();
                                                                deviceProfileWriter2.mTranscodedProfile = null;
                                                                deviceProfileWriter2.mProfile = null;
                                                                z3 = true;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                Throwable th2 = th;
                                                                try {
                                                                    fileOutputStream.close();
                                                                    throw th2;
                                                                } catch (Throwable th3) {
                                                                    th2.addSuppressed(th3);
                                                                    throw th2;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    Throwable th5 = th;
                                                    try {
                                                        byteArrayInputStream.close();
                                                        throw th5;
                                                    } catch (Throwable th6) {
                                                        th5.addSuppressed(th6);
                                                        throw th5;
                                                    }
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                        }
                                    } catch (FileNotFoundException e12) {
                                        e = e12;
                                        deviceProfileWriter2.result(6, e);
                                        z2 = r72;
                                        z3 = false;
                                        z4 = z2;
                                        if (z3) {
                                        }
                                        z5 = z3;
                                        z6 = z4;
                                        if (!z5) {
                                        }
                                        z7 = false;
                                        ProfileVerifier.writeProfileVerification(context, z7);
                                    } catch (IOException e13) {
                                        e = e13;
                                        deviceProfileWriter2.result(7, e);
                                        z2 = r7;
                                        z3 = false;
                                        z4 = z2;
                                        if (z3) {
                                        }
                                        z5 = z3;
                                        z6 = z4;
                                        if (!z5) {
                                        }
                                        z7 = false;
                                        ProfileVerifier.writeProfileVerification(context, z7);
                                    }
                                } catch (FileNotFoundException e14) {
                                    e = e14;
                                    r72 = 1;
                                    deviceProfileWriter2.result(6, e);
                                    z2 = r72;
                                    z3 = false;
                                    z4 = z2;
                                    if (z3) {
                                    }
                                    z5 = z3;
                                    z6 = z4;
                                    if (!z5) {
                                    }
                                    z7 = false;
                                    ProfileVerifier.writeProfileVerification(context, z7);
                                } catch (IOException e15) {
                                    e = e15;
                                    r7 = 1;
                                    deviceProfileWriter2.result(7, e);
                                    z2 = r7;
                                    z3 = false;
                                    z4 = z2;
                                    if (z3) {
                                    }
                                    z5 = z3;
                                    z6 = z4;
                                    if (!z5) {
                                    }
                                    z7 = false;
                                    ProfileVerifier.writeProfileVerification(context, z7);
                                }
                            } else {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                        } finally {
                            deviceProfileWriter2.mTranscodedProfile = null;
                            deviceProfileWriter2.mProfile = null;
                        }
                    }
                    if (z3) {
                        noteProfileWrittenFor(packageInfo, filesDir);
                    }
                    z5 = z3;
                    z6 = z4;
                    if (!z5 && z) {
                        z7 = z6;
                    } else {
                        z7 = false;
                    }
                    ProfileVerifier.writeProfileVerification(context, z7);
                } finally {
                }
                bArr = MAGIC_PROF;
                r7 = 8;
                r72 = 8;
            }
            z5 = false;
            z6 = true;
            if (!z5) {
            }
            z7 = false;
            ProfileVerifier.writeProfileVerification(context, z7);
        } catch (PackageManager.NameNotFoundException e16) {
            profileInstaller$DiagnosticsCallback.onResultReceived(7, e16);
            ProfileVerifier.writeProfileVerification(context, false);
        }
    }

    public static void writeUInt(ByteArrayOutputStream byteArrayOutputStream, long j, int i) {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void writeUInt16(ByteArrayOutputStream byteArrayOutputStream, int i) {
        writeUInt(byteArrayOutputStream, i, 2);
    }
}

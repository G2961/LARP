package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;
import com.google.zxing.oned.rss.RSS14Reader;
import com.google.zxing.oned.rss.expanded.RSSExpandedReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class MultiFormatOneDReader extends OneDReader {
    public static final OneDReader[] EMPTY_ONED_ARRAY = new OneDReader[0];
    public static final UPCEANReader[] EMPTY_READER_ARRAY = new UPCEANReader[0];
    public final /* synthetic */ int $r8$classId;
    public final OneDReader[] readers;

    public MultiFormatOneDReader(Map map, int i) {
        Collection collection;
        Collection collection2;
        boolean z;
        this.$r8$classId = i;
        switch (i) {
            case 1:
                if (map == null) {
                    collection = null;
                } else {
                    collection = (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
                }
                ArrayList arrayList = new ArrayList();
                if (collection != null) {
                    if (collection.contains(BarcodeFormat.EAN_13)) {
                        arrayList.add(new UPCEReader(1));
                    } else if (collection.contains(BarcodeFormat.UPC_A)) {
                        arrayList.add(new UPCEReader(3));
                    }
                    if (collection.contains(BarcodeFormat.EAN_8)) {
                        arrayList.add(new UPCEReader(2));
                    }
                    if (collection.contains(BarcodeFormat.UPC_E)) {
                        arrayList.add(new UPCEReader(0));
                    }
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(new UPCEReader(1));
                    arrayList.add(new UPCEReader(2));
                    arrayList.add(new UPCEReader(0));
                }
                this.readers = (UPCEANReader[]) arrayList.toArray(EMPTY_READER_ARRAY);
                return;
            default:
                if (map == null) {
                    collection2 = null;
                } else {
                    collection2 = (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
                }
                if (map != null && map.get(DecodeHintType.ASSUME_CODE_39_CHECK_DIGIT) != null) {
                    z = true;
                } else {
                    z = false;
                }
                ArrayList arrayList2 = new ArrayList();
                if (collection2 != null) {
                    if (collection2.contains(BarcodeFormat.EAN_13) || collection2.contains(BarcodeFormat.UPC_A) || collection2.contains(BarcodeFormat.EAN_8) || collection2.contains(BarcodeFormat.UPC_E)) {
                        arrayList2.add(new MultiFormatOneDReader(map, 1));
                    }
                    if (collection2.contains(BarcodeFormat.CODE_39)) {
                        arrayList2.add(new Code39Reader(z));
                    }
                    if (collection2.contains(BarcodeFormat.CODE_93)) {
                        arrayList2.add(new Code93Reader());
                    }
                    if (collection2.contains(BarcodeFormat.CODE_128)) {
                        arrayList2.add(new Object());
                    }
                    if (collection2.contains(BarcodeFormat.ITF)) {
                        arrayList2.add(new ITFReader());
                    }
                    if (collection2.contains(BarcodeFormat.CODABAR)) {
                        arrayList2.add(new CodaBarReader());
                    }
                    if (collection2.contains(BarcodeFormat.RSS_14)) {
                        arrayList2.add(new RSS14Reader());
                    }
                    if (collection2.contains(BarcodeFormat.RSS_EXPANDED)) {
                        arrayList2.add(new RSSExpandedReader());
                    }
                }
                if (arrayList2.isEmpty()) {
                    arrayList2.add(new MultiFormatOneDReader(map, 1));
                    arrayList2.add(new Code39Reader(false));
                    arrayList2.add(new CodaBarReader());
                    arrayList2.add(new Code93Reader());
                    arrayList2.add(new Object());
                    arrayList2.add(new ITFReader());
                    arrayList2.add(new RSS14Reader());
                    arrayList2.add(new RSSExpandedReader());
                }
                this.readers = (OneDReader[]) arrayList2.toArray(EMPTY_ONED_ARRAY);
                return;
        }
    }

    @Override // com.google.zxing.oned.OneDReader
    public final Result decodeRow(int i, BitArray bitArray, Map map) {
        boolean z;
        Collection collection;
        boolean z2;
        switch (this.$r8$classId) {
            case 0:
                for (OneDReader oneDReader : this.readers) {
                    try {
                        return oneDReader.decodeRow(i, bitArray, map);
                    } catch (ReaderException unused) {
                    }
                }
                throw NotFoundException.INSTANCE;
            default:
                int[] findStartGuardPattern = UPCEANReader.findStartGuardPattern(bitArray);
                for (UPCEANReader uPCEANReader : (UPCEANReader[]) this.readers) {
                    try {
                        Result decodeRow = uPCEANReader.decodeRow(i, bitArray, findStartGuardPattern, map);
                        if (decodeRow.format == BarcodeFormat.EAN_13 && decodeRow.text.charAt(0) == '0') {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (map == null) {
                            collection = null;
                        } else {
                            collection = (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
                        }
                        BarcodeFormat barcodeFormat = BarcodeFormat.UPC_A;
                        if (collection != null && !collection.contains(barcodeFormat)) {
                            z2 = false;
                            if (!z && z2) {
                                Result result = new Result(decodeRow.text.substring(1), decodeRow.rawBytes, decodeRow.resultPoints, barcodeFormat);
                                result.putAllMetadata(decodeRow.resultMetadata);
                                return result;
                            }
                        }
                        z2 = true;
                        return !z ? decodeRow : decodeRow;
                    } catch (ReaderException unused2) {
                    }
                }
                throw NotFoundException.INSTANCE;
        }
    }

    @Override // com.google.zxing.oned.OneDReader, com.google.zxing.Reader
    public final void reset() {
        switch (this.$r8$classId) {
            case 0:
                for (OneDReader oneDReader : this.readers) {
                    oneDReader.reset();
                }
                return;
            default:
                for (UPCEANReader uPCEANReader : (UPCEANReader[]) this.readers) {
                    uPCEANReader.getClass();
                }
                return;
        }
    }
}

package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class LinesIterator implements Iterator, KMappedMarker {
    public int delimiterLength;
    public int delimiterStartIndex;
    public int state;
    public final String string;
    public int tokenStartIndex;

    public LinesIterator(String str) {
        this.string = str;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2 = this.state;
        if (i2 != 0) {
            if (i2 != 1) {
                return false;
            }
            return true;
        }
        int i3 = 2;
        if (this.delimiterLength < 0) {
            this.state = 2;
            return false;
        }
        String str = this.string;
        int length = str.length();
        int length2 = str.length();
        for (int i4 = this.tokenStartIndex; i4 < length2; i4++) {
            char charAt = str.charAt(i4);
            if (charAt == '\n' || charAt == '\r') {
                if (charAt != '\r' || (i = i4 + 1) >= str.length() || str.charAt(i) != '\n') {
                    i3 = 1;
                }
                length = i4;
                this.state = 1;
                this.delimiterLength = i3;
                this.delimiterStartIndex = length;
                return true;
            }
        }
        i3 = -1;
        this.state = 1;
        this.delimiterLength = i3;
        this.delimiterStartIndex = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            this.state = 0;
            int i = this.delimiterStartIndex;
            int i2 = this.tokenStartIndex;
            this.tokenStartIndex = this.delimiterLength + i;
            return this.string.subSequence(i2, i).toString();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

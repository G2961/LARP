package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import android.view.View;
import com.google.android.material.animation.AnimationUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ContentInfoCompat {
    public final Compat mCompat;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public interface BuilderCompat {
        ContentInfoCompat build();

        void setExtras(Bundle bundle);

        void setFlags(int i);

        void setLinkUri(Uri uri);
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public interface Compat {
        ClipData getClip();

        int getFlags();

        int getSource();

        ContentInfo getWrapped();
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class CompatImpl implements BuilderCompat, Compat {
        public final /* synthetic */ int $r8$classId;
        public Object mClip;
        public Cloneable mExtras;
        public int mFlags;
        public Object mLinkUri;
        public int mSource;

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public ContentInfoCompat build() {
            return new ContentInfoCompat(new CompatImpl(this));
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public ClipData getClip() {
            return (ClipData) this.mClip;
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public int getFlags() {
            return this.mFlags;
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public int getSource() {
            return this.mSource;
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public ContentInfo getWrapped() {
            return null;
        }

        public void onProgress(WindowInsetsCompat windowInsetsCompat, List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if ((((WindowInsetsAnimationCompat) it.next()).mImpl.getTypeMask() & 8) != 0) {
                    ((View) this.mLinkUri).setTranslationY(AnimationUtils.lerp(this.mFlags, 0, r3.mImpl.getInterpolatedFraction()));
                    return;
                }
            }
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public void setExtras(Bundle bundle) {
            this.mExtras = bundle;
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public void setFlags(int i) {
            this.mFlags = i;
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public void setLinkUri(Uri uri) {
            this.mLinkUri = uri;
        }

        public String toString() {
            String str;
            String valueOf;
            String str2;
            switch (this.$r8$classId) {
                case 0:
                    Uri uri = (Uri) this.mLinkUri;
                    StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                    sb.append(((ClipData) this.mClip).getDescription());
                    sb.append(", source=");
                    int i = this.mSource;
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 4) {
                                        if (i != 5) {
                                            str = String.valueOf(i);
                                        } else {
                                            str = "SOURCE_PROCESS_TEXT";
                                        }
                                    } else {
                                        str = "SOURCE_AUTOFILL";
                                    }
                                } else {
                                    str = "SOURCE_DRAG_AND_DROP";
                                }
                            } else {
                                str = "SOURCE_INPUT_METHOD";
                            }
                        } else {
                            str = "SOURCE_CLIPBOARD";
                        }
                    } else {
                        str = "SOURCE_APP";
                    }
                    sb.append(str);
                    sb.append(", flags=");
                    int i2 = this.mFlags;
                    if ((i2 & 1) != 0) {
                        valueOf = "FLAG_CONVERT_TO_PLAIN_TEXT";
                    } else {
                        valueOf = String.valueOf(i2);
                    }
                    sb.append(valueOf);
                    String str3 = "";
                    if (uri == null) {
                        str2 = "";
                    } else {
                        str2 = ", hasLinkUri(" + uri.toString().length() + ")";
                    }
                    sb.append(str2);
                    if (((Bundle) this.mExtras) != null) {
                        str3 = ", hasExtras";
                    }
                    sb.append(str3);
                    sb.append("}");
                    return sb.toString();
                default:
                    return super.toString();
            }
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Cloneable, int[]] */
        public CompatImpl(View view) {
            this.$r8$classId = 2;
            this.mExtras = new int[2];
            this.mLinkUri = view;
        }

        public CompatImpl(CompatImpl compatImpl) {
            this.$r8$classId = 0;
            ClipData clipData = (ClipData) compatImpl.mClip;
            clipData.getClass();
            this.mClip = clipData;
            int i = compatImpl.mSource;
            if (i < 0) {
                Locale locale = Locale.US;
                throw new IllegalArgumentException("source is out of range of [0, 5] (too low)");
            }
            if (i <= 5) {
                this.mSource = i;
                int i2 = compatImpl.mFlags;
                if ((i2 & 1) == i2) {
                    this.mFlags = i2;
                    this.mLinkUri = (Uri) compatImpl.mLinkUri;
                    this.mExtras = (Bundle) compatImpl.mExtras;
                    return;
                } else {
                    throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i2) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
                }
            }
            Locale locale2 = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too high)");
        }
    }

    public ContentInfoCompat(Compat compat) {
        this.mCompat = compat;
    }

    public final ContentInfo toContentInfo() {
        ContentInfo wrapped = this.mCompat.getWrapped();
        Objects.requireNonNull(wrapped);
        return wrapped;
    }

    public final String toString() {
        return this.mCompat.toString();
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class Compat31Impl implements BuilderCompat, Compat {
        public final /* synthetic */ int $r8$classId = 1;
        public final Object mWrapped;

        public Compat31Impl(ContentInfo contentInfo) {
            contentInfo.getClass();
            this.mWrapped = contentInfo;
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public ContentInfoCompat build() {
            return new ContentInfoCompat(new Compat31Impl(((ContentInfo.Builder) this.mWrapped).build()));
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public ClipData getClip() {
            return ((ContentInfo) this.mWrapped).getClip();
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public int getFlags() {
            return ((ContentInfo) this.mWrapped).getFlags();
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public int getSource() {
            return ((ContentInfo) this.mWrapped).getSource();
        }

        @Override // androidx.core.view.ContentInfoCompat.Compat
        public ContentInfo getWrapped() {
            return (ContentInfo) this.mWrapped;
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public void setExtras(Bundle bundle) {
            ((ContentInfo.Builder) this.mWrapped).setExtras(bundle);
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public void setFlags(int i) {
            ((ContentInfo.Builder) this.mWrapped).setFlags(i);
        }

        @Override // androidx.core.view.ContentInfoCompat.BuilderCompat
        public void setLinkUri(Uri uri) {
            ((ContentInfo.Builder) this.mWrapped).setLinkUri(uri);
        }

        public String toString() {
            switch (this.$r8$classId) {
                case 0:
                    return "ContentInfoCompat{" + ((ContentInfo) this.mWrapped) + "}";
                default:
                    return super.toString();
            }
        }

        public Compat31Impl(ClipData clipData, int i) {
            this.mWrapped = ContentInfoCompat$BuilderCompat31Impl$$ExternalSyntheticApiModelOutline0.m(clipData, i);
        }
    }
}

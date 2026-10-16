package androidx.emoji2.text;

import android.util.SparseArray;
import androidx.emoji2.text.MetadataRepo;
import androidx.emoji2.text.flatbuffer.MetadataItem;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class EmojiProcessor$ProcessorSm {
    public int mCurrentDepth;
    public MetadataRepo.Node mCurrentNode;
    public MetadataRepo.Node mFlushNode;
    public int mLastCodepoint;
    public final MetadataRepo.Node mRootNode;
    public int mState = 1;

    public EmojiProcessor$ProcessorSm(MetadataRepo.Node node) {
        this.mRootNode = node;
        this.mCurrentNode = node;
    }

    public final int check(int i) {
        MetadataRepo.Node node;
        SparseArray sparseArray = this.mCurrentNode.mChildren;
        if (sparseArray == null) {
            node = null;
        } else {
            node = (MetadataRepo.Node) sparseArray.get(i);
        }
        int i2 = 1;
        int i3 = 2;
        if (this.mState != 2) {
            if (node == null) {
                reset();
            } else {
                this.mState = 2;
                this.mCurrentNode = node;
                this.mCurrentDepth = 1;
                i2 = i3;
            }
        } else {
            if (node != null) {
                this.mCurrentNode = node;
                this.mCurrentDepth++;
            } else if (i == 65038) {
                reset();
            } else if (i != 65039) {
                MetadataRepo.Node node2 = this.mCurrentNode;
                if (node2.mData != null) {
                    i3 = 3;
                    if (this.mCurrentDepth == 1) {
                        if (shouldUseEmojiPresentationStyleForSingleCodepoint()) {
                            this.mFlushNode = this.mCurrentNode;
                            reset();
                        } else {
                            reset();
                        }
                    } else {
                        this.mFlushNode = node2;
                        reset();
                    }
                } else {
                    reset();
                }
            }
            i2 = i3;
        }
        this.mLastCodepoint = i;
        return i2;
    }

    public final void reset() {
        this.mState = 1;
        this.mCurrentNode = this.mRootNode;
        this.mCurrentDepth = 0;
    }

    public final boolean shouldUseEmojiPresentationStyleForSingleCodepoint() {
        MetadataItem metadataItem = this.mCurrentNode.mData.getMetadataItem();
        int __offset = metadataItem.__offset(6);
        if ((__offset != 0 && ((ByteBuffer) metadataItem.bb).get(__offset + metadataItem.bb_pos) != 0) || this.mLastCodepoint == 65039) {
            return true;
        }
        return false;
    }
}

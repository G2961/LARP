package androidx.emoji2.text;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.security.identity.IdentityCredential;
import android.util.Log;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.SupportActionModeWrapper;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.appcompat.view.menu.MenuWrapperICS;
import androidx.collection.LongSparseArray;
import androidx.collection.SimpleArrayMap;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.os.BundleKt;
import androidx.core.util.Pools$SimplePool;
import androidx.datastore.core.SimpleActor$1;
import androidx.datastore.core.SingleProcessDataStore;
import androidx.datastore.core.SingleProcessDataStore$actor$1;
import androidx.datastore.core.SingleProcessDataStore$data$1;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.MetadataRepo;
import androidx.emoji2.text.flatbuffer.MetadataItem;
import androidx.emoji2.text.flatbuffer.MetadataList;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManagerImpl;
import androidx.fragment.app.FragmentManagerViewModel;
import androidx.fragment.app.FragmentStateManager;
import androidx.recyclerview.widget.OrientationHelper$1;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.SnackbarManager$SnackbarRecord;
import com.journeyapps.barcodescanner.DecoderThread;
import com.portal.wg.lite.Application$onCreate$4;
import java.nio.ByteBuffer;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.BufferedChannelKt;
import kotlinx.coroutines.channels.BufferedChannelKt$createSegmentFunction$1;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelSegment;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.internal.AtomicKt;
import kotlinx.coroutines.internal.Segment;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class MetadataRepo implements ActionMode.Callback {
    public static MetadataRepo snackbarManager;
    public final Object mEmojiCharArray;
    public Object mMetadataList;
    public Object mRootNode;
    public Object mTypeface;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class Node {
        public final SparseArray mChildren;
        public EmojiMetadata mData;

        public Node(int i) {
            this.mChildren = new SparseArray(i);
        }

        public final void put(EmojiMetadata emojiMetadata, int i, int i2) {
            Node node;
            int codepointAt = emojiMetadata.getCodepointAt(i);
            SparseArray sparseArray = this.mChildren;
            if (sparseArray == null) {
                node = null;
            } else {
                node = (Node) sparseArray.get(codepointAt);
            }
            if (node == null) {
                node = new Node(1);
                sparseArray.put(emojiMetadata.getCodepointAt(i), node);
            }
            if (i2 > i) {
                node.put(emojiMetadata, i + 1, i2);
            } else {
                node.mData = emojiMetadata;
            }
        }
    }

    public MetadataRepo(CoroutineScope coroutineScope, SingleProcessDataStore$actor$1 singleProcessDataStore$actor$1, SingleProcessDataStore$data$1 singleProcessDataStore$data$1) {
        this.mMetadataList = coroutineScope;
        this.mEmojiCharArray = singleProcessDataStore$data$1;
        this.mRootNode = new BufferedChannel(Integer.MAX_VALUE);
        this.mTypeface = new AtomicInteger(0);
        Job job = (Job) coroutineScope.getCoroutineContext().get(Job.Key.$$INSTANCE);
        if (job == null) {
            return;
        }
        job.invokeOnCompletion(new SimpleActor$1(singleProcessDataStore$actor$1, 0, this));
    }

    public static int distanceToCenter(View view, EmojiCompat.Config config) {
        return ((config.getDecoratedMeasurement(view) / 2) + config.getDecoratedStart(view)) - ((config.getTotalSpace() / 2) + config.getStartAfterPadding());
    }

    public static View findCenterView(RecyclerView.LayoutManager layoutManager, EmojiCompat.Config config) {
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int totalSpace = (config.getTotalSpace() / 2) + config.getStartAfterPadding();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = layoutManager.getChildAt(i2);
            int abs = Math.abs(((config.getDecoratedMeasurement(childAt) / 2) + config.getDecoratedStart(childAt)) - totalSpace);
            if (abs < i) {
                view = childAt;
                i = abs;
            }
        }
        return view;
    }

    public static MetadataRepo getInstance() {
        if (snackbarManager == null) {
            snackbarManager = new MetadataRepo(8);
        }
        return snackbarManager;
    }

    public void addFragment(Fragment fragment) {
        if (!((ArrayList) this.mMetadataList).contains(fragment)) {
            synchronized (((ArrayList) this.mMetadataList)) {
                ((ArrayList) this.mMetadataList).add(fragment);
            }
            fragment.mAdded = true;
            return;
        }
        throw new IllegalStateException("Fragment already added: " + fragment);
    }

    public int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = distanceToCenter(view, getHorizontalHelper(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iArr[1] = distanceToCenter(view, getVerticalHelper(layoutManager));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    public boolean cancelSnackbarLocked(SnackbarManager$SnackbarRecord snackbarManager$SnackbarRecord, int i) {
        BaseTransientBottomBar.AnonymousClass5 anonymousClass5 = (BaseTransientBottomBar.AnonymousClass5) snackbarManager$SnackbarRecord.callback.get();
        if (anonymousClass5 == null) {
            return false;
        }
        ((Handler) this.mEmojiCharArray).removeCallbacksAndMessages(snackbarManager$SnackbarRecord);
        Handler handler = BaseTransientBottomBar.handler;
        handler.sendMessage(handler.obtainMessage(1, i, 0, BaseTransientBottomBar.this));
        return true;
    }

    public void dfs(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (!hashSet.contains(obj)) {
            hashSet.add(obj);
            ArrayList arrayList2 = (ArrayList) ((SimpleArrayMap) this.mEmojiCharArray).get(obj);
            if (arrayList2 != null) {
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    dfs(arrayList2.get(i), arrayList, hashSet);
                }
            }
            hashSet.remove(obj);
            arrayList.add(obj);
            return;
        }
        throw new RuntimeException("This graph contains cyclic dependencies");
    }

    public Fragment findActiveFragment(String str) {
        FragmentStateManager fragmentStateManager = (FragmentStateManager) ((HashMap) this.mEmojiCharArray).get(str);
        if (fragmentStateManager != null) {
            return fragmentStateManager.mFragment;
        }
        return null;
    }

    public Fragment findFragmentByWho(String str) {
        for (FragmentStateManager fragmentStateManager : ((HashMap) this.mEmojiCharArray).values()) {
            if (fragmentStateManager != null) {
                Fragment fragment = fragmentStateManager.mFragment;
                if (!str.equals(fragment.mWho)) {
                    fragment = fragment.mChildFragmentManager.mFragmentStore.findFragmentByWho(str);
                }
                if (fragment != null) {
                    return fragment;
                }
            }
        }
        return null;
    }

    public SupportActionModeWrapper getActionModeWrapper(ActionMode actionMode) {
        ArrayList arrayList = (ArrayList) this.mRootNode;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            SupportActionModeWrapper supportActionModeWrapper = (SupportActionModeWrapper) arrayList.get(i);
            if (supportActionModeWrapper != null && supportActionModeWrapper.mWrappedObject == actionMode) {
                return supportActionModeWrapper;
            }
        }
        SupportActionModeWrapper supportActionModeWrapper2 = new SupportActionModeWrapper((Context) this.mEmojiCharArray, actionMode);
        arrayList.add(supportActionModeWrapper2);
        return supportActionModeWrapper2;
    }

    public ArrayList getActiveFragmentStateManagers() {
        ArrayList arrayList = new ArrayList();
        for (FragmentStateManager fragmentStateManager : ((HashMap) this.mEmojiCharArray).values()) {
            if (fragmentStateManager != null) {
                arrayList.add(fragmentStateManager);
            }
        }
        return arrayList;
    }

    public ArrayList getActiveFragments() {
        ArrayList arrayList = new ArrayList();
        for (FragmentStateManager fragmentStateManager : ((HashMap) this.mEmojiCharArray).values()) {
            if (fragmentStateManager != null) {
                arrayList.add(fragmentStateManager.mFragment);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public List getFragments() {
        ArrayList arrayList;
        if (((ArrayList) this.mMetadataList).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.mMetadataList)) {
            arrayList = new ArrayList((ArrayList) this.mMetadataList);
        }
        return arrayList;
    }

    public EmojiCompat.Config getHorizontalHelper(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper$1 orientationHelper$1 = (OrientationHelper$1) this.mTypeface;
        if (orientationHelper$1 == null || ((RecyclerView.LayoutManager) orientationHelper$1.mMetadataLoader) != layoutManager) {
            this.mTypeface = new OrientationHelper$1(layoutManager, 0);
        }
        return (OrientationHelper$1) this.mTypeface;
    }

    public EmojiCompat.Config getVerticalHelper(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper$1 orientationHelper$1 = (OrientationHelper$1) this.mRootNode;
        if (orientationHelper$1 == null || ((RecyclerView.LayoutManager) orientationHelper$1.mMetadataLoader) != layoutManager) {
            this.mRootNode = new OrientationHelper$1(layoutManager, 1);
        }
        return (OrientationHelper$1) this.mRootNode;
    }

    public boolean isCurrentSnackbarLocked(BaseTransientBottomBar.AnonymousClass5 anonymousClass5) {
        SnackbarManager$SnackbarRecord snackbarManager$SnackbarRecord = (SnackbarManager$SnackbarRecord) this.mRootNode;
        if (snackbarManager$SnackbarRecord != null && anonymousClass5 != null && snackbarManager$SnackbarRecord.callback.get() == anonymousClass5) {
            return true;
        }
        return false;
    }

    public void makeActive(FragmentStateManager fragmentStateManager) {
        Fragment fragment = fragmentStateManager.mFragment;
        String str = fragment.mWho;
        HashMap hashMap = (HashMap) this.mEmojiCharArray;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(fragment.mWho, fragmentStateManager);
        if (FragmentManagerImpl.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragment);
        }
    }

    public void makeInactive(FragmentStateManager fragmentStateManager) {
        HashMap hashMap = (HashMap) this.mEmojiCharArray;
        Fragment fragment = fragmentStateManager.mFragment;
        if (fragment.mRetainInstance) {
            ((FragmentManagerViewModel) this.mTypeface).removeRetainedFragment(fragment);
        }
        if (hashMap.get(fragment.mWho) == fragmentStateManager && ((FragmentStateManager) hashMap.put(fragment.mWho, null)) != null && FragmentManagerImpl.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragment);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x026b, code lost:
    
        r2 = r4;
        r11 = r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x026d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x020a  */
    /* JADX WARN: Type inference failed for: r11v17, types: [kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [kotlinx.coroutines.Waiter] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void offer(SingleProcessDataStore.Message message) {
        boolean z;
        BufferedChannel bufferedChannel;
        int i;
        int i2;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        boolean z2;
        SingleProcessDataStore.Message message2;
        SafeFlow safeFlow;
        int i3;
        long j;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        int i6;
        ChannelSegment channelSegment;
        BufferedChannel bufferedChannel2;
        int i7;
        Object obj;
        ?? r6;
        ChannelSegment channelSegment2;
        BufferedChannel bufferedChannel3;
        Object findSegmentInternal;
        long j2;
        AtomicLongFieldUpdater atomicLongFieldUpdater2;
        ChannelSegment channelSegment3;
        SingleProcessDataStore.Message message3;
        ChannelSegment channelSegment4;
        SingleProcessDataStore.Message message4;
        SingleProcessDataStore.Message message5;
        ?? r11;
        SingleProcessDataStore.Message message6;
        SingleProcessDataStore.Message message7 = message;
        BufferedChannel bufferedChannel4 = (BufferedChannel) this.mRootNode;
        bufferedChannel4.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater3 = BufferedChannel.sendersAndCloseStatus$FU;
        long j3 = atomicLongFieldUpdater3.get(bufferedChannel4);
        boolean z5 = false;
        boolean z6 = true;
        long j4 = 1152921504606846975L;
        if (bufferedChannel4.isClosed(j3, false)) {
            z = false;
        } else {
            z = !bufferedChannel4.bufferOrRendezvousSend(j3 & 1152921504606846975L);
        }
        Object obj2 = ChannelResult.failed;
        if (z) {
            obj = obj2;
            i4 = 3;
            message6 = null;
        } else {
            SafeFlow safeFlow2 = BufferedChannelKt.INTERRUPTED_SEND;
            ChannelSegment channelSegment5 = (ChannelSegment) BufferedChannel.sendSegment$FU.get(bufferedChannel4);
            BufferedChannel bufferedChannel5 = bufferedChannel4;
            while (true) {
                long andIncrement = atomicLongFieldUpdater3.getAndIncrement(bufferedChannel5);
                long j5 = andIncrement & j4;
                boolean isClosed = bufferedChannel5.isClosed(andIncrement, z5);
                int i8 = BufferedChannelKt.SEGMENT_SIZE;
                long j6 = i8;
                long j7 = j5 / j6;
                int i9 = (int) (j5 % j6);
                long j8 = j4;
                if (channelSegment5.id != j7) {
                    AtomicLongFieldUpdater atomicLongFieldUpdater4 = BufferedChannel.receivers$FU;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = BufferedChannel.sendSegment$FU;
                    ChannelSegment channelSegment6 = BufferedChannelKt.NULL_SEGMENT;
                    BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
                    while (true) {
                        findSegmentInternal = AtomicKt.findSegmentInternal(channelSegment5, j7, bufferedChannelKt$createSegmentFunction$1);
                        if (!AtomicKt.m4isClosedimpl(findSegmentInternal)) {
                            Segment m3getSegmentimpl = AtomicKt.m3getSegmentimpl(findSegmentInternal);
                            while (true) {
                                Segment segment = (Segment) atomicReferenceFieldUpdater.get(bufferedChannel5);
                                z2 = z6;
                                atomicLongFieldUpdater2 = atomicLongFieldUpdater4;
                                j2 = j7;
                                if (segment.id >= m3getSegmentimpl.id) {
                                    break;
                                }
                                if (!m3getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                                    break;
                                }
                                while (!atomicReferenceFieldUpdater.compareAndSet(bufferedChannel5, segment, m3getSegmentimpl)) {
                                    if (atomicReferenceFieldUpdater.get(bufferedChannel5) != segment) {
                                        if (m3getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                                            m3getSegmentimpl.remove();
                                        }
                                        z6 = z2;
                                        atomicLongFieldUpdater4 = atomicLongFieldUpdater2;
                                        j7 = j2;
                                    }
                                }
                                if (segment.decPointers$kotlinx_coroutines_core()) {
                                    segment.remove();
                                }
                            }
                        } else {
                            j2 = j7;
                            z2 = z6;
                            atomicLongFieldUpdater2 = atomicLongFieldUpdater4;
                            break;
                        }
                        z6 = z2;
                        atomicLongFieldUpdater4 = atomicLongFieldUpdater2;
                        j7 = j2;
                    }
                    if (AtomicKt.m4isClosedimpl(findSegmentInternal)) {
                        bufferedChannel5.completeCloseOrCancel();
                        if (channelSegment5.id * BufferedChannelKt.SEGMENT_SIZE < atomicLongFieldUpdater2.get(bufferedChannel5)) {
                            channelSegment5.cleanPrev();
                            bufferedChannel = bufferedChannel5;
                            channelSegment3 = channelSegment5;
                            i = i8;
                            i2 = i9;
                            atomicLongFieldUpdater = atomicLongFieldUpdater3;
                            message3 = null;
                            channelSegment4 = null;
                            if (channelSegment4 != null) {
                                if (isClosed) {
                                    obj = new ChannelResult.Closed(bufferedChannel.getSendException());
                                    i4 = 3;
                                    message6 = message3;
                                    break;
                                } else {
                                    bufferedChannel2 = bufferedChannel;
                                    j4 = j8;
                                    atomicLongFieldUpdater3 = atomicLongFieldUpdater;
                                    z6 = z2;
                                    channelSegment5 = channelSegment3;
                                    z5 = false;
                                    bufferedChannel5 = bufferedChannel2;
                                }
                            } else {
                                channelSegment5 = channelSegment4;
                                message2 = message3;
                            }
                        } else {
                            bufferedChannel = bufferedChannel5;
                            channelSegment3 = channelSegment5;
                            i = i8;
                            i2 = i9;
                            atomicLongFieldUpdater = atomicLongFieldUpdater3;
                            message5 = null;
                            channelSegment4 = message5;
                            message3 = message5;
                            if (channelSegment4 != null) {
                            }
                        }
                    } else {
                        AtomicLongFieldUpdater atomicLongFieldUpdater5 = atomicLongFieldUpdater2;
                        ChannelSegment channelSegment7 = (ChannelSegment) AtomicKt.m3getSegmentimpl(findSegmentInternal);
                        long j9 = channelSegment7.id;
                        if (j9 > j2) {
                            long j10 = j9 * BufferedChannelKt.SEGMENT_SIZE;
                            AtomicLongFieldUpdater atomicLongFieldUpdater6 = BufferedChannel.sendersAndCloseStatus$FU;
                            ChannelSegment channelSegment8 = channelSegment5;
                            int i10 = i8;
                            BufferedChannel bufferedChannel6 = bufferedChannel5;
                            while (true) {
                                long j11 = atomicLongFieldUpdater6.get(bufferedChannel6);
                                long j12 = j11 & j8;
                                if (j12 >= j10) {
                                    channelSegment3 = channelSegment8;
                                    i = i10;
                                    atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                    message4 = null;
                                    bufferedChannel = bufferedChannel6;
                                    i2 = i9;
                                    break;
                                }
                                atomicLongFieldUpdater = atomicLongFieldUpdater3;
                                long j13 = (((int) (j11 >> 60)) << 60) + j12;
                                channelSegment3 = channelSegment8;
                                i = i10;
                                bufferedChannel = bufferedChannel6;
                                i2 = i9;
                                message4 = null;
                                if (BufferedChannel.sendersAndCloseStatus$FU.compareAndSet(bufferedChannel, j11, j13)) {
                                    break;
                                }
                                i9 = i2;
                                bufferedChannel6 = bufferedChannel;
                                i10 = i;
                                atomicLongFieldUpdater3 = atomicLongFieldUpdater;
                                channelSegment8 = channelSegment3;
                            }
                            message5 = message4;
                            if (j9 * BufferedChannelKt.SEGMENT_SIZE < atomicLongFieldUpdater5.get(bufferedChannel)) {
                                channelSegment7.cleanPrev();
                                message5 = message4;
                            }
                            channelSegment4 = message5;
                            message3 = message5;
                            if (channelSegment4 != null) {
                            }
                        } else {
                            bufferedChannel = bufferedChannel5;
                            channelSegment3 = channelSegment5;
                            i = i8;
                            i2 = i9;
                            atomicLongFieldUpdater = atomicLongFieldUpdater3;
                            message3 = null;
                            channelSegment4 = channelSegment7;
                            if (channelSegment4 != null) {
                            }
                        }
                    }
                } else {
                    bufferedChannel = bufferedChannel5;
                    i = i8;
                    i2 = i9;
                    atomicLongFieldUpdater = atomicLongFieldUpdater3;
                    z2 = z6;
                    message2 = null;
                }
                channelSegment5.setElementLazy(i2, message7);
                if (isClosed) {
                    ChannelSegment channelSegment9 = channelSegment5;
                    safeFlow = safeFlow2;
                    ChannelSegment channelSegment10 = channelSegment9;
                    i3 = i2;
                    BufferedChannel bufferedChannel7 = bufferedChannel;
                    j = j5;
                    z3 = isClosed;
                    i4 = 3;
                    i6 = bufferedChannel7.updateCellSendSlow(channelSegment10, i3, message7, j, safeFlow, z3);
                    bufferedChannel3 = bufferedChannel7;
                    channelSegment2 = channelSegment10;
                } else {
                    ChannelSegment channelSegment11 = channelSegment5;
                    safeFlow = safeFlow2;
                    ChannelSegment channelSegment12 = channelSegment11;
                    i3 = i2;
                    BufferedChannel bufferedChannel8 = bufferedChannel;
                    j = j5;
                    z3 = isClosed;
                    i4 = 3;
                    Object state$kotlinx_coroutines_core = channelSegment12.getState$kotlinx_coroutines_core(i3);
                    if (state$kotlinx_coroutines_core == null) {
                        if (bufferedChannel8.bufferOrRendezvousSend(j)) {
                            if (channelSegment12.casState$kotlinx_coroutines_core(message2, i3, BufferedChannelKt.BUFFERED)) {
                                z4 = z2;
                                i5 = z4;
                                bufferedChannel2 = bufferedChannel8;
                                channelSegment = channelSegment12;
                                Object obj3 = Unit.INSTANCE;
                                if (i5 != 0) {
                                    if (i5 != z4) {
                                        i7 = 2;
                                        if (i5 != 2) {
                                            if (i5 != i4) {
                                                if (i5 != 4) {
                                                    if (i5 == 5) {
                                                        channelSegment.cleanPrev();
                                                    }
                                                    SafeFlow safeFlow3 = safeFlow;
                                                    channelSegment5 = channelSegment;
                                                    safeFlow2 = safeFlow3;
                                                    message7 = message;
                                                    z6 = z4;
                                                    j4 = j8;
                                                    atomicLongFieldUpdater3 = atomicLongFieldUpdater;
                                                    z5 = false;
                                                    bufferedChannel5 = bufferedChannel2;
                                                } else {
                                                    if (j < BufferedChannel.receivers$FU.get(bufferedChannel2)) {
                                                        channelSegment.cleanPrev();
                                                    }
                                                    obj = new ChannelResult.Closed(bufferedChannel2.getSendException());
                                                    r11 = message2;
                                                }
                                            } else {
                                                throw new IllegalStateException("unexpected");
                                            }
                                        } else if (z3) {
                                            channelSegment.onSlotCleaned();
                                            obj = new ChannelResult.Closed(bufferedChannel2.getSendException());
                                            r11 = message2;
                                        } else {
                                            if (safeFlow instanceof Waiter) {
                                                r6 = (Waiter) safeFlow;
                                            } else {
                                                r6 = message2;
                                            }
                                            if (r6 != 0) {
                                                r6.invokeOnCancellation(channelSegment, i3 + i);
                                            }
                                            channelSegment.onSlotCleaned();
                                            obj = obj2;
                                            r11 = message2;
                                        }
                                    } else {
                                        i7 = 2;
                                        break;
                                    }
                                } else {
                                    i7 = 2;
                                    channelSegment.cleanPrev();
                                    break;
                                }
                            }
                            z4 = z2;
                            int updateCellSendSlow = bufferedChannel8.updateCellSendSlow(channelSegment12, i3, message7, j, safeFlow, z3);
                            bufferedChannel2 = bufferedChannel8;
                            channelSegment = channelSegment12;
                            i5 = updateCellSendSlow;
                            Object obj32 = Unit.INSTANCE;
                            if (i5 != 0) {
                            }
                        } else if (safeFlow == null) {
                            i6 = 3;
                            bufferedChannel3 = bufferedChannel8;
                            channelSegment2 = channelSegment12;
                        } else {
                            if (channelSegment12.casState$kotlinx_coroutines_core(message2, i3, safeFlow)) {
                                z4 = z2;
                                i5 = 2;
                                bufferedChannel2 = bufferedChannel8;
                                channelSegment = channelSegment12;
                                Object obj322 = Unit.INSTANCE;
                                if (i5 != 0) {
                                }
                            }
                            z4 = z2;
                            int updateCellSendSlow2 = bufferedChannel8.updateCellSendSlow(channelSegment12, i3, message7, j, safeFlow, z3);
                            bufferedChannel2 = bufferedChannel8;
                            channelSegment = channelSegment12;
                            i5 = updateCellSendSlow2;
                            Object obj3222 = Unit.INSTANCE;
                            if (i5 != 0) {
                            }
                        }
                    } else {
                        if (state$kotlinx_coroutines_core instanceof Waiter) {
                            channelSegment12.setElementLazy(i3, message2);
                            if (bufferedChannel8.tryResumeReceiver(state$kotlinx_coroutines_core, message7)) {
                                channelSegment12.setState$kotlinx_coroutines_core(i3, BufferedChannelKt.DONE_RCV);
                                z4 = z2;
                                i5 = 0;
                                bufferedChannel2 = bufferedChannel8;
                                channelSegment = channelSegment12;
                            } else {
                                SafeFlow safeFlow4 = BufferedChannelKt.INTERRUPTED_RCV;
                                if (channelSegment12.data.getAndSet((i3 * 2) + 1, safeFlow4) != safeFlow4) {
                                    z4 = z2;
                                    channelSegment12.onCancelledRequest(i3, z4);
                                } else {
                                    z4 = z2;
                                }
                                i5 = 5;
                                bufferedChannel2 = bufferedChannel8;
                                channelSegment = channelSegment12;
                            }
                            Object obj32222 = Unit.INSTANCE;
                            if (i5 != 0) {
                            }
                        }
                        z4 = z2;
                        int updateCellSendSlow22 = bufferedChannel8.updateCellSendSlow(channelSegment12, i3, message7, j, safeFlow, z3);
                        bufferedChannel2 = bufferedChannel8;
                        channelSegment = channelSegment12;
                        i5 = updateCellSendSlow22;
                        Object obj322222 = Unit.INSTANCE;
                        if (i5 != 0) {
                        }
                    }
                }
                z4 = z2;
                bufferedChannel2 = bufferedChannel3;
                channelSegment = channelSegment2;
                i5 = i6;
                Object obj3222222 = Unit.INSTANCE;
                if (i5 != 0) {
                }
            }
        }
        i7 = 2;
        r11 = message6;
        if (obj instanceof ChannelResult.Closed) {
            Throwable th = ((ChannelResult.Closed) obj).cause;
            if (th == null) {
                throw new IllegalStateException("Channel was closed normally");
            }
            throw th;
        }
        if (!(obj instanceof ChannelResult.Failed)) {
            if (((AtomicInteger) this.mTypeface).getAndIncrement() == 0) {
                AwaitKt.launch$default((CoroutineScope) this.mMetadataList, r11, new Application$onCreate$4(this, (Continuation) r11, i7), i4);
                return;
            }
            return;
        }
        throw new IllegalStateException("Check failed.");
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return ((ActionMode.Callback) this.mMetadataList).onActionItemClicked(getActionModeWrapper(actionMode), new MenuItemWrapperICS((Context) this.mEmojiCharArray, (SupportMenuItem) menuItem));
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public boolean onCreateActionMode(androidx.appcompat.view.ActionMode actionMode, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.mMetadataList;
        SupportActionModeWrapper actionModeWrapper = getActionModeWrapper(actionMode);
        SimpleArrayMap simpleArrayMap = (SimpleArrayMap) this.mTypeface;
        Menu menu2 = (Menu) simpleArrayMap.get(menu);
        if (menu2 == null) {
            menu2 = new MenuWrapperICS((Context) this.mEmojiCharArray, (MenuBuilder) menu);
            simpleArrayMap.put(menu, menu2);
        }
        return callback.onCreateActionMode(actionModeWrapper, menu2);
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public void onDestroyActionMode(androidx.appcompat.view.ActionMode actionMode) {
        ((ActionMode.Callback) this.mMetadataList).onDestroyActionMode(getActionModeWrapper(actionMode));
    }

    @Override // androidx.appcompat.view.ActionMode.Callback
    public boolean onPrepareActionMode(androidx.appcompat.view.ActionMode actionMode, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.mMetadataList;
        SupportActionModeWrapper actionModeWrapper = getActionModeWrapper(actionMode);
        SimpleArrayMap simpleArrayMap = (SimpleArrayMap) this.mTypeface;
        Menu menu2 = (Menu) simpleArrayMap.get(menu);
        if (menu2 == null) {
            menu2 = new MenuWrapperICS((Context) this.mEmojiCharArray, (MenuBuilder) menu);
            simpleArrayMap.put(menu, menu2);
        }
        return callback.onPrepareActionMode(actionModeWrapper, menu2);
    }

    public void pauseTimeout(BaseTransientBottomBar.AnonymousClass5 anonymousClass5) {
        synchronized (this.mMetadataList) {
            try {
                if (isCurrentSnackbarLocked(anonymousClass5)) {
                    SnackbarManager$SnackbarRecord snackbarManager$SnackbarRecord = (SnackbarManager$SnackbarRecord) this.mRootNode;
                    if (!snackbarManager$SnackbarRecord.paused) {
                        snackbarManager$SnackbarRecord.paused = true;
                        ((Handler) this.mEmojiCharArray).removeCallbacksAndMessages(snackbarManager$SnackbarRecord);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void restoreTimeoutIfPaused(BaseTransientBottomBar.AnonymousClass5 anonymousClass5) {
        synchronized (this.mMetadataList) {
            try {
                if (isCurrentSnackbarLocked(anonymousClass5)) {
                    SnackbarManager$SnackbarRecord snackbarManager$SnackbarRecord = (SnackbarManager$SnackbarRecord) this.mRootNode;
                    if (snackbarManager$SnackbarRecord.paused) {
                        snackbarManager$SnackbarRecord.paused = false;
                        scheduleTimeoutLocked(snackbarManager$SnackbarRecord);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void scheduleTimeoutLocked(SnackbarManager$SnackbarRecord snackbarManager$SnackbarRecord) {
        Handler handler = (Handler) this.mEmojiCharArray;
        int i = snackbarManager$SnackbarRecord.duration;
        if (i == -2) {
            return;
        }
        if (i <= 0) {
            if (i == -1) {
                i = 1500;
            } else {
                i = 2750;
            }
        }
        handler.removeCallbacksAndMessages(snackbarManager$SnackbarRecord);
        handler.sendMessageDelayed(Message.obtain(handler, 0, snackbarManager$SnackbarRecord), i);
    }

    public Bundle setSavedState(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.mRootNode;
        if (bundle != null) {
            return (Bundle) hashMap.put(str, bundle);
        }
        return (Bundle) hashMap.remove(str);
    }

    public void showNextSnackbarLocked() {
        SnackbarManager$SnackbarRecord snackbarManager$SnackbarRecord = (SnackbarManager$SnackbarRecord) this.mTypeface;
        if (snackbarManager$SnackbarRecord != null) {
            this.mRootNode = snackbarManager$SnackbarRecord;
            this.mTypeface = null;
            BaseTransientBottomBar.AnonymousClass5 anonymousClass5 = (BaseTransientBottomBar.AnonymousClass5) snackbarManager$SnackbarRecord.callback.get();
            if (anonymousClass5 != null) {
                Handler handler = BaseTransientBottomBar.handler;
                handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
            } else {
                this.mRootNode = null;
            }
        }
    }

    public void snapToTargetExistingView() {
        RecyclerView.LayoutManager layoutManager;
        View view;
        RecyclerView recyclerView = (RecyclerView) this.mMetadataList;
        if (recyclerView != null && (layoutManager = recyclerView.mLayout) != null) {
            if (layoutManager.canScrollVertically()) {
                view = findCenterView(layoutManager, getVerticalHelper(layoutManager));
            } else if (layoutManager.canScrollHorizontally()) {
                view = findCenterView(layoutManager, getHorizontalHelper(layoutManager));
            } else {
                view = null;
            }
            if (view != null) {
                int[] calculateDistanceToFinalSnap = calculateDistanceToFinalSnap(layoutManager, view);
                int i = calculateDistanceToFinalSnap[0];
                if (i == 0 && calculateDistanceToFinalSnap[1] == 0) {
                    return;
                }
                ((RecyclerView) this.mMetadataList).smoothScrollBy$1(i, calculateDistanceToFinalSnap[1], false);
            }
        }
    }

    public MetadataRepo(int i) {
        switch (i) {
            case PreferencesProto$Value.STRING_FIELD_NUMBER /* 5 */:
                this.mMetadataList = new ArrayList();
                this.mEmojiCharArray = new HashMap();
                this.mRootNode = new HashMap();
                return;
            case PreferencesProto$Value.STRING_SET_FIELD_NUMBER /* 6 */:
                this.mEmojiCharArray = new RecyclerView.OnScrollListener() { // from class: androidx.recyclerview.widget.SnapHelper$1
                    public boolean mScrolled = false;

                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
                        if (i2 == 0 && this.mScrolled) {
                            this.mScrolled = false;
                            MetadataRepo.this.snapToTargetExistingView();
                        }
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrolled(RecyclerView recyclerView, int i2, int i3) {
                        if (i2 == 0 && i3 == 0) {
                            return;
                        }
                        this.mScrolled = true;
                    }
                };
                return;
            case PreferencesProto$Value.DOUBLE_FIELD_NUMBER /* 7 */:
                this.mMetadataList = new SimpleArrayMap(0);
                this.mEmojiCharArray = new SparseArray();
                this.mRootNode = new LongSparseArray();
                this.mTypeface = new SimpleArrayMap(0);
                return;
            case 8:
                this.mMetadataList = new Object();
                this.mEmojiCharArray = new Handler(Looper.getMainLooper(), new DecoderThread.AnonymousClass1(1, this));
                return;
            default:
                this.mMetadataList = new Pools$SimplePool(10);
                this.mEmojiCharArray = new SimpleArrayMap(0);
                this.mRootNode = new ArrayList();
                this.mTypeface = new HashSet();
                return;
        }
    }

    public MetadataRepo(Typeface typeface, MetadataList metadataList) {
        int i;
        int i2;
        int i3;
        int i4;
        this.mTypeface = typeface;
        this.mMetadataList = metadataList;
        this.mRootNode = new Node(1024);
        int __offset = metadataList.__offset(6);
        if (__offset != 0) {
            int i5 = __offset + metadataList.bb_pos;
            i = ((ByteBuffer) metadataList.bb).getInt(((ByteBuffer) metadataList.bb).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.mEmojiCharArray = new char[i * 2];
        int __offset2 = metadataList.__offset(6);
        if (__offset2 != 0) {
            int i6 = __offset2 + metadataList.bb_pos;
            i2 = ((ByteBuffer) metadataList.bb).getInt(((ByteBuffer) metadataList.bb).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            EmojiMetadata emojiMetadata = new EmojiMetadata(this, i7);
            MetadataItem metadataItem = emojiMetadata.getMetadataItem();
            int __offset3 = metadataItem.__offset(4);
            Character.toChars(__offset3 != 0 ? ((ByteBuffer) metadataItem.bb).getInt(__offset3 + metadataItem.bb_pos) : 0, (char[]) this.mEmojiCharArray, i7 * 2);
            MetadataItem metadataItem2 = emojiMetadata.getMetadataItem();
            int __offset4 = metadataItem2.__offset(16);
            if (__offset4 != 0) {
                int i8 = __offset4 + metadataItem2.bb_pos;
                i3 = ((ByteBuffer) metadataItem2.bb).getInt(((ByteBuffer) metadataItem2.bb).getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            BundleKt.checkArgument("invalid metadata codepoint length", i3 > 0);
            Node node = (Node) this.mRootNode;
            MetadataItem metadataItem3 = emojiMetadata.getMetadataItem();
            int __offset5 = metadataItem3.__offset(16);
            if (__offset5 != 0) {
                int i9 = __offset5 + metadataItem3.bb_pos;
                i4 = ((ByteBuffer) metadataItem3.bb).getInt(((ByteBuffer) metadataItem3.bb).getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            node.put(emojiMetadata, 0, i4 - 1);
        }
    }

    public MetadataRepo(Context context, ActionMode.Callback callback) {
        this.mEmojiCharArray = context;
        this.mMetadataList = callback;
        this.mRootNode = new ArrayList();
        this.mTypeface = new SimpleArrayMap(0);
    }

    public MetadataRepo(Signature signature) {
        this.mMetadataList = signature;
        this.mEmojiCharArray = null;
        this.mRootNode = null;
        this.mTypeface = null;
    }

    public MetadataRepo(Cipher cipher) {
        this.mMetadataList = null;
        this.mEmojiCharArray = cipher;
        this.mRootNode = null;
        this.mTypeface = null;
    }

    public MetadataRepo(Mac mac) {
        this.mMetadataList = null;
        this.mEmojiCharArray = null;
        this.mRootNode = mac;
        this.mTypeface = null;
    }

    public MetadataRepo(IdentityCredential identityCredential) {
        this.mMetadataList = null;
        this.mEmojiCharArray = null;
        this.mRootNode = null;
        this.mTypeface = identityCredential;
    }
}

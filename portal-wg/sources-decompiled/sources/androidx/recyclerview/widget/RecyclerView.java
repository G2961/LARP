package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.view.ActionMode;
import androidx.collection.CircularArray;
import androidx.collection.LongSparseArray;
import androidx.collection.SimpleArrayMap;
import androidx.core.os.TraceCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat$Api19Impl;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.EdgeEffectCompat$Api21Impl;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.MetadataRepo;
import androidx.preference.Preference;
import androidx.recyclerview.R$styleable;
import androidx.recyclerview.widget.AdapterHelper;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;
import androidx.transition.Transition;
import com.google.zxing.qrcode.decoder.Version;
import com.portal.wg.lite.crypto.KeyPair;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup {
    public static final Class[] LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE;
    public static final int[] NESTED_SCROLLING_ATTRS = {R.attr.nestedScrollingEnabled};
    public static final ViewDragHelper.AnonymousClass1 sQuinticInterpolator;
    public RecyclerViewAccessibilityDelegate mAccessibilityDelegate;
    public final AccessibilityManager mAccessibilityManager;
    public ActionMode mAdapter;
    public final AdapterHelper mAdapterHelper;
    public boolean mAdapterUpdateDuringMeasure;
    public EdgeEffect mBottomGlow;
    public final MenuHostHelper mChildHelper;
    public boolean mClipToPadding;
    public boolean mDataSetHasChangedAfterLayout;
    public boolean mDispatchItemsChangedEvent;
    public int mDispatchScrollCounter;
    public int mEatenAccessibilityChangeFlags;
    public final Transition.AnonymousClass1 mEdgeEffectFactory;
    public boolean mFirstLayoutComplete;
    public GapWorker mGapWorker;
    public boolean mHasFixedSize;
    public boolean mIgnoreMotionEventTillDown;
    public int mInitialTouchX;
    public int mInitialTouchY;
    public int mInterceptRequestLayoutDepth;
    public FastScroller mInterceptingOnItemTouchListener;
    public boolean mIsAttached;
    public final DefaultItemAnimator mItemAnimator;
    public final AnonymousClass1 mItemAnimatorRunner;
    public final ArrayList mItemDecorations;
    public boolean mItemsAddedOrRemoved;
    public boolean mItemsChanged;
    public int mLastTouchX;
    public int mLastTouchY;
    public LayoutManager mLayout;
    public int mLayoutOrScrollCounter;
    public boolean mLayoutSuppressed;
    public boolean mLayoutWasDefered;
    public EdgeEffect mLeftGlow;
    public final int mMaxFlingVelocity;
    public final int mMinFlingVelocity;
    public final int[] mMinMaxLayoutPositions;
    public final int[] mNestedOffsets;
    public final RecyclerViewDataObserver mObserver;
    public MetadataRepo mOnFlingListener;
    public final ArrayList mOnItemTouchListeners;
    public final ArrayList mPendingAccessibilityImportanceChange;
    public SavedState mPendingSavedState;
    public boolean mPostedAnimatorRunner;
    public final CircularArray mPrefetchRegistry;
    public final boolean mPreserveFocusAfterLayout;
    public final Recycler mRecycler;
    public final int[] mReusableIntPair;
    public EdgeEffect mRightGlow;
    public final float mScaledHorizontalScrollFactor;
    public final float mScaledVerticalScrollFactor;
    public ArrayList mScrollListeners;
    public final int[] mScrollOffset;
    public int mScrollPointerId;
    public int mScrollState;
    public NestedScrollingChildHelper mScrollingChildHelper;
    public final State mState;
    public final Rect mTempRect;
    public final Rect mTempRect2;
    public final RectF mTempRectF;
    public EdgeEffect mTopGlow;
    public final int mTouchSlop;
    public final AnonymousClass1 mUpdateChildViewsRunnable;
    public VelocityTracker mVelocityTracker;
    public final ViewFlinger mViewFlinger;
    public final AnonymousClass4 mViewInfoProcessCallback;
    public final KeyPair mViewInfoStore;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.recyclerview.widget.RecyclerView$1 */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ RecyclerView this$0;

        public /* synthetic */ AnonymousClass1(RecyclerView recyclerView, int i) {
            r2 = i;
            this.this$0 = recyclerView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z;
            long j;
            int i = r2;
            RecyclerView recyclerView = this.this$0;
            switch (i) {
                case 0:
                    if (recyclerView.mFirstLayoutComplete && !recyclerView.isLayoutRequested()) {
                        if (!recyclerView.mIsAttached) {
                            recyclerView.requestLayout();
                            return;
                        } else if (recyclerView.mLayoutSuppressed) {
                            recyclerView.mLayoutWasDefered = true;
                            return;
                        } else {
                            recyclerView.consumePendingUpdateOperations();
                            return;
                        }
                    }
                    return;
                default:
                    final DefaultItemAnimator defaultItemAnimator = recyclerView.mItemAnimator;
                    if (defaultItemAnimator != null) {
                        long j2 = defaultItemAnimator.mRemoveDuration;
                        ArrayList arrayList = defaultItemAnimator.mPendingRemovals;
                        boolean isEmpty = arrayList.isEmpty();
                        ArrayList arrayList2 = defaultItemAnimator.mPendingMoves;
                        boolean isEmpty2 = arrayList2.isEmpty();
                        ArrayList arrayList3 = defaultItemAnimator.mPendingChanges;
                        boolean isEmpty3 = arrayList3.isEmpty();
                        ArrayList arrayList4 = defaultItemAnimator.mPendingAdditions;
                        boolean isEmpty4 = arrayList4.isEmpty();
                        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ViewHolder viewHolder = (ViewHolder) it.next();
                                View view = viewHolder.itemView;
                                ViewPropertyAnimator animate = view.animate();
                                defaultItemAnimator.mRemoveAnimations.add(viewHolder);
                                animate.setDuration(j2).alpha(0.0f).setListener(new DefaultItemAnimator.AnonymousClass4(viewHolder, animate, view)).start();
                                arrayList = arrayList;
                                isEmpty = isEmpty;
                            }
                            boolean z2 = isEmpty;
                            arrayList.clear();
                            if (!isEmpty2) {
                                final ArrayList arrayList5 = new ArrayList();
                                arrayList5.addAll(arrayList2);
                                defaultItemAnimator.mMovesList.add(arrayList5);
                                arrayList2.clear();
                                final int i2 = 0;
                                Runnable runnable = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        final View view2;
                                        switch (i2) {
                                            case 0:
                                                ArrayList arrayList6 = arrayList5;
                                                Iterator it2 = arrayList6.iterator();
                                                while (true) {
                                                    boolean hasNext = it2.hasNext();
                                                    final DefaultItemAnimator defaultItemAnimator2 = defaultItemAnimator;
                                                    if (hasNext) {
                                                        MoveInfo moveInfo = (MoveInfo) it2.next();
                                                        final RecyclerView.ViewHolder viewHolder2 = moveInfo.holder;
                                                        int i3 = moveInfo.fromX;
                                                        int i4 = moveInfo.fromY;
                                                        int i5 = moveInfo.toX;
                                                        int i6 = moveInfo.toY;
                                                        defaultItemAnimator2.getClass();
                                                        final View view3 = viewHolder2.itemView;
                                                        final int i7 = i5 - i3;
                                                        final int i8 = i6 - i4;
                                                        if (i7 != 0) {
                                                            view3.animate().translationX(0.0f);
                                                        }
                                                        if (i8 != 0) {
                                                            view3.animate().translationY(0.0f);
                                                        }
                                                        final ViewPropertyAnimator animate2 = view3.animate();
                                                        defaultItemAnimator2.mMoveAnimations.add(viewHolder2);
                                                        animate2.setDuration(defaultItemAnimator2.mMoveDuration).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.6
                                                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                            public final void onAnimationCancel(Animator animator) {
                                                                int i9 = i7;
                                                                View view4 = view3;
                                                                if (i9 != 0) {
                                                                    view4.setTranslationX(0.0f);
                                                                }
                                                                if (i8 != 0) {
                                                                    view4.setTranslationY(0.0f);
                                                                }
                                                            }

                                                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                            public final void onAnimationEnd(Animator animator) {
                                                                animate2.setListener(null);
                                                                DefaultItemAnimator defaultItemAnimator3 = DefaultItemAnimator.this;
                                                                RecyclerView.ViewHolder viewHolder3 = viewHolder2;
                                                                defaultItemAnimator3.dispatchAnimationFinished(viewHolder3);
                                                                defaultItemAnimator3.mMoveAnimations.remove(viewHolder3);
                                                                defaultItemAnimator3.dispatchFinishedWhenDone();
                                                            }

                                                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                            public final void onAnimationStart(Animator animator) {
                                                                DefaultItemAnimator.this.getClass();
                                                            }
                                                        }).start();
                                                    } else {
                                                        arrayList6.clear();
                                                        defaultItemAnimator2.mMovesList.remove(arrayList6);
                                                        return;
                                                    }
                                                }
                                            case 1:
                                                ArrayList arrayList7 = arrayList5;
                                                Iterator it3 = arrayList7.iterator();
                                                while (true) {
                                                    boolean hasNext2 = it3.hasNext();
                                                    final DefaultItemAnimator defaultItemAnimator3 = defaultItemAnimator;
                                                    if (hasNext2) {
                                                        final ChangeInfo changeInfo = (ChangeInfo) it3.next();
                                                        ArrayList arrayList8 = defaultItemAnimator3.mChangeAnimations;
                                                        long j3 = defaultItemAnimator3.mChangeDuration;
                                                        RecyclerView.ViewHolder viewHolder3 = changeInfo.oldHolder;
                                                        View view4 = null;
                                                        if (viewHolder3 == null) {
                                                            view2 = null;
                                                        } else {
                                                            view2 = viewHolder3.itemView;
                                                        }
                                                        RecyclerView.ViewHolder viewHolder4 = changeInfo.newHolder;
                                                        if (viewHolder4 != null) {
                                                            view4 = viewHolder4.itemView;
                                                        }
                                                        final View view5 = view4;
                                                        if (view2 != null) {
                                                            final ViewPropertyAnimator duration = view2.animate().setDuration(j3);
                                                            arrayList8.add(changeInfo.oldHolder);
                                                            duration.translationX(changeInfo.toX - changeInfo.fromX);
                                                            duration.translationY(changeInfo.toY - changeInfo.fromY);
                                                            final int i9 = 0;
                                                            duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationEnd(Animator animator) {
                                                                    switch (i9) {
                                                                        case 0:
                                                                            duration.setListener(null);
                                                                            View view6 = view2;
                                                                            view6.setAlpha(1.0f);
                                                                            view6.setTranslationX(0.0f);
                                                                            view6.setTranslationY(0.0f);
                                                                            ChangeInfo changeInfo2 = changeInfo;
                                                                            RecyclerView.ViewHolder viewHolder5 = changeInfo2.oldHolder;
                                                                            DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator3;
                                                                            defaultItemAnimator4.dispatchAnimationFinished(viewHolder5);
                                                                            defaultItemAnimator4.mChangeAnimations.remove(changeInfo2.oldHolder);
                                                                            defaultItemAnimator4.dispatchFinishedWhenDone();
                                                                            return;
                                                                        default:
                                                                            duration.setListener(null);
                                                                            View view7 = view2;
                                                                            view7.setAlpha(1.0f);
                                                                            view7.setTranslationX(0.0f);
                                                                            view7.setTranslationY(0.0f);
                                                                            ChangeInfo changeInfo3 = changeInfo;
                                                                            RecyclerView.ViewHolder viewHolder6 = changeInfo3.newHolder;
                                                                            DefaultItemAnimator defaultItemAnimator5 = defaultItemAnimator3;
                                                                            defaultItemAnimator5.dispatchAnimationFinished(viewHolder6);
                                                                            defaultItemAnimator5.mChangeAnimations.remove(changeInfo3.newHolder);
                                                                            defaultItemAnimator5.dispatchFinishedWhenDone();
                                                                            return;
                                                                    }
                                                                }

                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationStart(Animator animator) {
                                                                    switch (i9) {
                                                                        case 0:
                                                                            RecyclerView.ViewHolder viewHolder5 = changeInfo.oldHolder;
                                                                            defaultItemAnimator3.getClass();
                                                                            return;
                                                                        default:
                                                                            RecyclerView.ViewHolder viewHolder6 = changeInfo.newHolder;
                                                                            defaultItemAnimator3.getClass();
                                                                            return;
                                                                    }
                                                                }
                                                            }).start();
                                                        }
                                                        if (view5 != null) {
                                                            final ViewPropertyAnimator animate3 = view5.animate();
                                                            arrayList8.add(changeInfo.newHolder);
                                                            final int i10 = 1;
                                                            animate3.translationX(0.0f).translationY(0.0f).setDuration(j3).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationEnd(Animator animator) {
                                                                    switch (i10) {
                                                                        case 0:
                                                                            animate3.setListener(null);
                                                                            View view6 = view5;
                                                                            view6.setAlpha(1.0f);
                                                                            view6.setTranslationX(0.0f);
                                                                            view6.setTranslationY(0.0f);
                                                                            ChangeInfo changeInfo2 = changeInfo;
                                                                            RecyclerView.ViewHolder viewHolder5 = changeInfo2.oldHolder;
                                                                            DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator3;
                                                                            defaultItemAnimator4.dispatchAnimationFinished(viewHolder5);
                                                                            defaultItemAnimator4.mChangeAnimations.remove(changeInfo2.oldHolder);
                                                                            defaultItemAnimator4.dispatchFinishedWhenDone();
                                                                            return;
                                                                        default:
                                                                            animate3.setListener(null);
                                                                            View view7 = view5;
                                                                            view7.setAlpha(1.0f);
                                                                            view7.setTranslationX(0.0f);
                                                                            view7.setTranslationY(0.0f);
                                                                            ChangeInfo changeInfo3 = changeInfo;
                                                                            RecyclerView.ViewHolder viewHolder6 = changeInfo3.newHolder;
                                                                            DefaultItemAnimator defaultItemAnimator5 = defaultItemAnimator3;
                                                                            defaultItemAnimator5.dispatchAnimationFinished(viewHolder6);
                                                                            defaultItemAnimator5.mChangeAnimations.remove(changeInfo3.newHolder);
                                                                            defaultItemAnimator5.dispatchFinishedWhenDone();
                                                                            return;
                                                                    }
                                                                }

                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationStart(Animator animator) {
                                                                    switch (i10) {
                                                                        case 0:
                                                                            RecyclerView.ViewHolder viewHolder5 = changeInfo.oldHolder;
                                                                            defaultItemAnimator3.getClass();
                                                                            return;
                                                                        default:
                                                                            RecyclerView.ViewHolder viewHolder6 = changeInfo.newHolder;
                                                                            defaultItemAnimator3.getClass();
                                                                            return;
                                                                    }
                                                                }
                                                            }).start();
                                                        }
                                                    } else {
                                                        arrayList7.clear();
                                                        defaultItemAnimator3.mChangesList.remove(arrayList7);
                                                        return;
                                                    }
                                                }
                                            default:
                                                ArrayList arrayList9 = arrayList5;
                                                Iterator it4 = arrayList9.iterator();
                                                while (true) {
                                                    boolean hasNext3 = it4.hasNext();
                                                    DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator;
                                                    if (hasNext3) {
                                                        RecyclerView.ViewHolder viewHolder5 = (RecyclerView.ViewHolder) it4.next();
                                                        defaultItemAnimator4.getClass();
                                                        View view6 = viewHolder5.itemView;
                                                        ViewPropertyAnimator animate4 = view6.animate();
                                                        defaultItemAnimator4.mAddAnimations.add(viewHolder5);
                                                        animate4.alpha(1.0f).setDuration(defaultItemAnimator4.mAddDuration).setListener(new AnonymousClass4(viewHolder5, view6, animate4)).start();
                                                    } else {
                                                        arrayList9.clear();
                                                        defaultItemAnimator4.mAdditionsList.remove(arrayList9);
                                                        return;
                                                    }
                                                }
                                        }
                                    }
                                };
                                if (!z2) {
                                    View view2 = ((DefaultItemAnimator.MoveInfo) arrayList5.get(0)).holder.itemView;
                                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                                    ViewCompat.Api16Impl.postOnAnimationDelayed(view2, runnable, j2);
                                } else {
                                    runnable.run();
                                }
                            }
                            if (!isEmpty3) {
                                final ArrayList arrayList6 = new ArrayList();
                                arrayList6.addAll(arrayList3);
                                defaultItemAnimator.mChangesList.add(arrayList6);
                                arrayList3.clear();
                                final int i3 = 1;
                                Runnable runnable2 = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        final View view22;
                                        switch (i3) {
                                            case 0:
                                                ArrayList arrayList62 = arrayList6;
                                                Iterator it2 = arrayList62.iterator();
                                                while (true) {
                                                    boolean hasNext = it2.hasNext();
                                                    final DefaultItemAnimator defaultItemAnimator2 = defaultItemAnimator;
                                                    if (hasNext) {
                                                        MoveInfo moveInfo = (MoveInfo) it2.next();
                                                        final RecyclerView.ViewHolder viewHolder2 = moveInfo.holder;
                                                        int i32 = moveInfo.fromX;
                                                        int i4 = moveInfo.fromY;
                                                        int i5 = moveInfo.toX;
                                                        int i6 = moveInfo.toY;
                                                        defaultItemAnimator2.getClass();
                                                        final View view3 = viewHolder2.itemView;
                                                        final int i7 = i5 - i32;
                                                        final int i8 = i6 - i4;
                                                        if (i7 != 0) {
                                                            view3.animate().translationX(0.0f);
                                                        }
                                                        if (i8 != 0) {
                                                            view3.animate().translationY(0.0f);
                                                        }
                                                        final ViewPropertyAnimator animate2 = view3.animate();
                                                        defaultItemAnimator2.mMoveAnimations.add(viewHolder2);
                                                        animate2.setDuration(defaultItemAnimator2.mMoveDuration).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.6
                                                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                            public final void onAnimationCancel(Animator animator) {
                                                                int i9 = i7;
                                                                View view4 = view3;
                                                                if (i9 != 0) {
                                                                    view4.setTranslationX(0.0f);
                                                                }
                                                                if (i8 != 0) {
                                                                    view4.setTranslationY(0.0f);
                                                                }
                                                            }

                                                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                            public final void onAnimationEnd(Animator animator) {
                                                                animate2.setListener(null);
                                                                DefaultItemAnimator defaultItemAnimator3 = DefaultItemAnimator.this;
                                                                RecyclerView.ViewHolder viewHolder3 = viewHolder2;
                                                                defaultItemAnimator3.dispatchAnimationFinished(viewHolder3);
                                                                defaultItemAnimator3.mMoveAnimations.remove(viewHolder3);
                                                                defaultItemAnimator3.dispatchFinishedWhenDone();
                                                            }

                                                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                            public final void onAnimationStart(Animator animator) {
                                                                DefaultItemAnimator.this.getClass();
                                                            }
                                                        }).start();
                                                    } else {
                                                        arrayList62.clear();
                                                        defaultItemAnimator2.mMovesList.remove(arrayList62);
                                                        return;
                                                    }
                                                }
                                            case 1:
                                                ArrayList arrayList7 = arrayList6;
                                                Iterator it3 = arrayList7.iterator();
                                                while (true) {
                                                    boolean hasNext2 = it3.hasNext();
                                                    final DefaultItemAnimator defaultItemAnimator3 = defaultItemAnimator;
                                                    if (hasNext2) {
                                                        final ChangeInfo changeInfo = (ChangeInfo) it3.next();
                                                        ArrayList arrayList8 = defaultItemAnimator3.mChangeAnimations;
                                                        long j3 = defaultItemAnimator3.mChangeDuration;
                                                        RecyclerView.ViewHolder viewHolder3 = changeInfo.oldHolder;
                                                        View view4 = null;
                                                        if (viewHolder3 == null) {
                                                            view22 = null;
                                                        } else {
                                                            view22 = viewHolder3.itemView;
                                                        }
                                                        RecyclerView.ViewHolder viewHolder4 = changeInfo.newHolder;
                                                        if (viewHolder4 != null) {
                                                            view4 = viewHolder4.itemView;
                                                        }
                                                        final View view5 = view4;
                                                        if (view22 != null) {
                                                            final ViewPropertyAnimator duration = view22.animate().setDuration(j3);
                                                            arrayList8.add(changeInfo.oldHolder);
                                                            duration.translationX(changeInfo.toX - changeInfo.fromX);
                                                            duration.translationY(changeInfo.toY - changeInfo.fromY);
                                                            final int i9 = 0;
                                                            duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationEnd(Animator animator) {
                                                                    switch (i9) {
                                                                        case 0:
                                                                            duration.setListener(null);
                                                                            View view6 = view22;
                                                                            view6.setAlpha(1.0f);
                                                                            view6.setTranslationX(0.0f);
                                                                            view6.setTranslationY(0.0f);
                                                                            ChangeInfo changeInfo2 = changeInfo;
                                                                            RecyclerView.ViewHolder viewHolder5 = changeInfo2.oldHolder;
                                                                            DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator3;
                                                                            defaultItemAnimator4.dispatchAnimationFinished(viewHolder5);
                                                                            defaultItemAnimator4.mChangeAnimations.remove(changeInfo2.oldHolder);
                                                                            defaultItemAnimator4.dispatchFinishedWhenDone();
                                                                            return;
                                                                        default:
                                                                            duration.setListener(null);
                                                                            View view7 = view22;
                                                                            view7.setAlpha(1.0f);
                                                                            view7.setTranslationX(0.0f);
                                                                            view7.setTranslationY(0.0f);
                                                                            ChangeInfo changeInfo3 = changeInfo;
                                                                            RecyclerView.ViewHolder viewHolder6 = changeInfo3.newHolder;
                                                                            DefaultItemAnimator defaultItemAnimator5 = defaultItemAnimator3;
                                                                            defaultItemAnimator5.dispatchAnimationFinished(viewHolder6);
                                                                            defaultItemAnimator5.mChangeAnimations.remove(changeInfo3.newHolder);
                                                                            defaultItemAnimator5.dispatchFinishedWhenDone();
                                                                            return;
                                                                    }
                                                                }

                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationStart(Animator animator) {
                                                                    switch (i9) {
                                                                        case 0:
                                                                            RecyclerView.ViewHolder viewHolder5 = changeInfo.oldHolder;
                                                                            defaultItemAnimator3.getClass();
                                                                            return;
                                                                        default:
                                                                            RecyclerView.ViewHolder viewHolder6 = changeInfo.newHolder;
                                                                            defaultItemAnimator3.getClass();
                                                                            return;
                                                                    }
                                                                }
                                                            }).start();
                                                        }
                                                        if (view5 != null) {
                                                            final ViewPropertyAnimator animate3 = view5.animate();
                                                            arrayList8.add(changeInfo.newHolder);
                                                            final int i10 = 1;
                                                            animate3.translationX(0.0f).translationY(0.0f).setDuration(j3).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationEnd(Animator animator) {
                                                                    switch (i10) {
                                                                        case 0:
                                                                            animate3.setListener(null);
                                                                            View view6 = view5;
                                                                            view6.setAlpha(1.0f);
                                                                            view6.setTranslationX(0.0f);
                                                                            view6.setTranslationY(0.0f);
                                                                            ChangeInfo changeInfo2 = changeInfo;
                                                                            RecyclerView.ViewHolder viewHolder5 = changeInfo2.oldHolder;
                                                                            DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator3;
                                                                            defaultItemAnimator4.dispatchAnimationFinished(viewHolder5);
                                                                            defaultItemAnimator4.mChangeAnimations.remove(changeInfo2.oldHolder);
                                                                            defaultItemAnimator4.dispatchFinishedWhenDone();
                                                                            return;
                                                                        default:
                                                                            animate3.setListener(null);
                                                                            View view7 = view5;
                                                                            view7.setAlpha(1.0f);
                                                                            view7.setTranslationX(0.0f);
                                                                            view7.setTranslationY(0.0f);
                                                                            ChangeInfo changeInfo3 = changeInfo;
                                                                            RecyclerView.ViewHolder viewHolder6 = changeInfo3.newHolder;
                                                                            DefaultItemAnimator defaultItemAnimator5 = defaultItemAnimator3;
                                                                            defaultItemAnimator5.dispatchAnimationFinished(viewHolder6);
                                                                            defaultItemAnimator5.mChangeAnimations.remove(changeInfo3.newHolder);
                                                                            defaultItemAnimator5.dispatchFinishedWhenDone();
                                                                            return;
                                                                    }
                                                                }

                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationStart(Animator animator) {
                                                                    switch (i10) {
                                                                        case 0:
                                                                            RecyclerView.ViewHolder viewHolder5 = changeInfo.oldHolder;
                                                                            defaultItemAnimator3.getClass();
                                                                            return;
                                                                        default:
                                                                            RecyclerView.ViewHolder viewHolder6 = changeInfo.newHolder;
                                                                            defaultItemAnimator3.getClass();
                                                                            return;
                                                                    }
                                                                }
                                                            }).start();
                                                        }
                                                    } else {
                                                        arrayList7.clear();
                                                        defaultItemAnimator3.mChangesList.remove(arrayList7);
                                                        return;
                                                    }
                                                }
                                            default:
                                                ArrayList arrayList9 = arrayList6;
                                                Iterator it4 = arrayList9.iterator();
                                                while (true) {
                                                    boolean hasNext3 = it4.hasNext();
                                                    DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator;
                                                    if (hasNext3) {
                                                        RecyclerView.ViewHolder viewHolder5 = (RecyclerView.ViewHolder) it4.next();
                                                        defaultItemAnimator4.getClass();
                                                        View view6 = viewHolder5.itemView;
                                                        ViewPropertyAnimator animate4 = view6.animate();
                                                        defaultItemAnimator4.mAddAnimations.add(viewHolder5);
                                                        animate4.alpha(1.0f).setDuration(defaultItemAnimator4.mAddDuration).setListener(new AnonymousClass4(viewHolder5, view6, animate4)).start();
                                                    } else {
                                                        arrayList9.clear();
                                                        defaultItemAnimator4.mAdditionsList.remove(arrayList9);
                                                        return;
                                                    }
                                                }
                                        }
                                    }
                                };
                                if (!z2) {
                                    View view3 = ((DefaultItemAnimator.ChangeInfo) arrayList6.get(0)).oldHolder.itemView;
                                    WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                                    ViewCompat.Api16Impl.postOnAnimationDelayed(view3, runnable2, j2);
                                } else {
                                    runnable2.run();
                                }
                            }
                            if (!isEmpty4) {
                                final ArrayList arrayList7 = new ArrayList();
                                arrayList7.addAll(arrayList4);
                                defaultItemAnimator.mAdditionsList.add(arrayList7);
                                arrayList4.clear();
                                final int i4 = 2;
                                Runnable runnable3 = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        final View view22;
                                        switch (i4) {
                                            case 0:
                                                ArrayList arrayList62 = arrayList7;
                                                Iterator it2 = arrayList62.iterator();
                                                while (true) {
                                                    boolean hasNext = it2.hasNext();
                                                    final DefaultItemAnimator defaultItemAnimator2 = defaultItemAnimator;
                                                    if (hasNext) {
                                                        MoveInfo moveInfo = (MoveInfo) it2.next();
                                                        final RecyclerView.ViewHolder viewHolder2 = moveInfo.holder;
                                                        int i32 = moveInfo.fromX;
                                                        int i42 = moveInfo.fromY;
                                                        int i5 = moveInfo.toX;
                                                        int i6 = moveInfo.toY;
                                                        defaultItemAnimator2.getClass();
                                                        final View view32 = viewHolder2.itemView;
                                                        final int i7 = i5 - i32;
                                                        final int i8 = i6 - i42;
                                                        if (i7 != 0) {
                                                            view32.animate().translationX(0.0f);
                                                        }
                                                        if (i8 != 0) {
                                                            view32.animate().translationY(0.0f);
                                                        }
                                                        final ViewPropertyAnimator animate2 = view32.animate();
                                                        defaultItemAnimator2.mMoveAnimations.add(viewHolder2);
                                                        animate2.setDuration(defaultItemAnimator2.mMoveDuration).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.6
                                                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                            public final void onAnimationCancel(Animator animator) {
                                                                int i9 = i7;
                                                                View view4 = view32;
                                                                if (i9 != 0) {
                                                                    view4.setTranslationX(0.0f);
                                                                }
                                                                if (i8 != 0) {
                                                                    view4.setTranslationY(0.0f);
                                                                }
                                                            }

                                                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                            public final void onAnimationEnd(Animator animator) {
                                                                animate2.setListener(null);
                                                                DefaultItemAnimator defaultItemAnimator3 = DefaultItemAnimator.this;
                                                                RecyclerView.ViewHolder viewHolder3 = viewHolder2;
                                                                defaultItemAnimator3.dispatchAnimationFinished(viewHolder3);
                                                                defaultItemAnimator3.mMoveAnimations.remove(viewHolder3);
                                                                defaultItemAnimator3.dispatchFinishedWhenDone();
                                                            }

                                                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                            public final void onAnimationStart(Animator animator) {
                                                                DefaultItemAnimator.this.getClass();
                                                            }
                                                        }).start();
                                                    } else {
                                                        arrayList62.clear();
                                                        defaultItemAnimator2.mMovesList.remove(arrayList62);
                                                        return;
                                                    }
                                                }
                                            case 1:
                                                ArrayList arrayList72 = arrayList7;
                                                Iterator it3 = arrayList72.iterator();
                                                while (true) {
                                                    boolean hasNext2 = it3.hasNext();
                                                    final DefaultItemAnimator defaultItemAnimator3 = defaultItemAnimator;
                                                    if (hasNext2) {
                                                        final ChangeInfo changeInfo = (ChangeInfo) it3.next();
                                                        ArrayList arrayList8 = defaultItemAnimator3.mChangeAnimations;
                                                        long j3 = defaultItemAnimator3.mChangeDuration;
                                                        RecyclerView.ViewHolder viewHolder3 = changeInfo.oldHolder;
                                                        View view4 = null;
                                                        if (viewHolder3 == null) {
                                                            view22 = null;
                                                        } else {
                                                            view22 = viewHolder3.itemView;
                                                        }
                                                        RecyclerView.ViewHolder viewHolder4 = changeInfo.newHolder;
                                                        if (viewHolder4 != null) {
                                                            view4 = viewHolder4.itemView;
                                                        }
                                                        final View view5 = view4;
                                                        if (view22 != null) {
                                                            final ViewPropertyAnimator duration = view22.animate().setDuration(j3);
                                                            arrayList8.add(changeInfo.oldHolder);
                                                            duration.translationX(changeInfo.toX - changeInfo.fromX);
                                                            duration.translationY(changeInfo.toY - changeInfo.fromY);
                                                            final int i9 = 0;
                                                            duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationEnd(Animator animator) {
                                                                    switch (i9) {
                                                                        case 0:
                                                                            duration.setListener(null);
                                                                            View view6 = view22;
                                                                            view6.setAlpha(1.0f);
                                                                            view6.setTranslationX(0.0f);
                                                                            view6.setTranslationY(0.0f);
                                                                            ChangeInfo changeInfo2 = changeInfo;
                                                                            RecyclerView.ViewHolder viewHolder5 = changeInfo2.oldHolder;
                                                                            DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator3;
                                                                            defaultItemAnimator4.dispatchAnimationFinished(viewHolder5);
                                                                            defaultItemAnimator4.mChangeAnimations.remove(changeInfo2.oldHolder);
                                                                            defaultItemAnimator4.dispatchFinishedWhenDone();
                                                                            return;
                                                                        default:
                                                                            duration.setListener(null);
                                                                            View view7 = view22;
                                                                            view7.setAlpha(1.0f);
                                                                            view7.setTranslationX(0.0f);
                                                                            view7.setTranslationY(0.0f);
                                                                            ChangeInfo changeInfo3 = changeInfo;
                                                                            RecyclerView.ViewHolder viewHolder6 = changeInfo3.newHolder;
                                                                            DefaultItemAnimator defaultItemAnimator5 = defaultItemAnimator3;
                                                                            defaultItemAnimator5.dispatchAnimationFinished(viewHolder6);
                                                                            defaultItemAnimator5.mChangeAnimations.remove(changeInfo3.newHolder);
                                                                            defaultItemAnimator5.dispatchFinishedWhenDone();
                                                                            return;
                                                                    }
                                                                }

                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationStart(Animator animator) {
                                                                    switch (i9) {
                                                                        case 0:
                                                                            RecyclerView.ViewHolder viewHolder5 = changeInfo.oldHolder;
                                                                            defaultItemAnimator3.getClass();
                                                                            return;
                                                                        default:
                                                                            RecyclerView.ViewHolder viewHolder6 = changeInfo.newHolder;
                                                                            defaultItemAnimator3.getClass();
                                                                            return;
                                                                    }
                                                                }
                                                            }).start();
                                                        }
                                                        if (view5 != null) {
                                                            final ViewPropertyAnimator animate3 = view5.animate();
                                                            arrayList8.add(changeInfo.newHolder);
                                                            final int i10 = 1;
                                                            animate3.translationX(0.0f).translationY(0.0f).setDuration(j3).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationEnd(Animator animator) {
                                                                    switch (i10) {
                                                                        case 0:
                                                                            animate3.setListener(null);
                                                                            View view6 = view5;
                                                                            view6.setAlpha(1.0f);
                                                                            view6.setTranslationX(0.0f);
                                                                            view6.setTranslationY(0.0f);
                                                                            ChangeInfo changeInfo2 = changeInfo;
                                                                            RecyclerView.ViewHolder viewHolder5 = changeInfo2.oldHolder;
                                                                            DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator3;
                                                                            defaultItemAnimator4.dispatchAnimationFinished(viewHolder5);
                                                                            defaultItemAnimator4.mChangeAnimations.remove(changeInfo2.oldHolder);
                                                                            defaultItemAnimator4.dispatchFinishedWhenDone();
                                                                            return;
                                                                        default:
                                                                            animate3.setListener(null);
                                                                            View view7 = view5;
                                                                            view7.setAlpha(1.0f);
                                                                            view7.setTranslationX(0.0f);
                                                                            view7.setTranslationY(0.0f);
                                                                            ChangeInfo changeInfo3 = changeInfo;
                                                                            RecyclerView.ViewHolder viewHolder6 = changeInfo3.newHolder;
                                                                            DefaultItemAnimator defaultItemAnimator5 = defaultItemAnimator3;
                                                                            defaultItemAnimator5.dispatchAnimationFinished(viewHolder6);
                                                                            defaultItemAnimator5.mChangeAnimations.remove(changeInfo3.newHolder);
                                                                            defaultItemAnimator5.dispatchFinishedWhenDone();
                                                                            return;
                                                                    }
                                                                }

                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationStart(Animator animator) {
                                                                    switch (i10) {
                                                                        case 0:
                                                                            RecyclerView.ViewHolder viewHolder5 = changeInfo.oldHolder;
                                                                            defaultItemAnimator3.getClass();
                                                                            return;
                                                                        default:
                                                                            RecyclerView.ViewHolder viewHolder6 = changeInfo.newHolder;
                                                                            defaultItemAnimator3.getClass();
                                                                            return;
                                                                    }
                                                                }
                                                            }).start();
                                                        }
                                                    } else {
                                                        arrayList72.clear();
                                                        defaultItemAnimator3.mChangesList.remove(arrayList72);
                                                        return;
                                                    }
                                                }
                                            default:
                                                ArrayList arrayList9 = arrayList7;
                                                Iterator it4 = arrayList9.iterator();
                                                while (true) {
                                                    boolean hasNext3 = it4.hasNext();
                                                    DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator;
                                                    if (hasNext3) {
                                                        RecyclerView.ViewHolder viewHolder5 = (RecyclerView.ViewHolder) it4.next();
                                                        defaultItemAnimator4.getClass();
                                                        View view6 = viewHolder5.itemView;
                                                        ViewPropertyAnimator animate4 = view6.animate();
                                                        defaultItemAnimator4.mAddAnimations.add(viewHolder5);
                                                        animate4.alpha(1.0f).setDuration(defaultItemAnimator4.mAddDuration).setListener(new AnonymousClass4(viewHolder5, view6, animate4)).start();
                                                    } else {
                                                        arrayList9.clear();
                                                        defaultItemAnimator4.mAdditionsList.remove(arrayList9);
                                                        return;
                                                    }
                                                }
                                        }
                                    }
                                };
                                if (z2 && isEmpty2 && isEmpty3) {
                                    runnable3.run();
                                } else {
                                    long j3 = 0;
                                    if (z2) {
                                        j2 = 0;
                                    }
                                    if (!isEmpty2) {
                                        j = defaultItemAnimator.mMoveDuration;
                                    } else {
                                        j = 0;
                                    }
                                    if (!isEmpty3) {
                                        j3 = defaultItemAnimator.mChangeDuration;
                                    }
                                    long max = Math.max(j, j3) + j2;
                                    z = false;
                                    View view4 = ((ViewHolder) arrayList7.get(0)).itemView;
                                    WeakHashMap weakHashMap3 = ViewCompat.sViewPropertyAnimatorMap;
                                    ViewCompat.Api16Impl.postOnAnimationDelayed(view4, runnable3, max);
                                    recyclerView.mPostedAnimatorRunner = z;
                                    return;
                                }
                            }
                        }
                    }
                    z = false;
                    recyclerView.mPostedAnimatorRunner = z;
                    return;
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.recyclerview.widget.RecyclerView$4 */
    /* loaded from: classes.dex */
    public final class AnonymousClass4 {
        public /* synthetic */ AnonymousClass4() {
        }

        public void dispatchUpdate(AdapterHelper.UpdateOp updateOp) {
            int i = updateOp.cmd;
            RecyclerView recyclerView = RecyclerView.this;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 8) {
                            return;
                        }
                        recyclerView.mLayout.onItemsMoved(updateOp.positionStart, updateOp.itemCount);
                        return;
                    }
                    recyclerView.mLayout.onItemsUpdated(updateOp.positionStart, updateOp.itemCount);
                    return;
                }
                recyclerView.mLayout.onItemsRemoved(updateOp.positionStart, updateOp.itemCount);
                return;
            }
            recyclerView.mLayout.onItemsAdded(updateOp.positionStart, updateOp.itemCount);
        }

        public ViewHolder findViewHolder(int i) {
            RecyclerView recyclerView = RecyclerView.this;
            int unfilteredChildCount = recyclerView.mChildHelper.getUnfilteredChildCount();
            int i2 = 0;
            ViewHolder viewHolder = null;
            while (true) {
                if (i2 >= unfilteredChildCount) {
                    break;
                }
                ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.getUnfilteredChildAt(i2));
                if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && childViewHolderInt.mPosition == i) {
                    if (((ArrayList) recyclerView.mChildHelper.mProviderToLifecycleContainers).contains(childViewHolderInt.itemView)) {
                        viewHolder = childViewHolderInt;
                    } else {
                        viewHolder = childViewHolderInt;
                        break;
                    }
                }
                i2++;
            }
            if (viewHolder != null) {
                if (!((ArrayList) recyclerView.mChildHelper.mProviderToLifecycleContainers).contains(viewHolder.itemView)) {
                    return viewHolder;
                }
            }
            return null;
        }

        public void markViewHoldersUpdated(int i, int i2, Object obj) {
            int i3;
            int i4;
            RecyclerView recyclerView = RecyclerView.this;
            int unfilteredChildCount = recyclerView.mChildHelper.getUnfilteredChildCount();
            int i5 = i2 + i;
            for (int i6 = 0; i6 < unfilteredChildCount; i6++) {
                View unfilteredChildAt = recyclerView.mChildHelper.getUnfilteredChildAt(i6);
                ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(unfilteredChildAt);
                if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && (i4 = childViewHolderInt.mPosition) >= i && i4 < i5) {
                    childViewHolderInt.addFlags(2);
                    if (obj == null) {
                        childViewHolderInt.addFlags(1024);
                    } else if ((1024 & childViewHolderInt.mFlags) == 0) {
                        if (childViewHolderInt.mPayloads == null) {
                            ArrayList arrayList = new ArrayList();
                            childViewHolderInt.mPayloads = arrayList;
                            childViewHolderInt.mUnmodifiedPayloads = Collections.unmodifiableList(arrayList);
                        }
                        childViewHolderInt.mPayloads.add(obj);
                    }
                    ((LayoutParams) unfilteredChildAt.getLayoutParams()).mInsetsDirty = true;
                }
            }
            Recycler recycler = recyclerView.mRecycler;
            ArrayList arrayList2 = recycler.mCachedViews;
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ViewHolder viewHolder = (ViewHolder) arrayList2.get(size);
                if (viewHolder != null && (i3 = viewHolder.mPosition) >= i && i3 < i5) {
                    viewHolder.addFlags(2);
                    recycler.recycleCachedViewAt(size);
                }
            }
            recyclerView.mItemsChanged = true;
        }

        public void offsetPositionsForAdd(int i, int i2) {
            RecyclerView recyclerView = RecyclerView.this;
            int unfilteredChildCount = recyclerView.mChildHelper.getUnfilteredChildCount();
            for (int i3 = 0; i3 < unfilteredChildCount; i3++) {
                ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.getUnfilteredChildAt(i3));
                if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.mPosition >= i) {
                    childViewHolderInt.offsetPosition(i2, false);
                    recyclerView.mState.mStructureChanged = true;
                }
            }
            ArrayList arrayList = recyclerView.mRecycler.mCachedViews;
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                ViewHolder viewHolder = (ViewHolder) arrayList.get(i4);
                if (viewHolder != null && viewHolder.mPosition >= i) {
                    viewHolder.offsetPosition(i2, true);
                }
            }
            recyclerView.requestLayout();
            recyclerView.mItemsAddedOrRemoved = true;
        }

        public void offsetPositionsForMove(int i, int i2) {
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int i8;
            int i9;
            RecyclerView recyclerView = RecyclerView.this;
            int unfilteredChildCount = recyclerView.mChildHelper.getUnfilteredChildCount();
            int i10 = -1;
            if (i < i2) {
                i4 = i;
                i3 = i2;
                i5 = -1;
            } else {
                i3 = i;
                i4 = i2;
                i5 = 1;
            }
            for (int i11 = 0; i11 < unfilteredChildCount; i11++) {
                ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.getUnfilteredChildAt(i11));
                if (childViewHolderInt != null && (i9 = childViewHolderInt.mPosition) >= i4 && i9 <= i3) {
                    if (i9 == i) {
                        childViewHolderInt.offsetPosition(i2 - i, false);
                    } else {
                        childViewHolderInt.offsetPosition(i5, false);
                    }
                    recyclerView.mState.mStructureChanged = true;
                }
            }
            ArrayList arrayList = recyclerView.mRecycler.mCachedViews;
            if (i < i2) {
                i7 = i;
                i6 = i2;
            } else {
                i6 = i;
                i7 = i2;
                i10 = 1;
            }
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                ViewHolder viewHolder = (ViewHolder) arrayList.get(i12);
                if (viewHolder != null && (i8 = viewHolder.mPosition) >= i7 && i8 <= i6) {
                    if (i8 == i) {
                        viewHolder.offsetPosition(i2 - i, false);
                    } else {
                        viewHolder.offsetPosition(i10, false);
                    }
                }
            }
            recyclerView.requestLayout();
            recyclerView.mItemsAddedOrRemoved = true;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void processAppeared(ViewHolder viewHolder, Version.ECB ecb, Version.ECB ecb2) {
            boolean z;
            viewHolder.setIsRecyclable(false);
            RecyclerView recyclerView = RecyclerView.this;
            DefaultItemAnimator defaultItemAnimator = recyclerView.mItemAnimator;
            if (ecb != null) {
                defaultItemAnimator.getClass();
                int i = ecb.count;
                int i2 = ecb2.count;
                if (i != i2 || ecb.dataCodewords != ecb2.dataCodewords) {
                    z = defaultItemAnimator.animateMove(viewHolder, i, ecb.dataCodewords, i2, ecb2.dataCodewords);
                    if (!z) {
                        recyclerView.postAnimationRunner();
                        return;
                    }
                    return;
                }
            }
            defaultItemAnimator.resetAnimation(viewHolder);
            viewHolder.itemView.setAlpha(0.0f);
            defaultItemAnimator.mPendingAdditions.add(viewHolder);
            z = true;
            if (!z) {
            }
        }

        public void processDisappeared(ViewHolder viewHolder, Version.ECB ecb, Version.ECB ecb2) {
            int i;
            int i2;
            boolean z;
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.mRecycler.unscrapView(viewHolder);
            recyclerView.addAnimatingView(viewHolder);
            viewHolder.setIsRecyclable(false);
            DefaultItemAnimator defaultItemAnimator = recyclerView.mItemAnimator;
            defaultItemAnimator.getClass();
            int i3 = ecb.count;
            int i4 = ecb.dataCodewords;
            View view = viewHolder.itemView;
            if (ecb2 == null) {
                i = view.getLeft();
            } else {
                i = ecb2.count;
            }
            int i5 = i;
            if (ecb2 == null) {
                i2 = view.getTop();
            } else {
                i2 = ecb2.dataCodewords;
            }
            int i6 = i2;
            if (!viewHolder.isRemoved() && (i3 != i5 || i4 != i6)) {
                view.layout(i5, i6, view.getWidth() + i5, view.getHeight() + i6);
                z = defaultItemAnimator.animateMove(viewHolder, i3, i4, i5, i6);
            } else {
                defaultItemAnimator.resetAnimation(viewHolder);
                defaultItemAnimator.mPendingRemovals.add(viewHolder);
                z = true;
            }
            if (z) {
                recyclerView.postAnimationRunner();
            }
        }

        public void removeViewAt(int i) {
            RecyclerView recyclerView = RecyclerView.this;
            View childAt = recyclerView.getChildAt(i);
            if (childAt != null) {
                RecyclerView.getChildViewHolderInt(childAt);
                childAt.clearAnimation();
            }
            recyclerView.removeViewAt(i);
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class AdapterDataObservable extends Observable {
        public final boolean hasObservers() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public final void notifyChanged() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.assertNotInLayoutOrScroll(null);
                recyclerView.mState.mStructureChanged = true;
                recyclerView.processDataSetCompletelyChanged(true);
                if (!recyclerView.mAdapterHelper.hasPendingUpdates()) {
                    recyclerView.requestLayout();
                }
            }
        }

        public final void notifyItemRangeChanged(int i, int i2, Preference preference) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                RecyclerViewDataObserver recyclerViewDataObserver = (RecyclerViewDataObserver) ((Observable) this).mObservers.get(size);
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.assertNotInLayoutOrScroll(null);
                AdapterHelper adapterHelper = recyclerView.mAdapterHelper;
                ArrayList arrayList = (ArrayList) adapterHelper.mPendingUpdates;
                if (i2 >= 1) {
                    arrayList.add(adapterHelper.obtainUpdateOp(preference, 4, i, i2));
                    adapterHelper.mExistingUpdateTypes = 4 | adapterHelper.mExistingUpdateTypes;
                    if (arrayList.size() == 1) {
                        recyclerViewDataObserver.triggerUpdateProcessor();
                    }
                }
            }
        }

        public final void notifyItemRangeInserted(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                RecyclerViewDataObserver recyclerViewDataObserver = (RecyclerViewDataObserver) ((Observable) this).mObservers.get(size);
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.assertNotInLayoutOrScroll(null);
                AdapterHelper adapterHelper = recyclerView.mAdapterHelper;
                ArrayList arrayList = (ArrayList) adapterHelper.mPendingUpdates;
                if (i2 >= 1) {
                    arrayList.add(adapterHelper.obtainUpdateOp(null, 1, i, i2));
                    adapterHelper.mExistingUpdateTypes |= 1;
                    if (arrayList.size() == 1) {
                        recyclerViewDataObserver.triggerUpdateProcessor();
                    }
                }
            }
        }

        public final void notifyItemRangeRemoved(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                RecyclerViewDataObserver recyclerViewDataObserver = (RecyclerViewDataObserver) ((Observable) this).mObservers.get(size);
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.assertNotInLayoutOrScroll(null);
                AdapterHelper adapterHelper = recyclerView.mAdapterHelper;
                ArrayList arrayList = (ArrayList) adapterHelper.mPendingUpdates;
                if (i2 >= 1) {
                    arrayList.add(adapterHelper.obtainUpdateOp(null, 2, i, i2));
                    adapterHelper.mExistingUpdateTypes |= 2;
                    if (arrayList.size() == 1) {
                        recyclerViewDataObserver.triggerUpdateProcessor();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class Recycler {
        public final ArrayList mAttachedScrap;
        public final ArrayList mCachedViews;
        public ArrayList mChangedScrap;
        public AlertDialog.Builder mRecyclerPool;
        public final int mRequestedCacheMax;
        public final List mUnmodifiableAttachedScrap;
        public int mViewCacheMax;

        public Recycler() {
            ArrayList arrayList = new ArrayList();
            this.mAttachedScrap = arrayList;
            this.mChangedScrap = null;
            this.mCachedViews = new ArrayList();
            this.mUnmodifiableAttachedScrap = Collections.unmodifiableList(arrayList);
            this.mRequestedCacheMax = 2;
            this.mViewCacheMax = 2;
        }

        public final void addViewHolderToRecycledViewPool(ViewHolder viewHolder, boolean z) {
            AccessibilityDelegateCompat accessibilityDelegateCompat;
            RecyclerView.clearNestedRecyclerViewIfNotNested(viewHolder);
            View view = viewHolder.itemView;
            RecyclerView recyclerView = RecyclerView.this;
            RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate = recyclerView.mAccessibilityDelegate;
            if (recyclerViewAccessibilityDelegate != null) {
                AccessibilityDelegateCompat itemDelegate = recyclerViewAccessibilityDelegate.getItemDelegate();
                if (itemDelegate instanceof RecyclerViewAccessibilityDelegate.ItemDelegate) {
                    accessibilityDelegateCompat = (AccessibilityDelegateCompat) ((RecyclerViewAccessibilityDelegate.ItemDelegate) itemDelegate).mOriginalItemDelegates.remove(view);
                } else {
                    accessibilityDelegateCompat = null;
                }
                ViewCompat.setAccessibilityDelegate(view, accessibilityDelegateCompat);
            }
            if (z && recyclerView.mState != null) {
                recyclerView.mViewInfoStore.removeViewHolder(viewHolder);
            }
            viewHolder.mOwnerRecyclerView = null;
            AlertDialog.Builder recycledViewPool = getRecycledViewPool();
            recycledViewPool.getClass();
            int i = viewHolder.mItemViewType;
            ArrayList arrayList = recycledViewPool.getScrapDataForType(i).mScrapHeap;
            if (((RecyclerView$RecycledViewPool$ScrapData) ((SparseArray) recycledViewPool.P).get(i)).mMaxScrap <= arrayList.size()) {
                return;
            }
            viewHolder.resetInternal();
            arrayList.add(viewHolder);
        }

        public final int convertPreLayoutPositionToPostLayout(int i) {
            RecyclerView recyclerView = RecyclerView.this;
            if (i >= 0 && i < recyclerView.mState.getItemCount()) {
                if (!recyclerView.mState.mInPreLayout) {
                    return i;
                }
                return recyclerView.mAdapterHelper.findPositionOffset(i, 0);
            }
            throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + recyclerView.mState.getItemCount() + recyclerView.exceptionLabel());
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, androidx.appcompat.app.AlertDialog$Builder] */
        public final AlertDialog.Builder getRecycledViewPool() {
            if (this.mRecyclerPool == null) {
                ?? obj = new Object();
                obj.P = new SparseArray();
                obj.mTheme = 0;
                this.mRecyclerPool = obj;
            }
            return this.mRecyclerPool;
        }

        public final void recycleAndClearCachedViews() {
            ArrayList arrayList = this.mCachedViews;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                recycleCachedViewAt(size);
            }
            arrayList.clear();
            int[] iArr = RecyclerView.NESTED_SCROLLING_ATTRS;
            CircularArray circularArray = RecyclerView.this.mPrefetchRegistry;
            int[] iArr2 = (int[]) circularArray.elements;
            if (iArr2 != null) {
                Arrays.fill(iArr2, -1);
            }
            circularArray.capacityBitmask = 0;
        }

        public final void recycleCachedViewAt(int i) {
            ArrayList arrayList = this.mCachedViews;
            addViewHolderToRecycledViewPool((ViewHolder) arrayList.get(i), true);
            arrayList.remove(i);
        }

        public final void recycleView(View view) {
            RecyclerView recyclerView = RecyclerView.this;
            DefaultItemAnimator defaultItemAnimator = recyclerView.mItemAnimator;
            ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt.isTmpDetached()) {
                recyclerView.removeDetachedView(view, false);
            }
            if (childViewHolderInt.isScrap()) {
                childViewHolderInt.mScrapContainer.unscrapView(childViewHolderInt);
            } else if (childViewHolderInt.wasReturnedFromScrap()) {
                childViewHolderInt.mFlags &= -33;
            }
            recycleViewHolderInternal(childViewHolderInt);
            if (defaultItemAnimator != null && !childViewHolderInt.isRecyclable()) {
                defaultItemAnimator.endAnimation(childViewHolderInt);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:45:0x0095, code lost:
        
            r6 = r6 - 1;
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x00ab  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void recycleViewHolderInternal(ViewHolder viewHolder) {
            boolean z;
            boolean z2;
            RecyclerView recyclerView = RecyclerView.this;
            CircularArray circularArray = recyclerView.mPrefetchRegistry;
            boolean isScrap = viewHolder.isScrap();
            View view = viewHolder.itemView;
            boolean z3 = false;
            boolean z4 = true;
            if (!isScrap && view.getParent() == null) {
                if (!viewHolder.isTmpDetached()) {
                    if (!viewHolder.shouldIgnore()) {
                        if ((viewHolder.mFlags & 16) == 0) {
                            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                            if (ViewCompat.Api16Impl.hasTransientState(view)) {
                                z = true;
                                if (!viewHolder.isRecyclable()) {
                                    if (this.mViewCacheMax > 0 && (viewHolder.mFlags & 526) == 0) {
                                        ArrayList arrayList = this.mCachedViews;
                                        int size = arrayList.size();
                                        if (size >= this.mViewCacheMax && size > 0) {
                                            recycleCachedViewAt(0);
                                            size--;
                                        }
                                        int[] iArr = RecyclerView.NESTED_SCROLLING_ATTRS;
                                        if (size > 0) {
                                            int i = viewHolder.mPosition;
                                            if (((int[]) circularArray.elements) != null) {
                                                int i2 = circularArray.capacityBitmask * 2;
                                                for (int i3 = 0; i3 < i2; i3 += 2) {
                                                    if (((int[]) circularArray.elements)[i3] == i) {
                                                        break;
                                                    }
                                                }
                                            }
                                            int i4 = size - 1;
                                            loop1: while (i4 >= 0) {
                                                int i5 = ((ViewHolder) arrayList.get(i4)).mPosition;
                                                if (((int[]) circularArray.elements) == null) {
                                                    break;
                                                }
                                                int i6 = circularArray.capacityBitmask * 2;
                                                for (int i7 = 0; i7 < i6; i7 += 2) {
                                                    if (((int[]) circularArray.elements)[i7] == i5) {
                                                        break;
                                                    }
                                                }
                                                break loop1;
                                            }
                                            size = i4 + 1;
                                        }
                                        arrayList.add(size, viewHolder);
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (!z2) {
                                        addViewHolderToRecycledViewPool(viewHolder, true);
                                    } else {
                                        z4 = false;
                                    }
                                    z3 = z2;
                                } else {
                                    z4 = false;
                                }
                                recyclerView.mViewInfoStore.removeViewHolder(viewHolder);
                                if (z3 && !z4 && z) {
                                    viewHolder.mOwnerRecyclerView = null;
                                    return;
                                }
                                return;
                            }
                        }
                        z = false;
                        if (!viewHolder.isRecyclable()) {
                        }
                        recyclerView.mViewInfoStore.removeViewHolder(viewHolder);
                        if (z3) {
                            return;
                        } else {
                            return;
                        }
                    }
                    throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + recyclerView.exceptionLabel());
                }
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + viewHolder + recyclerView.exceptionLabel());
            }
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(viewHolder.isScrap());
            sb.append(" isAttached:");
            if (view.getParent() != null) {
                z3 = true;
            }
            sb.append(z3);
            sb.append(recyclerView.exceptionLabel());
            throw new IllegalArgumentException(sb.toString());
        }

        public final void scrapView(View view) {
            DefaultItemAnimator defaultItemAnimator;
            ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            int i = childViewHolderInt.mFlags & 12;
            RecyclerView recyclerView = RecyclerView.this;
            if (i == 0 && childViewHolderInt.isUpdated() && (defaultItemAnimator = recyclerView.mItemAnimator) != null && childViewHolderInt.getUnmodifiedPayloads().isEmpty() && defaultItemAnimator.mSupportsChangeAnimations && !childViewHolderInt.isInvalid()) {
                if (this.mChangedScrap == null) {
                    this.mChangedScrap = new ArrayList();
                }
                childViewHolderInt.mScrapContainer = this;
                childViewHolderInt.mInChangeScrap = true;
                this.mChangedScrap.add(childViewHolderInt);
                return;
            }
            if (childViewHolderInt.isInvalid() && !childViewHolderInt.isRemoved() && !recyclerView.mAdapter.mTitleOptionalHint) {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + recyclerView.exceptionLabel());
            }
            childViewHolderInt.mScrapContainer = this;
            childViewHolderInt.mInChangeScrap = false;
            this.mAttachedScrap.add(childViewHolderInt);
        }

        /* JADX WARN: Code restructure failed: missing block: B:173:0x044a, code lost:
        
            if (r10.isInvalid() == false) goto L595;
         */
        /* JADX WARN: Removed duplicated region for block: B:141:0x03ff  */
        /* JADX WARN: Removed duplicated region for block: B:143:0x0405  */
        /* JADX WARN: Removed duplicated region for block: B:146:0x0402  */
        /* JADX WARN: Removed duplicated region for block: B:155:0x053c  */
        /* JADX WARN: Removed duplicated region for block: B:158:0x055d A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:162:0x0546  */
        /* JADX WARN: Removed duplicated region for block: B:168:0x0438  */
        /* JADX WARN: Removed duplicated region for block: B:177:0x0466  */
        /* JADX WARN: Removed duplicated region for block: B:184:0x0488  */
        /* JADX WARN: Removed duplicated region for block: B:187:0x04a7  */
        /* JADX WARN: Removed duplicated region for block: B:190:0x04b8  */
        /* JADX WARN: Removed duplicated region for block: B:193:0x04d5  */
        /* JADX WARN: Removed duplicated region for block: B:200:0x04ed  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x007e  */
        /* JADX WARN: Removed duplicated region for block: B:220:0x0533  */
        /* JADX WARN: Removed duplicated region for block: B:222:0x052e  */
        /* JADX WARN: Removed duplicated region for block: B:311:0x0080  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final ViewHolder tryGetViewHolderForPositionByDeadline(int i, long j) {
            boolean z;
            ViewHolder viewHolder;
            boolean z2;
            long j2;
            int i2;
            AccessibilityDelegateCompat accessibilityDelegateCompat;
            View view;
            boolean z3;
            ActionMode actionMode;
            ArrayList arrayList;
            ViewGroup.LayoutParams layoutParams;
            long j3;
            AccessibilityManager accessibilityManager;
            boolean z4;
            boolean z5;
            boolean z6;
            AccessibilityDelegateCompat accessibilityDelegateCompat2;
            boolean z7;
            ViewGroup.LayoutParams layoutParams2;
            LayoutParams layoutParams3;
            int i3;
            boolean z8;
            boolean z9;
            ViewHolder viewHolder2;
            ArrayList arrayList2;
            View view2;
            int countOnesBefore;
            boolean z10;
            int size;
            int findPositionOffset;
            RecyclerView recyclerView = RecyclerView.this;
            State state = recyclerView.mState;
            if (i >= 0 && i < state.getItemCount()) {
                if (state.mInPreLayout) {
                    ArrayList arrayList3 = this.mChangedScrap;
                    if (arrayList3 != null && (size = arrayList3.size()) != 0) {
                        int i4 = 0;
                        while (true) {
                            if (i4 < size) {
                                viewHolder = (ViewHolder) this.mChangedScrap.get(i4);
                                if (!viewHolder.wasReturnedFromScrap() && viewHolder.getLayoutPosition() == i) {
                                    viewHolder.addFlags(32);
                                    break;
                                }
                                i4++;
                            } else if (recyclerView.mAdapter.mTitleOptionalHint && (findPositionOffset = recyclerView.mAdapterHelper.findPositionOffset(i, 0)) > 0 && findPositionOffset < recyclerView.mAdapter.getItemCount()) {
                                long itemId = recyclerView.mAdapter.getItemId(findPositionOffset);
                                for (int i5 = 0; i5 < size; i5++) {
                                    ViewHolder viewHolder3 = (ViewHolder) this.mChangedScrap.get(i5);
                                    if (!viewHolder3.wasReturnedFromScrap() && viewHolder3.mItemId == itemId) {
                                        viewHolder3.addFlags(32);
                                        viewHolder = viewHolder3;
                                        break;
                                    }
                                }
                            }
                        }
                        if (viewHolder == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    viewHolder = null;
                    if (viewHolder == null) {
                    }
                } else {
                    z = false;
                    viewHolder = null;
                }
                ArrayList arrayList4 = this.mAttachedScrap;
                ArrayList arrayList5 = this.mCachedViews;
                if (viewHolder == null) {
                    int size2 = arrayList4.size();
                    for (int i6 = 0; i6 < size2; i6++) {
                        ViewHolder viewHolder4 = (ViewHolder) arrayList4.get(i6);
                        if (!viewHolder4.wasReturnedFromScrap() && viewHolder4.getLayoutPosition() == i && !viewHolder4.isInvalid() && (state.mInPreLayout || !viewHolder4.isRemoved())) {
                            viewHolder4.addFlags(32);
                            viewHolder = viewHolder4;
                            z2 = true;
                            break;
                        }
                    }
                    ArrayList arrayList6 = (ArrayList) recyclerView.mChildHelper.mProviderToLifecycleContainers;
                    int size3 = arrayList6.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size3) {
                            view2 = (View) arrayList6.get(i7);
                            ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(view2);
                            z2 = true;
                            if (childViewHolderInt.getLayoutPosition() == i && !childViewHolderInt.isInvalid() && !childViewHolderInt.isRemoved()) {
                                break;
                            }
                            i7++;
                        } else {
                            z2 = true;
                            view2 = null;
                            break;
                        }
                    }
                    if (view2 != null) {
                        ViewHolder childViewHolderInt2 = RecyclerView.getChildViewHolderInt(view2);
                        MenuHostHelper menuHostHelper = recyclerView.mChildHelper;
                        ChildHelper$Bucket childHelper$Bucket = (ChildHelper$Bucket) menuHostHelper.mMenuProviders;
                        int indexOfChild = RecyclerView.this.indexOfChild(view2);
                        if (indexOfChild >= 0) {
                            if (childHelper$Bucket.get(indexOfChild)) {
                                childHelper$Bucket.clear(indexOfChild);
                                menuHostHelper.unhideViewInternal(view2);
                                MenuHostHelper menuHostHelper2 = recyclerView.mChildHelper;
                                ChildHelper$Bucket childHelper$Bucket2 = (ChildHelper$Bucket) menuHostHelper2.mMenuProviders;
                                int indexOfChild2 = RecyclerView.this.indexOfChild(view2);
                                if (indexOfChild2 == -1 || childHelper$Bucket2.get(indexOfChild2)) {
                                    countOnesBefore = -1;
                                } else {
                                    countOnesBefore = indexOfChild2 - childHelper$Bucket2.countOnesBefore(indexOfChild2);
                                }
                                if (countOnesBefore != -1) {
                                    recyclerView.mChildHelper.detachViewFromParent(countOnesBefore);
                                    scrapView(view2);
                                    childViewHolderInt2.addFlags(8224);
                                    viewHolder = childViewHolderInt2;
                                } else {
                                    throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + childViewHolderInt2 + recyclerView.exceptionLabel());
                                }
                            } else {
                                throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                            }
                        } else {
                            throw new IllegalArgumentException("view is not a child, cannot hide " + view2);
                        }
                    } else {
                        int size4 = arrayList5.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size4) {
                                ViewHolder viewHolder5 = (ViewHolder) arrayList5.get(i8);
                                if (!viewHolder5.isInvalid() && viewHolder5.getLayoutPosition() == i && !viewHolder5.isAttachedToTransitionOverlay()) {
                                    arrayList5.remove(i8);
                                    viewHolder = viewHolder5;
                                    break;
                                }
                                i8++;
                            } else {
                                viewHolder = null;
                                break;
                            }
                        }
                    }
                    if (viewHolder != null) {
                        if (viewHolder.isRemoved()) {
                            z10 = state.mInPreLayout;
                        } else {
                            int i9 = viewHolder.mPosition;
                            if (i9 >= 0 && i9 < recyclerView.mAdapter.getItemCount()) {
                                if (state.mInPreLayout || recyclerView.mAdapter.getItemViewType(viewHolder.mPosition) == viewHolder.mItemViewType) {
                                    ActionMode actionMode2 = recyclerView.mAdapter;
                                    if (!actionMode2.mTitleOptionalHint || viewHolder.mItemId == actionMode2.getItemId(viewHolder.mPosition)) {
                                        z10 = z2;
                                    }
                                }
                                z10 = false;
                            } else {
                                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + viewHolder + recyclerView.exceptionLabel());
                            }
                        }
                        if (!z10) {
                            viewHolder.addFlags(4);
                            if (viewHolder.isScrap()) {
                                recyclerView.removeDetachedView(viewHolder.itemView, false);
                                viewHolder.mScrapContainer.unscrapView(viewHolder);
                            } else if (viewHolder.wasReturnedFromScrap()) {
                                viewHolder.mFlags &= -33;
                            }
                            recycleViewHolderInternal(viewHolder);
                            viewHolder = null;
                        } else {
                            z = z2;
                        }
                    }
                } else {
                    z2 = true;
                }
                if (viewHolder == null) {
                    int findPositionOffset2 = recyclerView.mAdapterHelper.findPositionOffset(i, 0);
                    if (findPositionOffset2 >= 0 && findPositionOffset2 < recyclerView.mAdapter.getItemCount()) {
                        int itemViewType = recyclerView.mAdapter.getItemViewType(findPositionOffset2);
                        j2 = 4;
                        ActionMode actionMode3 = recyclerView.mAdapter;
                        if (actionMode3.mTitleOptionalHint) {
                            long itemId2 = actionMode3.getItemId(findPositionOffset2);
                            int size5 = arrayList4.size() - 1;
                            while (true) {
                                if (size5 >= 0) {
                                    i2 = 2;
                                    ViewHolder viewHolder6 = (ViewHolder) arrayList4.get(size5);
                                    ArrayList arrayList7 = arrayList4;
                                    long j4 = viewHolder6.mItemId;
                                    View view3 = viewHolder6.itemView;
                                    if (j4 == itemId2 && !viewHolder6.wasReturnedFromScrap()) {
                                        if (itemViewType == viewHolder6.mItemViewType) {
                                            viewHolder6.addFlags(32);
                                            if (viewHolder6.isRemoved() && !state.mInPreLayout) {
                                                viewHolder6.mFlags = (viewHolder6.mFlags & (-15)) | 2;
                                            }
                                            viewHolder = viewHolder6;
                                        } else {
                                            arrayList2 = arrayList7;
                                            arrayList2.remove(size5);
                                            recyclerView.removeDetachedView(view3, false);
                                            ViewHolder childViewHolderInt3 = RecyclerView.getChildViewHolderInt(view3);
                                            childViewHolderInt3.mScrapContainer = null;
                                            childViewHolderInt3.mInChangeScrap = false;
                                            childViewHolderInt3.mFlags &= -33;
                                            recycleViewHolderInternal(childViewHolderInt3);
                                        }
                                    } else {
                                        arrayList2 = arrayList7;
                                    }
                                    size5--;
                                    arrayList4 = arrayList2;
                                } else {
                                    i2 = 2;
                                    int size6 = arrayList5.size() - 1;
                                    while (true) {
                                        if (size6 < 0) {
                                            break;
                                        }
                                        ViewHolder viewHolder7 = (ViewHolder) arrayList5.get(size6);
                                        if (viewHolder7.mItemId != itemId2 || viewHolder7.isAttachedToTransitionOverlay()) {
                                            size6--;
                                        } else if (itemViewType == viewHolder7.mItemViewType) {
                                            arrayList5.remove(size6);
                                            viewHolder = viewHolder7;
                                        } else {
                                            recycleCachedViewAt(size6);
                                        }
                                    }
                                    viewHolder = null;
                                }
                            }
                            if (viewHolder != null) {
                                viewHolder.mPosition = findPositionOffset2;
                                z = z2;
                            }
                        } else {
                            i2 = 2;
                        }
                        if (viewHolder == null) {
                            RecyclerView$RecycledViewPool$ScrapData recyclerView$RecycledViewPool$ScrapData = (RecyclerView$RecycledViewPool$ScrapData) ((SparseArray) getRecycledViewPool().P).get(itemViewType);
                            if (recyclerView$RecycledViewPool$ScrapData != null) {
                                ArrayList arrayList8 = recyclerView$RecycledViewPool$ScrapData.mScrapHeap;
                                if (!arrayList8.isEmpty()) {
                                    for (int size7 = arrayList8.size() - 1; size7 >= 0; size7--) {
                                        if (!((ViewHolder) arrayList8.get(size7)).isAttachedToTransitionOverlay()) {
                                            viewHolder2 = (ViewHolder) arrayList8.remove(size7);
                                            break;
                                        }
                                    }
                                }
                            }
                            viewHolder2 = null;
                            if (viewHolder2 != null) {
                                viewHolder2.resetInternal();
                                int[] iArr = RecyclerView.NESTED_SCROLLING_ATTRS;
                            }
                            viewHolder = viewHolder2;
                        }
                        if (viewHolder == null) {
                            long nanoTime = System.nanoTime();
                            if (j != Long.MAX_VALUE) {
                                long j5 = this.mRecyclerPool.getScrapDataForType(itemViewType).mCreateRunningAverageNs;
                                if (j5 != 0 && j5 + nanoTime >= j) {
                                    z9 = false;
                                } else {
                                    z9 = z2;
                                }
                                if (!z9) {
                                    return null;
                                }
                            }
                            accessibilityDelegateCompat = null;
                            ActionMode actionMode4 = recyclerView.mAdapter;
                            actionMode4.getClass();
                            try {
                                int i10 = TraceCompat.$r8$clinit;
                                TraceCompat.Api18Impl.beginSection("RV CreateView");
                                viewHolder = actionMode4.onCreateViewHolder(recyclerView, itemViewType);
                                View view4 = viewHolder.itemView;
                                if (view4.getParent() == null) {
                                    viewHolder.mItemViewType = itemViewType;
                                    TraceCompat.Api18Impl.endSection();
                                    int[] iArr2 = RecyclerView.NESTED_SCROLLING_ATTRS;
                                    RecyclerView findNestedRecyclerView = RecyclerView.findNestedRecyclerView(view4);
                                    if (findNestedRecyclerView != null) {
                                        viewHolder.mNestedRecyclerView = new WeakReference(findNestedRecyclerView);
                                    }
                                    long nanoTime2 = System.nanoTime() - nanoTime;
                                    RecyclerView$RecycledViewPool$ScrapData scrapDataForType = this.mRecyclerPool.getScrapDataForType(itemViewType);
                                    long j6 = scrapDataForType.mCreateRunningAverageNs;
                                    if (j6 != 0) {
                                        nanoTime2 = (nanoTime2 / 4) + ((j6 / 4) * 3);
                                    }
                                    scrapDataForType.mCreateRunningAverageNs = nanoTime2;
                                    view = viewHolder.itemView;
                                    if (z && !state.mInPreLayout) {
                                        i3 = viewHolder.mFlags;
                                        if ((i3 & 8192) == 0) {
                                            z8 = z2;
                                        } else {
                                            z8 = false;
                                        }
                                        if (z8) {
                                            viewHolder.mFlags = i3 & (-8193);
                                            if (state.mRunSimpleAnimations) {
                                                DefaultItemAnimator.buildAdapterChangeFlagsForAnimations(viewHolder);
                                                DefaultItemAnimator defaultItemAnimator = recyclerView.mItemAnimator;
                                                viewHolder.getUnmodifiedPayloads();
                                                defaultItemAnimator.getClass();
                                                Version.ECB ecb = new Version.ECB(i2);
                                                ecb.setFrom(viewHolder);
                                                recyclerView.recordAnimationInfoIfBouncedHiddenView(viewHolder, ecb);
                                            }
                                        }
                                    }
                                    if (!state.mInPreLayout && viewHolder.isBound()) {
                                        viewHolder.mPreLayoutPosition = i;
                                    } else {
                                        if (viewHolder.isBound()) {
                                            if ((viewHolder.mFlags & 2) != 0) {
                                                z7 = z2;
                                            } else {
                                                z7 = false;
                                            }
                                            if (!z7) {
                                            }
                                        }
                                        z3 = false;
                                        int findPositionOffset3 = recyclerView.mAdapterHelper.findPositionOffset(i, 0);
                                        viewHolder.mOwnerRecyclerView = recyclerView;
                                        int i11 = viewHolder.mItemViewType;
                                        long nanoTime3 = System.nanoTime();
                                        if (j != Long.MAX_VALUE) {
                                            long j7 = this.mRecyclerPool.getScrapDataForType(i11).mBindRunningAverageNs;
                                            if (j7 != 0 && j7 + nanoTime3 >= j) {
                                                z6 = false;
                                                z5 = z2;
                                                layoutParams2 = view.getLayoutParams();
                                                if (layoutParams2 != null) {
                                                    layoutParams3 = (LayoutParams) recyclerView.generateDefaultLayoutParams();
                                                    view.setLayoutParams(layoutParams3);
                                                } else if (!recyclerView.checkLayoutParams(layoutParams2)) {
                                                    layoutParams3 = (LayoutParams) recyclerView.generateLayoutParams(layoutParams2);
                                                    view.setLayoutParams(layoutParams3);
                                                } else {
                                                    layoutParams3 = (LayoutParams) layoutParams2;
                                                }
                                                layoutParams3.mViewHolder = viewHolder;
                                                if (z || !z6) {
                                                    z5 = z3;
                                                }
                                                layoutParams3.mPendingInvalidate = z5;
                                                return viewHolder;
                                            }
                                        }
                                        actionMode = recyclerView.mAdapter;
                                        actionMode.getClass();
                                        viewHolder.mPosition = findPositionOffset3;
                                        if (actionMode.mTitleOptionalHint) {
                                            viewHolder.mItemId = actionMode.getItemId(findPositionOffset3);
                                        }
                                        viewHolder.mFlags = (viewHolder.mFlags & (-520)) | 1;
                                        int i12 = TraceCompat.$r8$clinit;
                                        TraceCompat.Api18Impl.beginSection("RV OnBindView");
                                        viewHolder.getUnmodifiedPayloads();
                                        actionMode.onBindViewHolder(viewHolder, findPositionOffset3);
                                        arrayList = viewHolder.mPayloads;
                                        if (arrayList != null) {
                                            arrayList.clear();
                                        }
                                        viewHolder.mFlags &= -1025;
                                        layoutParams = view.getLayoutParams();
                                        if (layoutParams instanceof LayoutParams) {
                                            ((LayoutParams) layoutParams).mInsetsDirty = z2;
                                        }
                                        TraceCompat.Api18Impl.endSection();
                                        long nanoTime4 = System.nanoTime() - nanoTime3;
                                        RecyclerView$RecycledViewPool$ScrapData scrapDataForType2 = this.mRecyclerPool.getScrapDataForType(viewHolder.mItemViewType);
                                        j3 = scrapDataForType2.mBindRunningAverageNs;
                                        if (j3 != 0) {
                                            nanoTime4 = (nanoTime4 / j2) + ((j3 / j2) * 3);
                                        }
                                        scrapDataForType2.mBindRunningAverageNs = nanoTime4;
                                        accessibilityManager = recyclerView.mAccessibilityManager;
                                        if (accessibilityManager == null && accessibilityManager.isEnabled()) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        if (!z4) {
                                            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                                            z5 = true;
                                            if (ViewCompat.Api16Impl.getImportantForAccessibility(view) == 0) {
                                                ViewCompat.Api16Impl.setImportantForAccessibility(view, 1);
                                            }
                                            RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate = recyclerView.mAccessibilityDelegate;
                                            if (recyclerViewAccessibilityDelegate != null) {
                                                AccessibilityDelegateCompat itemDelegate = recyclerViewAccessibilityDelegate.getItemDelegate();
                                                if (itemDelegate instanceof RecyclerViewAccessibilityDelegate.ItemDelegate) {
                                                    RecyclerViewAccessibilityDelegate.ItemDelegate itemDelegate2 = (RecyclerViewAccessibilityDelegate.ItemDelegate) itemDelegate;
                                                    View.AccessibilityDelegate accessibilityDelegateInternal = ViewCompat.getAccessibilityDelegateInternal(view);
                                                    if (accessibilityDelegateInternal == null) {
                                                        accessibilityDelegateCompat2 = accessibilityDelegateCompat;
                                                    } else if (accessibilityDelegateInternal instanceof AccessibilityDelegateCompat.AccessibilityDelegateAdapter) {
                                                        accessibilityDelegateCompat2 = ((AccessibilityDelegateCompat.AccessibilityDelegateAdapter) accessibilityDelegateInternal).mCompat;
                                                    } else {
                                                        accessibilityDelegateCompat2 = new AccessibilityDelegateCompat(accessibilityDelegateInternal);
                                                    }
                                                    if (accessibilityDelegateCompat2 != null && accessibilityDelegateCompat2 != itemDelegate2) {
                                                        itemDelegate2.mOriginalItemDelegates.put(view, accessibilityDelegateCompat2);
                                                    }
                                                }
                                                ViewCompat.setAccessibilityDelegate(view, itemDelegate);
                                            }
                                        } else {
                                            z5 = true;
                                        }
                                        if (state.mInPreLayout) {
                                            viewHolder.mPreLayoutPosition = i;
                                        }
                                        z6 = z5;
                                        layoutParams2 = view.getLayoutParams();
                                        if (layoutParams2 != null) {
                                        }
                                        layoutParams3.mViewHolder = viewHolder;
                                        if (z) {
                                        }
                                        z5 = z3;
                                        layoutParams3.mPendingInvalidate = z5;
                                        return viewHolder;
                                    }
                                    z5 = z2;
                                    z6 = false;
                                    z3 = false;
                                    layoutParams2 = view.getLayoutParams();
                                    if (layoutParams2 != null) {
                                    }
                                    layoutParams3.mViewHolder = viewHolder;
                                    if (z) {
                                    }
                                    z5 = z3;
                                    layoutParams3.mPendingInvalidate = z5;
                                    return viewHolder;
                                }
                                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                            } catch (Throwable th) {
                                int i13 = TraceCompat.$r8$clinit;
                                TraceCompat.Api18Impl.endSection();
                                throw th;
                            }
                        }
                    } else {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + findPositionOffset2 + ").state:" + state.getItemCount() + recyclerView.exceptionLabel());
                    }
                } else {
                    j2 = 4;
                    i2 = 2;
                }
                accessibilityDelegateCompat = null;
                view = viewHolder.itemView;
                if (z) {
                    i3 = viewHolder.mFlags;
                    if ((i3 & 8192) == 0) {
                    }
                    if (z8) {
                    }
                }
                if (!state.mInPreLayout) {
                }
                if (viewHolder.isBound()) {
                }
                z3 = false;
                int findPositionOffset32 = recyclerView.mAdapterHelper.findPositionOffset(i, 0);
                viewHolder.mOwnerRecyclerView = recyclerView;
                int i112 = viewHolder.mItemViewType;
                long nanoTime32 = System.nanoTime();
                if (j != Long.MAX_VALUE) {
                }
                actionMode = recyclerView.mAdapter;
                actionMode.getClass();
                viewHolder.mPosition = findPositionOffset32;
                if (actionMode.mTitleOptionalHint) {
                }
                viewHolder.mFlags = (viewHolder.mFlags & (-520)) | 1;
                int i122 = TraceCompat.$r8$clinit;
                TraceCompat.Api18Impl.beginSection("RV OnBindView");
                viewHolder.getUnmodifiedPayloads();
                actionMode.onBindViewHolder(viewHolder, findPositionOffset32);
                arrayList = viewHolder.mPayloads;
                if (arrayList != null) {
                }
                viewHolder.mFlags &= -1025;
                layoutParams = view.getLayoutParams();
                if (layoutParams instanceof LayoutParams) {
                }
                TraceCompat.Api18Impl.endSection();
                long nanoTime42 = System.nanoTime() - nanoTime32;
                RecyclerView$RecycledViewPool$ScrapData scrapDataForType22 = this.mRecyclerPool.getScrapDataForType(viewHolder.mItemViewType);
                j3 = scrapDataForType22.mBindRunningAverageNs;
                if (j3 != 0) {
                }
                scrapDataForType22.mBindRunningAverageNs = nanoTime42;
                accessibilityManager = recyclerView.mAccessibilityManager;
                if (accessibilityManager == null) {
                }
                z4 = false;
                if (!z4) {
                }
                if (state.mInPreLayout) {
                }
                z6 = z5;
                layoutParams2 = view.getLayoutParams();
                if (layoutParams2 != null) {
                }
                layoutParams3.mViewHolder = viewHolder;
                if (z) {
                }
                z5 = z3;
                layoutParams3.mPendingInvalidate = z5;
                return viewHolder;
            }
            throw new IndexOutOfBoundsException("Invalid item position " + i + "(" + i + "). Item count:" + state.getItemCount() + recyclerView.exceptionLabel());
        }

        public final void unscrapView(ViewHolder viewHolder) {
            if (viewHolder.mInChangeScrap) {
                this.mChangedScrap.remove(viewHolder);
            } else {
                this.mAttachedScrap.remove(viewHolder);
            }
            viewHolder.mScrapContainer = null;
            viewHolder.mInChangeScrap = false;
            viewHolder.mFlags &= -33;
        }

        public final void updateViewCacheSize() {
            int i;
            LayoutManager layoutManager = RecyclerView.this.mLayout;
            if (layoutManager != null) {
                i = layoutManager.mPrefetchMaxCountObserved;
            } else {
                i = 0;
            }
            this.mViewCacheMax = this.mRequestedCacheMax + i;
            ArrayList arrayList = this.mCachedViews;
            for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.mViewCacheMax; size--) {
                recycleCachedViewAt(size);
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class RecyclerViewDataObserver {
        public RecyclerViewDataObserver() {
        }

        public final void triggerUpdateProcessor() {
            int[] iArr = RecyclerView.NESTED_SCROLLING_ATTRS;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.mHasFixedSize && recyclerView.mIsAttached) {
                AnonymousClass1 anonymousClass1 = recyclerView.mUpdateChildViewsRunnable;
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                ViewCompat.Api16Impl.postOnAnimation(recyclerView, anonymousClass1);
            } else {
                recyclerView.mAdapterUpdateDuringMeasure = true;
                recyclerView.requestLayout();
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR = new AbsSavedState.AnonymousClass2(4);
        public Parcelable mLayoutState;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.mLayoutState = parcel.readParcelable(classLoader == null ? LayoutManager.class.getClassLoader() : classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.mLayoutState, 0);
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class State {
        public int mDeletedInvisibleItemCountSincePreviousLayout;
        public long mFocusedItemId;
        public int mFocusedItemPosition;
        public int mFocusedSubChildId;
        public boolean mInPreLayout;
        public boolean mIsMeasuring;
        public int mItemCount;
        public int mLayoutStep;
        public int mPreviousLayoutItemCount;
        public boolean mRunPredictiveAnimations;
        public boolean mRunSimpleAnimations;
        public boolean mStructureChanged;
        public int mTargetPosition;
        public boolean mTrackOldChangeHolders;

        public final void assertLayoutStep(int i) {
            if ((this.mLayoutStep & i) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.mLayoutStep));
        }

        public final int getItemCount() {
            if (this.mInPreLayout) {
                return this.mPreviousLayoutItemCount - this.mDeletedInvisibleItemCountSincePreviousLayout;
            }
            return this.mItemCount;
        }

        public final String toString() {
            return "State{mTargetPosition=" + this.mTargetPosition + ", mData=null, mItemCount=" + this.mItemCount + ", mIsMeasuring=" + this.mIsMeasuring + ", mPreviousLayoutItemCount=" + this.mPreviousLayoutItemCount + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.mDeletedInvisibleItemCountSincePreviousLayout + ", mStructureChanged=" + this.mStructureChanged + ", mInPreLayout=" + this.mInPreLayout + ", mRunSimpleAnimations=" + this.mRunSimpleAnimations + ", mRunPredictiveAnimations=" + this.mRunPredictiveAnimations + '}';
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class ViewFlinger implements Runnable {
        public boolean mEatRunOnAnimationRequest;
        public Interpolator mInterpolator;
        public int mLastFlingX;
        public int mLastFlingY;
        public OverScroller mOverScroller;
        public boolean mReSchedulePostAnimationCallback;

        public ViewFlinger() {
            ViewDragHelper.AnonymousClass1 anonymousClass1 = RecyclerView.sQuinticInterpolator;
            this.mInterpolator = anonymousClass1;
            this.mEatRunOnAnimationRequest = false;
            this.mReSchedulePostAnimationCallback = false;
            this.mOverScroller = new OverScroller(RecyclerView.this.getContext(), anonymousClass1);
        }

        public final void postOnAnimation() {
            if (this.mEatRunOnAnimationRequest) {
                this.mReSchedulePostAnimationCallback = true;
                return;
            }
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            ViewCompat.Api16Impl.postOnAnimation(recyclerView, this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i;
            int i2;
            boolean z;
            boolean z2;
            boolean z3;
            int i3;
            RecyclerView recyclerView = RecyclerView.this;
            int[] iArr = recyclerView.mReusableIntPair;
            if (recyclerView.mLayout == null) {
                recyclerView.removeCallbacks(this);
                this.mOverScroller.abortAnimation();
                return;
            }
            this.mReSchedulePostAnimationCallback = false;
            this.mEatRunOnAnimationRequest = true;
            recyclerView.consumePendingUpdateOperations();
            OverScroller overScroller = this.mOverScroller;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i4 = currX - this.mLastFlingX;
                int i5 = currY - this.mLastFlingY;
                this.mLastFlingX = currX;
                this.mLastFlingY = currY;
                int[] iArr2 = recyclerView.mReusableIntPair;
                iArr2[0] = 0;
                iArr2[1] = 0;
                if (recyclerView.getScrollingChildHelper().dispatchNestedPreScroll(i4, i5, 1, iArr2, null)) {
                    i4 -= iArr[0];
                    i5 -= iArr[1];
                }
                if (recyclerView.getOverScrollMode() != 2) {
                    recyclerView.considerReleasingGlowsOnScroll(i4, i5);
                }
                if (recyclerView.mAdapter != null) {
                    iArr[0] = 0;
                    iArr[1] = 0;
                    recyclerView.scrollStep(i4, i5, iArr);
                    int i6 = iArr[0];
                    int i7 = iArr[1];
                    i4 -= i6;
                    i5 -= i7;
                    LinearSmoothScroller linearSmoothScroller = recyclerView.mLayout.mSmoothScroller;
                    if (linearSmoothScroller != null && !linearSmoothScroller.mPendingInitialRun && linearSmoothScroller.mRunning) {
                        int itemCount = recyclerView.mState.getItemCount();
                        if (itemCount == 0) {
                            linearSmoothScroller.stop();
                        } else if (linearSmoothScroller.mTargetPosition >= itemCount) {
                            linearSmoothScroller.mTargetPosition = itemCount - 1;
                            linearSmoothScroller.onAnimation(i6, i7);
                        } else {
                            linearSmoothScroller.onAnimation(i6, i7);
                        }
                    }
                    i = i6;
                    i2 = i7;
                } else {
                    i = 0;
                    i2 = 0;
                }
                int i8 = i4;
                int i9 = i5;
                if (!recyclerView.mItemDecorations.isEmpty()) {
                    recyclerView.invalidate();
                }
                int[] iArr3 = recyclerView.mReusableIntPair;
                iArr3[0] = 0;
                iArr3[1] = 0;
                recyclerView.getScrollingChildHelper().dispatchNestedScrollInternal(i, i2, i8, i9, null, 1, iArr3);
                int i10 = i8 - iArr[0];
                int i11 = i9 - iArr[1];
                if (i != 0 || i2 != 0) {
                    recyclerView.dispatchOnScrolled(i, i2);
                }
                if (!recyclerView.awakenScrollBars()) {
                    recyclerView.invalidate();
                }
                if (overScroller.getCurrX() == overScroller.getFinalX()) {
                    z = true;
                } else {
                    z = false;
                }
                if (overScroller.getCurrY() == overScroller.getFinalY()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!overScroller.isFinished() && ((!z && i10 == 0) || (!z2 && i11 == 0))) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                LinearSmoothScroller linearSmoothScroller2 = recyclerView.mLayout.mSmoothScroller;
                if ((linearSmoothScroller2 == null || !linearSmoothScroller2.mPendingInitialRun) && z3) {
                    if (recyclerView.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i10 < 0) {
                            i3 = -currVelocity;
                        } else if (i10 > 0) {
                            i3 = currVelocity;
                        } else {
                            i3 = 0;
                        }
                        if (i11 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i11 <= 0) {
                            currVelocity = 0;
                        }
                        if (i3 < 0) {
                            recyclerView.ensureLeftGlow();
                            if (recyclerView.mLeftGlow.isFinished()) {
                                recyclerView.mLeftGlow.onAbsorb(-i3);
                            }
                        } else if (i3 > 0) {
                            recyclerView.ensureRightGlow();
                            if (recyclerView.mRightGlow.isFinished()) {
                                recyclerView.mRightGlow.onAbsorb(i3);
                            }
                        }
                        if (currVelocity < 0) {
                            recyclerView.ensureTopGlow();
                            if (recyclerView.mTopGlow.isFinished()) {
                                recyclerView.mTopGlow.onAbsorb(-currVelocity);
                            }
                        } else if (currVelocity > 0) {
                            recyclerView.ensureBottomGlow();
                            if (recyclerView.mBottomGlow.isFinished()) {
                                recyclerView.mBottomGlow.onAbsorb(currVelocity);
                            }
                        }
                        if (i3 != 0 || currVelocity != 0) {
                            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                            ViewCompat.Api16Impl.postInvalidateOnAnimation(recyclerView);
                        }
                    }
                    CircularArray circularArray = recyclerView.mPrefetchRegistry;
                    int[] iArr4 = (int[]) circularArray.elements;
                    if (iArr4 != null) {
                        Arrays.fill(iArr4, -1);
                    }
                    circularArray.capacityBitmask = 0;
                } else {
                    postOnAnimation();
                    GapWorker gapWorker = recyclerView.mGapWorker;
                    if (gapWorker != null) {
                        gapWorker.postFromTraversal(recyclerView, i, i2);
                    }
                }
            }
            LinearSmoothScroller linearSmoothScroller3 = recyclerView.mLayout.mSmoothScroller;
            if (linearSmoothScroller3 != null && linearSmoothScroller3.mPendingInitialRun) {
                linearSmoothScroller3.onAnimation(0, 0);
            }
            this.mEatRunOnAnimationRequest = false;
            if (this.mReSchedulePostAnimationCallback) {
                recyclerView.removeCallbacks(this);
                WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                ViewCompat.Api16Impl.postOnAnimation(recyclerView, this);
            } else {
                recyclerView.setScrollState(0);
                recyclerView.getScrollingChildHelper().stopNestedScroll(1);
            }
        }

        public final void smoothScrollBy(int i, int i2, int i3, Interpolator interpolator) {
            boolean z;
            int height;
            int i4;
            RecyclerView recyclerView = RecyclerView.this;
            if (i3 == Integer.MIN_VALUE) {
                int abs = Math.abs(i);
                int abs2 = Math.abs(i2);
                if (abs > abs2) {
                    z = true;
                } else {
                    z = false;
                }
                int sqrt = (int) Math.sqrt(0);
                int sqrt2 = (int) Math.sqrt((i2 * i2) + (i * i));
                if (z) {
                    height = recyclerView.getWidth();
                } else {
                    height = recyclerView.getHeight();
                }
                int i5 = height / 2;
                float f = height;
                float f2 = i5;
                float sin = (((float) Math.sin((Math.min(1.0f, (sqrt2 * 1.0f) / f) - 0.5f) * 0.47123894f)) * f2) + f2;
                if (sqrt > 0) {
                    i4 = Math.round(Math.abs(sin / sqrt) * 1000.0f) * 4;
                } else {
                    if (!z) {
                        abs = abs2;
                    }
                    i4 = (int) (((abs / f) + 1.0f) * 300.0f);
                }
                i3 = Math.min(i4, 2000);
            }
            int i6 = i3;
            if (interpolator == null) {
                interpolator = RecyclerView.sQuinticInterpolator;
            }
            if (this.mInterpolator != interpolator) {
                this.mInterpolator = interpolator;
                this.mOverScroller = new OverScroller(recyclerView.getContext(), interpolator);
            }
            this.mLastFlingY = 0;
            this.mLastFlingX = 0;
            recyclerView.setScrollState(2);
            this.mOverScroller.startScroll(0, 0, i, i2, i6);
            postOnAnimation();
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class ViewHolder {
        public static final List FULLUPDATE_PAYLOADS = Collections.EMPTY_LIST;
        public final View itemView;
        public int mFlags;
        public WeakReference mNestedRecyclerView;
        public RecyclerView mOwnerRecyclerView;
        public int mPosition = -1;
        public int mOldPosition = -1;
        public long mItemId = -1;
        public int mItemViewType = -1;
        public int mPreLayoutPosition = -1;
        public ViewHolder mShadowedHolder = null;
        public ViewHolder mShadowingHolder = null;
        public ArrayList mPayloads = null;
        public List mUnmodifiedPayloads = null;
        public int mIsRecyclableCount = 0;
        public Recycler mScrapContainer = null;
        public boolean mInChangeScrap = false;
        public int mWasImportantForAccessibilityBeforeHidden = 0;
        public int mPendingAccessibilityState = -1;

        public ViewHolder(View view) {
            if (view != null) {
                this.itemView = view;
                return;
            }
            throw new IllegalArgumentException("itemView may not be null");
        }

        public final void addFlags(int i) {
            this.mFlags = i | this.mFlags;
        }

        public final int getLayoutPosition() {
            int i = this.mPreLayoutPosition;
            if (i == -1) {
                return this.mPosition;
            }
            return i;
        }

        public final List getUnmodifiedPayloads() {
            ArrayList arrayList;
            if ((this.mFlags & 1024) == 0 && (arrayList = this.mPayloads) != null && arrayList.size() != 0) {
                return this.mUnmodifiedPayloads;
            }
            return FULLUPDATE_PAYLOADS;
        }

        public final boolean isAttachedToTransitionOverlay() {
            View view = this.itemView;
            if (view.getParent() != null && view.getParent() != this.mOwnerRecyclerView) {
                return true;
            }
            return false;
        }

        public final boolean isBound() {
            if ((this.mFlags & 1) != 0) {
                return true;
            }
            return false;
        }

        public final boolean isInvalid() {
            if ((this.mFlags & 4) != 0) {
                return true;
            }
            return false;
        }

        public final boolean isRecyclable() {
            if ((this.mFlags & 16) == 0) {
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                if (!ViewCompat.Api16Impl.hasTransientState(this.itemView)) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public final boolean isRemoved() {
            if ((this.mFlags & 8) != 0) {
                return true;
            }
            return false;
        }

        public final boolean isScrap() {
            if (this.mScrapContainer != null) {
                return true;
            }
            return false;
        }

        public final boolean isTmpDetached() {
            if ((this.mFlags & 256) != 0) {
                return true;
            }
            return false;
        }

        public final boolean isUpdated() {
            if ((this.mFlags & 2) != 0) {
                return true;
            }
            return false;
        }

        public final void offsetPosition(int i, boolean z) {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
            if (this.mPreLayoutPosition == -1) {
                this.mPreLayoutPosition = this.mPosition;
            }
            if (z) {
                this.mPreLayoutPosition += i;
            }
            this.mPosition += i;
            View view = this.itemView;
            if (view.getLayoutParams() != null) {
                ((LayoutParams) view.getLayoutParams()).mInsetsDirty = true;
            }
        }

        public final void resetInternal() {
            this.mFlags = 0;
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1L;
            this.mPreLayoutPosition = -1;
            this.mIsRecyclableCount = 0;
            this.mShadowedHolder = null;
            this.mShadowingHolder = null;
            ArrayList arrayList = this.mPayloads;
            if (arrayList != null) {
                arrayList.clear();
            }
            this.mFlags &= -1025;
            this.mWasImportantForAccessibilityBeforeHidden = 0;
            this.mPendingAccessibilityState = -1;
            RecyclerView.clearNestedRecyclerViewIfNotNested(this);
        }

        public final void setIsRecyclable(boolean z) {
            int i;
            int i2 = this.mIsRecyclableCount;
            if (z) {
                i = i2 - 1;
            } else {
                i = i2 + 1;
            }
            this.mIsRecyclableCount = i;
            if (i < 0) {
                this.mIsRecyclableCount = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z && i == 1) {
                this.mFlags |= 16;
            } else if (z && i == 0) {
                this.mFlags &= -17;
            }
        }

        public final boolean shouldIgnore() {
            if ((this.mFlags & 128) != 0) {
                return true;
            }
            return false;
        }

        public final String toString() {
            String simpleName;
            String str;
            if (getClass().isAnonymousClass()) {
                simpleName = "ViewHolder";
            } else {
                simpleName = getClass().getSimpleName();
            }
            StringBuilder sb = new StringBuilder(simpleName + "{" + Integer.toHexString(hashCode()) + " position=" + this.mPosition + " id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
            if (isScrap()) {
                sb.append(" scrap ");
                if (this.mInChangeScrap) {
                    str = "[changeScrap]";
                } else {
                    str = "[attachedScrap]";
                }
                sb.append(str);
            }
            if (isInvalid()) {
                sb.append(" invalid");
            }
            if (!isBound()) {
                sb.append(" unbound");
            }
            if ((this.mFlags & 2) != 0) {
                sb.append(" update");
            }
            if (isRemoved()) {
                sb.append(" removed");
            }
            if (shouldIgnore()) {
                sb.append(" ignored");
            }
            if (isTmpDetached()) {
                sb.append(" tmpDetached");
            }
            if (!isRecyclable()) {
                sb.append(" not recyclable(" + this.mIsRecyclableCount + ")");
            }
            if ((this.mFlags & 512) != 0 || isInvalid()) {
                sb.append(" undefined adapter position");
            }
            if (this.itemView.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        public final boolean wasReturnedFromScrap() {
            if ((this.mFlags & 32) != 0) {
                return true;
            }
            return false;
        }
    }

    static {
        Class cls = Integer.TYPE;
        LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = new Class[]{Context.class, AttributeSet.class, cls, cls};
        sQuinticInterpolator = new ViewDragHelper.AnonymousClass1(1);
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.portal.wg.lite.R.attr.recyclerViewStyle);
    }

    public static /* synthetic */ void access$000(RecyclerView recyclerView, View view, int i, ViewGroup.LayoutParams layoutParams) {
        recyclerView.attachViewToParent(view, i, layoutParams);
    }

    public static /* synthetic */ void access$100(RecyclerView recyclerView, int i) {
        recyclerView.detachViewFromParent(i);
    }

    public static void clearNestedRecyclerViewIfNotNested(ViewHolder viewHolder) {
        WeakReference weakReference = viewHolder.mNestedRecyclerView;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view != viewHolder.itemView) {
                    Object parent = view.getParent();
                    if (parent instanceof View) {
                        view = (View) parent;
                    } else {
                        view = null;
                    }
                } else {
                    return;
                }
            }
            viewHolder.mNestedRecyclerView = null;
        }
    }

    public static RecyclerView findNestedRecyclerView(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView findNestedRecyclerView = findNestedRecyclerView(viewGroup.getChildAt(i));
            if (findNestedRecyclerView != null) {
                return findNestedRecyclerView;
            }
        }
        return null;
    }

    public static ViewHolder getChildViewHolderInt(View view) {
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).mViewHolder;
    }

    public static void getDecoratedBoundsWithMarginsInt(View view, Rect rect) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect2 = layoutParams.mDecorInsets;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
    }

    public final void addAnimatingView(ViewHolder viewHolder) {
        boolean z;
        View view = viewHolder.itemView;
        if (view.getParent() == this) {
            z = true;
        } else {
            z = false;
        }
        this.mRecycler.unscrapView(getChildViewHolder(view));
        if (viewHolder.isTmpDetached()) {
            this.mChildHelper.attachViewToParent(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            this.mChildHelper.addView(view, -1, true);
            return;
        }
        MenuHostHelper menuHostHelper = this.mChildHelper;
        int indexOfChild = RecyclerView.this.indexOfChild(view);
        if (indexOfChild >= 0) {
            ((ChildHelper$Bucket) menuHostHelper.mMenuProviders).set(indexOfChild);
            menuHostHelper.hideViewInternal(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager != null) {
            layoutManager.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public final void addItemDecoration(ItemDecoration itemDecoration) {
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager != null) {
            layoutManager.assertNotInLayoutOrScroll("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.mItemDecorations;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(itemDecoration);
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public final void addOnScrollListener(OnScrollListener onScrollListener) {
        if (this.mScrollListeners == null) {
            this.mScrollListeners = new ArrayList();
        }
        this.mScrollListeners.add(onScrollListener);
    }

    public final void assertNotInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            if (str == null) {
                throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + exceptionLabel());
            }
            throw new IllegalStateException(str);
        }
        if (this.mDispatchScrollCounter > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + exceptionLabel()));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof LayoutParams) && this.mLayout.checkLayoutParams((LayoutParams) layoutParams)) {
            return true;
        }
        return false;
    }

    public final void clearOldPositions() {
        int unfilteredChildCount = this.mChildHelper.getUnfilteredChildCount();
        for (int i = 0; i < unfilteredChildCount; i++) {
            ViewHolder childViewHolderInt = getChildViewHolderInt(this.mChildHelper.getUnfilteredChildAt(i));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.mOldPosition = -1;
                childViewHolderInt.mPreLayoutPosition = -1;
            }
        }
        Recycler recycler = this.mRecycler;
        ArrayList arrayList = recycler.mAttachedScrap;
        ArrayList arrayList2 = recycler.mCachedViews;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            ViewHolder viewHolder = (ViewHolder) arrayList2.get(i2);
            viewHolder.mOldPosition = -1;
            viewHolder.mPreLayoutPosition = -1;
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ViewHolder viewHolder2 = (ViewHolder) arrayList.get(i3);
            viewHolder2.mOldPosition = -1;
            viewHolder2.mPreLayoutPosition = -1;
        }
        ArrayList arrayList3 = recycler.mChangedScrap;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                ViewHolder viewHolder3 = (ViewHolder) recycler.mChangedScrap.get(i4);
                viewHolder3.mOldPosition = -1;
                viewHolder3.mPreLayoutPosition = -1;
            }
        }
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager != null && layoutManager.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollExtent(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager != null && layoutManager.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollOffset(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager != null && layoutManager.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollRange(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager != null && layoutManager.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollExtent(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager != null && layoutManager.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollOffset(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager != null && layoutManager.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollRange(this.mState);
        }
        return 0;
    }

    public final void considerReleasingGlowsOnScroll(int i, int i2) {
        boolean z;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect != null && !edgeEffect.isFinished() && i > 0) {
            this.mLeftGlow.onRelease();
            z = this.mLeftGlow.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.mRightGlow;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.mRightGlow.onRelease();
            z |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.mTopGlow.onRelease();
            z |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.mBottomGlow.onRelease();
            z |= this.mBottomGlow.isFinished();
        }
        if (z) {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            ViewCompat.Api16Impl.postInvalidateOnAnimation(this);
        }
    }

    public final void consumePendingUpdateOperations() {
        if (this.mFirstLayoutComplete && !this.mDataSetHasChangedAfterLayout) {
            AdapterHelper adapterHelper = this.mAdapterHelper;
            if (adapterHelper.hasPendingUpdates()) {
                int i = adapterHelper.mExistingUpdateTypes;
                if ((i & 4) != 0 && (i & 11) == 0) {
                    int i2 = TraceCompat.$r8$clinit;
                    TraceCompat.Api18Impl.beginSection("RV PartialInvalidate");
                    startInterceptRequestLayout();
                    onEnterLayoutOrScroll();
                    adapterHelper.preProcess();
                    if (!this.mLayoutWasDefered) {
                        MenuHostHelper menuHostHelper = this.mChildHelper;
                        int childCount = menuHostHelper.getChildCount();
                        int i3 = 0;
                        while (true) {
                            if (i3 < childCount) {
                                ViewHolder childViewHolderInt = getChildViewHolderInt(menuHostHelper.getChildAt(i3));
                                if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.isUpdated()) {
                                    dispatchLayout();
                                    break;
                                }
                                i3++;
                            } else {
                                adapterHelper.consumePostponedUpdates();
                                break;
                            }
                        }
                    }
                    stopInterceptRequestLayout(true);
                    onExitLayoutOrScroll(true);
                    TraceCompat.Api18Impl.endSection();
                    return;
                }
                if (adapterHelper.hasPendingUpdates()) {
                    int i4 = TraceCompat.$r8$clinit;
                    TraceCompat.Api18Impl.beginSection("RV FullInvalidate");
                    dispatchLayout();
                    TraceCompat.Api18Impl.endSection();
                    return;
                }
                return;
            }
            return;
        }
        int i5 = TraceCompat.$r8$clinit;
        TraceCompat.Api18Impl.beginSection("RV FullInvalidate");
        dispatchLayout();
        TraceCompat.Api18Impl.endSection();
    }

    public final void defaultOnMeasure(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        setMeasuredDimension(LayoutManager.chooseSize(i, paddingRight, ViewCompat.Api16Impl.getMinimumWidth(this)), LayoutManager.chooseSize(i2, getPaddingBottom() + getPaddingTop(), ViewCompat.Api16Impl.getMinimumHeight(this)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:148:0x032a, code lost:
    
        if (((java.util.ArrayList) r18.mChildHelper.mProviderToLifecycleContainers).contains(getFocusedChild()) == false) goto L460;
     */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchLayout() {
        boolean z;
        boolean z2;
        ViewHolder viewHolder;
        View view;
        View findViewById;
        boolean z3;
        Version.ECB ecb;
        boolean animateMove;
        boolean z4;
        boolean z5;
        boolean z6;
        if (this.mAdapter == null) {
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.mLayout == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        State state = this.mState;
        boolean z7 = false;
        state.mIsMeasuring = false;
        boolean z8 = true;
        if (state.mLayoutStep == 1) {
            dispatchLayoutStep1();
            this.mLayout.setExactMeasureSpecsFrom(this);
            dispatchLayoutStep2();
        } else {
            AdapterHelper adapterHelper = this.mAdapterHelper;
            if ((((ArrayList) adapterHelper.mPostponedList).isEmpty() || ((ArrayList) adapterHelper.mPendingUpdates).isEmpty()) && this.mLayout.mWidth == getWidth() && this.mLayout.mHeight == getHeight()) {
                this.mLayout.setExactMeasureSpecsFrom(this);
            } else {
                this.mLayout.setExactMeasureSpecsFrom(this);
                dispatchLayoutStep2();
            }
        }
        state.assertLayoutStep(4);
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        state.mLayoutStep = 1;
        boolean z9 = state.mRunSimpleAnimations;
        Recycler recycler = this.mRecycler;
        KeyPair keyPair = this.mViewInfoStore;
        if (z9) {
            int childCount = this.mChildHelper.getChildCount() - 1;
            while (childCount >= 0) {
                ViewHolder childViewHolderInt = getChildViewHolderInt(this.mChildHelper.getChildAt(childCount));
                if (childViewHolderInt.shouldIgnore()) {
                    z4 = z8;
                } else {
                    long changedHolderKey = getChangedHolderKey(childViewHolderInt);
                    DefaultItemAnimator defaultItemAnimator = this.mItemAnimator;
                    defaultItemAnimator.getClass();
                    Version.ECB ecb2 = new Version.ECB(2);
                    ecb2.setFrom(childViewHolderInt);
                    LongSparseArray longSparseArray = (LongSparseArray) keyPair.publicKey;
                    z4 = z8;
                    SimpleArrayMap simpleArrayMap = (SimpleArrayMap) keyPair.privateKey;
                    ViewHolder viewHolder2 = (ViewHolder) longSparseArray.get(changedHolderKey);
                    if (viewHolder2 != null && !viewHolder2.shouldIgnore()) {
                        ViewInfoStore$InfoRecord viewInfoStore$InfoRecord = (ViewInfoStore$InfoRecord) simpleArrayMap.get(viewHolder2);
                        if (viewInfoStore$InfoRecord != null && (viewInfoStore$InfoRecord.flags & 1) != 0) {
                            z5 = z4;
                        } else {
                            z5 = z7;
                        }
                        ViewInfoStore$InfoRecord viewInfoStore$InfoRecord2 = (ViewInfoStore$InfoRecord) simpleArrayMap.get(childViewHolderInt);
                        if (viewInfoStore$InfoRecord2 != null && (viewInfoStore$InfoRecord2.flags & 1) != 0) {
                            z6 = z4;
                        } else {
                            z6 = z7;
                        }
                        if (z5 && viewHolder2 == childViewHolderInt) {
                            keyPair.addToPostLayout(childViewHolderInt, ecb2);
                        } else {
                            Version.ECB popFromLayoutStep = keyPair.popFromLayoutStep(viewHolder2, 4);
                            keyPair.addToPostLayout(childViewHolderInt, ecb2);
                            Version.ECB popFromLayoutStep2 = keyPair.popFromLayoutStep(childViewHolderInt, 8);
                            if (popFromLayoutStep == null) {
                                int childCount2 = this.mChildHelper.getChildCount();
                                for (int i = 0; i < childCount2; i++) {
                                    ViewHolder childViewHolderInt2 = getChildViewHolderInt(this.mChildHelper.getChildAt(i));
                                    if (childViewHolderInt2 != childViewHolderInt && getChangedHolderKey(childViewHolderInt2) == changedHolderKey) {
                                        ActionMode actionMode = this.mAdapter;
                                        if (actionMode != null && actionMode.mTitleOptionalHint) {
                                            throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + childViewHolderInt2 + " \n View Holder 2:" + childViewHolderInt + exceptionLabel());
                                        }
                                        throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + childViewHolderInt2 + " \n View Holder 2:" + childViewHolderInt + exceptionLabel());
                                    }
                                }
                                Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + viewHolder2 + " cannot be found but it is necessary for " + childViewHolderInt + exceptionLabel());
                            } else {
                                viewHolder2.setIsRecyclable(false);
                                if (z5) {
                                    addAnimatingView(viewHolder2);
                                }
                                if (viewHolder2 != childViewHolderInt) {
                                    if (z6) {
                                        addAnimatingView(childViewHolderInt);
                                    }
                                    viewHolder2.mShadowedHolder = childViewHolderInt;
                                    addAnimatingView(viewHolder2);
                                    recycler.unscrapView(viewHolder2);
                                    childViewHolderInt.setIsRecyclable(false);
                                    childViewHolderInt.mShadowingHolder = viewHolder2;
                                }
                                if (defaultItemAnimator.animateChange(viewHolder2, childViewHolderInt, popFromLayoutStep, popFromLayoutStep2)) {
                                    postAnimationRunner();
                                }
                            }
                        }
                    } else {
                        keyPair.addToPostLayout(childViewHolderInt, ecb2);
                    }
                }
                childCount--;
                z8 = z4;
                z7 = false;
            }
            z = z8;
            SimpleArrayMap simpleArrayMap2 = (SimpleArrayMap) keyPair.privateKey;
            for (int i2 = simpleArrayMap2.size - 1; i2 >= 0; i2--) {
                ViewHolder viewHolder3 = (ViewHolder) simpleArrayMap2.keyAt(i2);
                ViewInfoStore$InfoRecord viewInfoStore$InfoRecord3 = (ViewInfoStore$InfoRecord) simpleArrayMap2.removeAt(i2);
                int i3 = viewInfoStore$InfoRecord3.flags;
                int i4 = i3 & 3;
                AnonymousClass4 anonymousClass4 = this.mViewInfoProcessCallback;
                if (i4 == 3) {
                    RecyclerView recyclerView = RecyclerView.this;
                    recyclerView.mLayout.removeAndRecycleView(viewHolder3.itemView, recyclerView.mRecycler);
                } else if ((i3 & 1) != 0) {
                    Version.ECB ecb3 = viewInfoStore$InfoRecord3.preInfo;
                    if (ecb3 == null) {
                        RecyclerView recyclerView2 = RecyclerView.this;
                        recyclerView2.mLayout.removeAndRecycleView(viewHolder3.itemView, recyclerView2.mRecycler);
                    } else {
                        anonymousClass4.processDisappeared(viewHolder3, ecb3, viewInfoStore$InfoRecord3.postInfo);
                    }
                } else if ((i3 & 14) == 14) {
                    anonymousClass4.processAppeared(viewHolder3, viewInfoStore$InfoRecord3.preInfo, viewInfoStore$InfoRecord3.postInfo);
                } else if ((i3 & 12) == 12) {
                    Version.ECB ecb4 = viewInfoStore$InfoRecord3.preInfo;
                    Version.ECB ecb5 = viewInfoStore$InfoRecord3.postInfo;
                    anonymousClass4.getClass();
                    viewHolder3.setIsRecyclable(false);
                    RecyclerView recyclerView3 = RecyclerView.this;
                    boolean z10 = recyclerView3.mDataSetHasChangedAfterLayout;
                    DefaultItemAnimator defaultItemAnimator2 = recyclerView3.mItemAnimator;
                    if (z10) {
                        if (defaultItemAnimator2.animateChange(viewHolder3, viewHolder3, ecb4, ecb5)) {
                            recyclerView3.postAnimationRunner();
                        }
                    } else {
                        defaultItemAnimator2.getClass();
                        int i5 = ecb4.count;
                        int i6 = ecb5.count;
                        if (i5 == i6 && ecb4.dataCodewords == ecb5.dataCodewords) {
                            defaultItemAnimator2.dispatchAnimationFinished(viewHolder3);
                            animateMove = false;
                        } else {
                            animateMove = defaultItemAnimator2.animateMove(viewHolder3, i5, ecb4.dataCodewords, i6, ecb5.dataCodewords);
                        }
                        if (animateMove) {
                            recyclerView3.postAnimationRunner();
                        }
                    }
                } else {
                    if ((i3 & 4) != 0) {
                        ecb = null;
                        anonymousClass4.processDisappeared(viewHolder3, viewInfoStore$InfoRecord3.preInfo, null);
                    } else {
                        ecb = null;
                        if ((i3 & 8) != 0) {
                            anonymousClass4.processAppeared(viewHolder3, viewInfoStore$InfoRecord3.preInfo, viewInfoStore$InfoRecord3.postInfo);
                        }
                    }
                    viewInfoStore$InfoRecord3.flags = 0;
                    viewInfoStore$InfoRecord3.preInfo = ecb;
                    viewInfoStore$InfoRecord3.postInfo = ecb;
                    ViewInfoStore$InfoRecord.sPool.release(viewInfoStore$InfoRecord3);
                }
                ecb = null;
                viewInfoStore$InfoRecord3.flags = 0;
                viewInfoStore$InfoRecord3.preInfo = ecb;
                viewInfoStore$InfoRecord3.postInfo = ecb;
                ViewInfoStore$InfoRecord.sPool.release(viewInfoStore$InfoRecord3);
            }
        } else {
            z = true;
        }
        this.mLayout.removeAndRecycleScrapInt(recycler);
        state.mPreviousLayoutItemCount = state.mItemCount;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        state.mRunSimpleAnimations = false;
        state.mRunPredictiveAnimations = false;
        this.mLayout.mRequestedSimpleAnimations = false;
        ArrayList arrayList = recycler.mChangedScrap;
        if (arrayList != null) {
            arrayList.clear();
        }
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager.mPrefetchMaxObservedInInitialPrefetch) {
            layoutManager.mPrefetchMaxCountObserved = 0;
            layoutManager.mPrefetchMaxObservedInInitialPrefetch = false;
            recycler.updateViewCacheSize();
        }
        this.mLayout.onLayoutCompleted(state);
        boolean z11 = z;
        onExitLayoutOrScroll(z11);
        stopInterceptRequestLayout(false);
        ((SimpleArrayMap) keyPair.privateKey).clear();
        ((LongSparseArray) keyPair.publicKey).clear();
        int[] iArr = this.mMinMaxLayoutPositions;
        int i7 = iArr[0];
        int i8 = iArr[z11 ? 1 : 0];
        findMinMaxChildLayoutPositions(iArr);
        if (iArr[0] == i7 && iArr[z11 ? 1 : 0] == i8) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            dispatchOnScrolled(0, 0);
        }
        if (this.mPreserveFocusAfterLayout && this.mAdapter != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (!isFocused()) {
            }
            long j = state.mFocusedItemId;
            if (j != -1 && (z3 = this.mAdapter.mTitleOptionalHint) && z3) {
                int unfilteredChildCount = this.mChildHelper.getUnfilteredChildCount();
                viewHolder = null;
                int i9 = 0;
                while (true) {
                    if (i9 >= unfilteredChildCount) {
                        break;
                    }
                    ViewHolder childViewHolderInt3 = getChildViewHolderInt(this.mChildHelper.getUnfilteredChildAt(i9));
                    if (childViewHolderInt3 != null && !childViewHolderInt3.isRemoved() && childViewHolderInt3.mItemId == j) {
                        if (((ArrayList) this.mChildHelper.mProviderToLifecycleContainers).contains(childViewHolderInt3.itemView)) {
                            viewHolder = childViewHolderInt3;
                        } else {
                            viewHolder = childViewHolderInt3;
                            break;
                        }
                    }
                    i9++;
                }
            } else {
                viewHolder = null;
            }
            if (viewHolder != null) {
                View view2 = viewHolder.itemView;
                if (!((ArrayList) this.mChildHelper.mProviderToLifecycleContainers).contains(view2) && view2.hasFocusable()) {
                    view = view2;
                    if (view != null) {
                        int i10 = state.mFocusedSubChildId;
                        if (i10 != -1 && (findViewById = view.findViewById(i10)) != null && findViewById.isFocusable()) {
                            view = findViewById;
                        }
                        view.requestFocus();
                    }
                }
            }
            if (this.mChildHelper.getChildCount() > 0) {
                int i11 = state.mFocusedItemPosition;
                if (i11 == -1) {
                    i11 = 0;
                }
                int itemCount = state.getItemCount();
                for (int i12 = i11; i12 < itemCount; i12++) {
                    ViewHolder findViewHolderForAdapterPosition = findViewHolderForAdapterPosition(i12);
                    if (findViewHolderForAdapterPosition == null) {
                        break;
                    }
                    View view3 = findViewHolderForAdapterPosition.itemView;
                    if (view3.hasFocusable()) {
                        view = view3;
                        break;
                    }
                }
                for (int min = Math.min(itemCount, i11) - 1; min >= 0; min--) {
                    ViewHolder findViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(min);
                    if (findViewHolderForAdapterPosition2 == null) {
                        break;
                    }
                    view = findViewHolderForAdapterPosition2.itemView;
                    if (view.hasFocusable()) {
                        break;
                    }
                }
            }
            view = null;
            if (view != null) {
            }
        }
        state.mFocusedItemId = -1L;
        state.mFocusedItemPosition = -1;
        state.mFocusedSubChildId = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x009e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0082 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchLayoutStep1() {
        View view;
        int adapterPositionFor;
        View view2;
        boolean z;
        ViewInfoStore$InfoRecord viewInfoStore$InfoRecord;
        boolean z2;
        View findContainingItemView;
        State state = this.mState;
        state.assertLayoutStep(1);
        fillRemainingScrollValues(state);
        state.mIsMeasuring = false;
        startInterceptRequestLayout();
        KeyPair keyPair = this.mViewInfoStore;
        SimpleArrayMap simpleArrayMap = (SimpleArrayMap) keyPair.privateKey;
        SimpleArrayMap simpleArrayMap2 = (SimpleArrayMap) keyPair.privateKey;
        simpleArrayMap.clear();
        LongSparseArray longSparseArray = (LongSparseArray) keyPair.publicKey;
        longSparseArray.clear();
        onEnterLayoutOrScroll();
        processAdapterUpdatesAndSetAnimationFlags();
        ViewHolder viewHolder = null;
        if (this.mPreserveFocusAfterLayout && hasFocus() && this.mAdapter != null) {
            view = getFocusedChild();
        } else {
            view = null;
        }
        if (view != null && (findContainingItemView = findContainingItemView(view)) != null) {
            viewHolder = getChildViewHolder(findContainingItemView);
        }
        long j = -1;
        if (viewHolder == null) {
            state.mFocusedItemId = -1L;
            state.mFocusedItemPosition = -1;
            state.mFocusedSubChildId = -1;
        } else {
            if (this.mAdapter.mTitleOptionalHint) {
                j = viewHolder.mItemId;
            }
            state.mFocusedItemId = j;
            if (!this.mDataSetHasChangedAfterLayout) {
                if (viewHolder.isRemoved()) {
                    adapterPositionFor = viewHolder.mOldPosition;
                } else {
                    RecyclerView recyclerView = viewHolder.mOwnerRecyclerView;
                    if (recyclerView != null) {
                        adapterPositionFor = recyclerView.getAdapterPositionFor(viewHolder);
                    }
                }
                state.mFocusedItemPosition = adapterPositionFor;
                view2 = viewHolder.itemView;
                int id = view2.getId();
                while (!view2.isFocused() && (view2 instanceof ViewGroup) && view2.hasFocus()) {
                    view2 = ((ViewGroup) view2).getFocusedChild();
                    if (view2.getId() == -1) {
                        id = view2.getId();
                    }
                }
                state.mFocusedSubChildId = id;
            }
            adapterPositionFor = -1;
            state.mFocusedItemPosition = adapterPositionFor;
            view2 = viewHolder.itemView;
            int id2 = view2.getId();
            while (!view2.isFocused()) {
                view2 = ((ViewGroup) view2).getFocusedChild();
                if (view2.getId() == -1) {
                }
            }
            state.mFocusedSubChildId = id2;
        }
        if (state.mRunSimpleAnimations && this.mItemsChanged) {
            z = true;
        } else {
            z = false;
        }
        state.mTrackOldChangeHolders = z;
        this.mItemsChanged = false;
        this.mItemsAddedOrRemoved = false;
        state.mInPreLayout = state.mRunPredictiveAnimations;
        state.mItemCount = this.mAdapter.getItemCount();
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        boolean z3 = state.mRunSimpleAnimations;
        DefaultItemAnimator defaultItemAnimator = this.mItemAnimator;
        if (z3) {
            int childCount = this.mChildHelper.getChildCount();
            for (int i = 0; i < childCount; i++) {
                ViewHolder childViewHolderInt = getChildViewHolderInt(this.mChildHelper.getChildAt(i));
                if (!childViewHolderInt.shouldIgnore() && (!childViewHolderInt.isInvalid() || this.mAdapter.mTitleOptionalHint)) {
                    DefaultItemAnimator.buildAdapterChangeFlagsForAnimations(childViewHolderInt);
                    childViewHolderInt.getUnmodifiedPayloads();
                    defaultItemAnimator.getClass();
                    Version.ECB ecb = new Version.ECB(2);
                    ecb.setFrom(childViewHolderInt);
                    ViewInfoStore$InfoRecord viewInfoStore$InfoRecord2 = (ViewInfoStore$InfoRecord) simpleArrayMap2.get(childViewHolderInt);
                    if (viewInfoStore$InfoRecord2 == null) {
                        viewInfoStore$InfoRecord2 = ViewInfoStore$InfoRecord.obtain();
                        simpleArrayMap2.put(childViewHolderInt, viewInfoStore$InfoRecord2);
                    }
                    viewInfoStore$InfoRecord2.preInfo = ecb;
                    viewInfoStore$InfoRecord2.flags |= 4;
                    if (state.mTrackOldChangeHolders && childViewHolderInt.isUpdated() && !childViewHolderInt.isRemoved() && !childViewHolderInt.shouldIgnore() && !childViewHolderInt.isInvalid()) {
                        longSparseArray.put(getChangedHolderKey(childViewHolderInt), childViewHolderInt);
                    }
                }
            }
        }
        if (state.mRunPredictiveAnimations) {
            int unfilteredChildCount = this.mChildHelper.getUnfilteredChildCount();
            for (int i2 = 0; i2 < unfilteredChildCount; i2++) {
                ViewHolder childViewHolderInt2 = getChildViewHolderInt(this.mChildHelper.getUnfilteredChildAt(i2));
                if (!childViewHolderInt2.shouldIgnore() && childViewHolderInt2.mOldPosition == -1) {
                    childViewHolderInt2.mOldPosition = childViewHolderInt2.mPosition;
                }
            }
            boolean z4 = state.mStructureChanged;
            state.mStructureChanged = false;
            this.mLayout.onLayoutChildren(this.mRecycler, state);
            state.mStructureChanged = z4;
            for (int i3 = 0; i3 < this.mChildHelper.getChildCount(); i3++) {
                ViewHolder childViewHolderInt3 = getChildViewHolderInt(this.mChildHelper.getChildAt(i3));
                if (!childViewHolderInt3.shouldIgnore() && ((viewInfoStore$InfoRecord = (ViewInfoStore$InfoRecord) simpleArrayMap2.get(childViewHolderInt3)) == null || (viewInfoStore$InfoRecord.flags & 4) == 0)) {
                    DefaultItemAnimator.buildAdapterChangeFlagsForAnimations(childViewHolderInt3);
                    if ((childViewHolderInt3.mFlags & 8192) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    childViewHolderInt3.getUnmodifiedPayloads();
                    defaultItemAnimator.getClass();
                    Version.ECB ecb2 = new Version.ECB(2);
                    ecb2.setFrom(childViewHolderInt3);
                    if (z2) {
                        recordAnimationInfoIfBouncedHiddenView(childViewHolderInt3, ecb2);
                    } else {
                        ViewInfoStore$InfoRecord viewInfoStore$InfoRecord3 = (ViewInfoStore$InfoRecord) simpleArrayMap2.get(childViewHolderInt3);
                        if (viewInfoStore$InfoRecord3 == null) {
                            viewInfoStore$InfoRecord3 = ViewInfoStore$InfoRecord.obtain();
                            simpleArrayMap2.put(childViewHolderInt3, viewInfoStore$InfoRecord3);
                        }
                        viewInfoStore$InfoRecord3.flags |= 2;
                        viewInfoStore$InfoRecord3.preInfo = ecb2;
                    }
                }
            }
            clearOldPositions();
        } else {
            clearOldPositions();
        }
        onExitLayoutOrScroll(true);
        stopInterceptRequestLayout(false);
        state.mLayoutStep = 2;
    }

    public final void dispatchLayoutStep2() {
        boolean z;
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        State state = this.mState;
        state.assertLayoutStep(6);
        this.mAdapterHelper.consumeUpdatesInOnePass();
        state.mItemCount = this.mAdapter.getItemCount();
        state.mDeletedInvisibleItemCountSincePreviousLayout = 0;
        state.mInPreLayout = false;
        this.mLayout.onLayoutChildren(this.mRecycler, state);
        state.mStructureChanged = false;
        this.mPendingSavedState = null;
        if (state.mRunSimpleAnimations && this.mItemAnimator != null) {
            z = true;
        } else {
            z = false;
        }
        state.mRunSimpleAnimations = z;
        state.mLayoutStep = 4;
        onExitLayoutOrScroll(true);
        stopInterceptRequestLayout(false);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().dispatchNestedPreScroll(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().dispatchNestedScrollInternal(i, i2, i3, i4, iArr, 0, null);
    }

    public final void dispatchOnScrolled(int i, int i2) {
        this.mDispatchScrollCounter++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        ArrayList arrayList = this.mScrollListeners;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((OnScrollListener) this.mScrollListeners.get(size)).onScrolled(this, i, i2);
            }
        }
        this.mDispatchScrollCounter--;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        DefaultItemAnimator defaultItemAnimator;
        int i;
        boolean z2;
        boolean z3;
        int i2;
        super.draw(canvas);
        ArrayList arrayList = this.mItemDecorations;
        int size = arrayList.size();
        boolean z4 = false;
        for (int i3 = 0; i3 < size; i3++) {
            ((ItemDecoration) arrayList.get(i3)).onDrawOver(canvas, this);
        }
        EdgeEffect edgeEffect = this.mLeftGlow;
        boolean z5 = true;
        if (edgeEffect != null && !edgeEffect.isFinished()) {
            int save = canvas.save();
            if (this.mClipToPadding) {
                i2 = getPaddingBottom();
            } else {
                i2 = 0;
            }
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + i2, 0.0f);
            EdgeEffect edgeEffect2 = this.mLeftGlow;
            if (edgeEffect2 != null && edgeEffect2.draw(canvas)) {
                z = true;
            } else {
                z = false;
            }
            canvas.restoreToCount(save);
        } else {
            z = false;
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.mClipToPadding) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.mTopGlow;
            if (edgeEffect4 != null && edgeEffect4.draw(canvas)) {
                z3 = true;
            } else {
                z3 = false;
            }
            z |= z3;
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.mRightGlow;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            if (this.mClipToPadding) {
                i = getPaddingTop();
            } else {
                i = 0;
            }
            canvas.rotate(90.0f);
            canvas.translate(-i, -width);
            EdgeEffect edgeEffect6 = this.mRightGlow;
            if (edgeEffect6 != null && edgeEffect6.draw(canvas)) {
                z2 = true;
            } else {
                z2 = false;
            }
            z |= z2;
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.mBottomGlow;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.mClipToPadding) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.mBottomGlow;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z4 = true;
            }
            z |= z4;
            canvas.restoreToCount(save4);
        }
        if (z || (defaultItemAnimator = this.mItemAnimator) == null || arrayList.size() <= 0 || !defaultItemAnimator.isRunning()) {
            z5 = z;
        }
        if (z5) {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            ViewCompat.Api16Impl.postInvalidateOnAnimation(this);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void ensureBottomGlow() {
        if (this.mBottomGlow != null) {
            return;
        }
        this.mEdgeEffectFactory.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.mBottomGlow = edgeEffect;
        if (this.mClipToPadding) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void ensureLeftGlow() {
        if (this.mLeftGlow != null) {
            return;
        }
        this.mEdgeEffectFactory.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.mLeftGlow = edgeEffect;
        if (this.mClipToPadding) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void ensureRightGlow() {
        if (this.mRightGlow != null) {
            return;
        }
        this.mEdgeEffectFactory.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.mRightGlow = edgeEffect;
        if (this.mClipToPadding) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void ensureTopGlow() {
        if (this.mTopGlow != null) {
            return;
        }
        this.mEdgeEffectFactory.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.mTopGlow = edgeEffect;
        if (this.mClipToPadding) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final String exceptionLabel() {
        return " " + super.toString() + ", adapter:" + this.mAdapter + ", layout:" + this.mLayout + ", context:" + getContext();
    }

    public final void fillRemainingScrollValues(State state) {
        if (this.mScrollState == 2) {
            OverScroller overScroller = this.mViewFlinger.mOverScroller;
            overScroller.getFinalX();
            overScroller.getCurrX();
            state.getClass();
            overScroller.getFinalY();
            overScroller.getCurrY();
            return;
        }
        state.getClass();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View findContainingItemView(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean findInterceptingOnItemTouchListener(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.mOnItemTouchListeners;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            FastScroller fastScroller = (FastScroller) arrayList.get(i);
            int i2 = fastScroller.mState;
            if (i2 == 1) {
                boolean isPointInsideVerticalThumb = fastScroller.isPointInsideVerticalThumb(motionEvent.getX(), motionEvent.getY());
                boolean isPointInsideHorizontalThumb = fastScroller.isPointInsideHorizontalThumb(motionEvent.getX(), motionEvent.getY());
                if (motionEvent.getAction() == 0 && (isPointInsideVerticalThumb || isPointInsideHorizontalThumb)) {
                    if (isPointInsideHorizontalThumb) {
                        fastScroller.mDragState = 1;
                        fastScroller.mHorizontalDragX = (int) motionEvent.getX();
                    } else if (isPointInsideVerticalThumb) {
                        fastScroller.mDragState = 2;
                        fastScroller.mVerticalDragY = (int) motionEvent.getY();
                    }
                    fastScroller.setState(2);
                    if (action == 3) {
                        this.mInterceptingOnItemTouchListener = fastScroller;
                        return true;
                    }
                }
            } else {
                if (i2 != 2) {
                    continue;
                }
                if (action == 3) {
                }
            }
        }
        return false;
    }

    public final void findMinMaxChildLayoutPositions(int[] iArr) {
        int childCount = this.mChildHelper.getChildCount();
        if (childCount == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < childCount; i3++) {
            ViewHolder childViewHolderInt = getChildViewHolderInt(this.mChildHelper.getChildAt(i3));
            if (!childViewHolderInt.shouldIgnore()) {
                int layoutPosition = childViewHolderInt.getLayoutPosition();
                if (layoutPosition < i) {
                    i = layoutPosition;
                }
                if (layoutPosition > i2) {
                    i2 = layoutPosition;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    public final ViewHolder findViewHolderForAdapterPosition(int i) {
        ViewHolder viewHolder = null;
        if (this.mDataSetHasChangedAfterLayout) {
            return null;
        }
        int unfilteredChildCount = this.mChildHelper.getUnfilteredChildCount();
        for (int i2 = 0; i2 < unfilteredChildCount; i2++) {
            ViewHolder childViewHolderInt = getChildViewHolderInt(this.mChildHelper.getUnfilteredChildAt(i2));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && getAdapterPositionFor(childViewHolderInt) == i) {
                if (((ArrayList) this.mChildHelper.mProviderToLifecycleContainers).contains(childViewHolderInt.itemView)) {
                    viewHolder = childViewHolderInt;
                } else {
                    return childViewHolderInt;
                }
            }
        }
        return viewHolder;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x018c, code lost:
    
        if ((r5 * r6) < 0) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0194, code lost:
    
        if ((r5 * r6) > 0) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x015e, code lost:
    
        if (r7 > 0) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x017e, code lost:
    
        if (r5 > 0) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0181, code lost:
    
        if (r7 < 0) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0184, code lost:
    
        if (r5 < 0) goto L274;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0198 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d9  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View focusSearch(View view, int i) {
        boolean z;
        View view2;
        int i2;
        int i3;
        char c;
        boolean z2;
        boolean z3;
        boolean z4;
        int i4;
        int i5;
        this.mLayout.getClass();
        boolean z5 = true;
        if (this.mAdapter != null && this.mLayout != null && !isComputingLayout() && !this.mLayoutSuppressed) {
            z = true;
        } else {
            z = false;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        State state = this.mState;
        Recycler recycler = this.mRecycler;
        if (z && (i == 2 || i == 1)) {
            if (this.mLayout.canScrollVertically()) {
                if (i == 2) {
                    i5 = 130;
                } else {
                    i5 = 33;
                }
                if (focusFinder.findNextFocus(this, view, i5) == null) {
                    z2 = true;
                    if (!z2 && this.mLayout.canScrollHorizontally()) {
                        if (this.mLayout.getLayoutDirection() != 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i != 2) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (!(z3 ^ z4)) {
                            i4 = 66;
                        } else {
                            i4 = 17;
                        }
                        if (focusFinder.findNextFocus(this, view, i4) != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    if (z2) {
                        consumePendingUpdateOperations();
                        if (findContainingItemView(view) != null) {
                            startInterceptRequestLayout();
                            this.mLayout.onFocusSearchFailed(view, i, recycler, state);
                            stopInterceptRequestLayout(false);
                        }
                        return null;
                    }
                    view2 = focusFinder.findNextFocus(this, view, i);
                    if (view2 == null) {
                    }
                    if (view2 != null) {
                        if (findContainingItemView(view2) != null) {
                        }
                        if (z5) {
                        }
                    }
                    z5 = false;
                    if (z5) {
                    }
                }
            }
            z2 = false;
            if (!z2) {
                if (this.mLayout.getLayoutDirection() != 1) {
                }
                if (i != 2) {
                }
                if (!(z3 ^ z4)) {
                }
                if (focusFinder.findNextFocus(this, view, i4) != null) {
                }
            }
            if (z2) {
            }
            view2 = focusFinder.findNextFocus(this, view, i);
            if (view2 == null) {
            }
            if (view2 != null) {
            }
            z5 = false;
            if (z5) {
            }
        } else {
            View findNextFocus = focusFinder.findNextFocus(this, view, i);
            if (findNextFocus == null && z) {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) != null) {
                    startInterceptRequestLayout();
                    view2 = this.mLayout.onFocusSearchFailed(view, i, recycler, state);
                    stopInterceptRequestLayout(false);
                }
                return null;
            }
            view2 = findNextFocus;
            if (view2 == null && !view2.hasFocusable()) {
                if (getFocusedChild() == null) {
                    return super.focusSearch(view, i);
                }
                requestChildOnScreen(view2, null);
                return view;
            }
            if (view2 != null && view2 != this) {
                if (findContainingItemView(view2) != null) {
                    z5 = false;
                } else if (view != null && findContainingItemView(view) != null) {
                    int width = view.getWidth();
                    int height = view.getHeight();
                    Rect rect = this.mTempRect;
                    rect.set(0, 0, width, height);
                    int width2 = view2.getWidth();
                    int height2 = view2.getHeight();
                    Rect rect2 = this.mTempRect2;
                    rect2.set(0, 0, width2, height2);
                    offsetDescendantRectToMyCoords(view, rect);
                    offsetDescendantRectToMyCoords(view2, rect2);
                    if (this.mLayout.getLayoutDirection() == 1) {
                        i2 = -1;
                    } else {
                        i2 = 1;
                    }
                    int i6 = rect.left;
                    int i7 = rect2.left;
                    if ((i6 < i7 || rect.right <= i7) && rect.right < rect2.right) {
                        i3 = 1;
                    } else {
                        int i8 = rect.right;
                        int i9 = rect2.right;
                        if ((i8 > i9 || i6 >= i9) && i6 > i7) {
                            i3 = -1;
                        } else {
                            i3 = 0;
                        }
                    }
                    int i10 = rect.top;
                    int i11 = rect2.top;
                    if ((i10 < i11 || rect.bottom <= i11) && rect.bottom < rect2.bottom) {
                        c = 1;
                    } else {
                        int i12 = rect.bottom;
                        int i13 = rect2.bottom;
                        if ((i12 > i13 || i10 >= i13) && i10 > i11) {
                            c = 65535;
                        } else {
                            c = 0;
                        }
                    }
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 17) {
                                if (i != 33) {
                                    if (i != 66) {
                                        if (i != 130) {
                                            throw new IllegalArgumentException("Invalid direction: " + i + exceptionLabel());
                                        }
                                    }
                                }
                            }
                        } else if (c <= 0) {
                            if (c == 0) {
                            }
                        }
                    } else if (c >= 0) {
                        if (c == 0) {
                        }
                    }
                }
                if (z5) {
                    return view2;
                }
                return super.focusSearch(view, i);
            }
            z5 = false;
            if (z5) {
            }
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager != null) {
            return layoutManager.generateDefaultLayoutParams();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager != null) {
            return layoutManager.generateLayoutParams(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public final int getAdapterPositionFor(ViewHolder viewHolder) {
        if ((viewHolder.mFlags & 524) == 0 && viewHolder.isBound()) {
            int i = viewHolder.mPosition;
            ArrayList arrayList = (ArrayList) this.mAdapterHelper.mPendingUpdates;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                AdapterHelper.UpdateOp updateOp = (AdapterHelper.UpdateOp) arrayList.get(i2);
                int i3 = updateOp.cmd;
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 == 8) {
                            int i4 = updateOp.positionStart;
                            if (i4 == i) {
                                i = updateOp.itemCount;
                            } else {
                                if (i4 < i) {
                                    i--;
                                }
                                if (updateOp.itemCount <= i) {
                                    i++;
                                }
                            }
                        }
                    } else {
                        int i5 = updateOp.positionStart;
                        if (i5 <= i) {
                            int i6 = updateOp.itemCount;
                            if (i5 + i6 <= i) {
                                i -= i6;
                            }
                        } else {
                            continue;
                        }
                    }
                } else if (updateOp.positionStart <= i) {
                    i += updateOp.itemCount;
                }
            }
            return i;
        }
        return -1;
    }

    @Override // android.view.View
    public final int getBaseline() {
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager != null) {
            layoutManager.getClass();
            return -1;
        }
        return super.getBaseline();
    }

    public final long getChangedHolderKey(ViewHolder viewHolder) {
        if (this.mAdapter.mTitleOptionalHint) {
            return viewHolder.mItemId;
        }
        return viewHolder.mPosition;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        return super.getChildDrawingOrder(i, i2);
    }

    public final ViewHolder getChildViewHolder(View view) {
        ViewParent parent = view.getParent();
        if (parent != null && parent != this) {
            throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
        }
        return getChildViewHolderInt(view);
    }

    @Override // android.view.ViewGroup
    public final boolean getClipToPadding() {
        return this.mClipToPadding;
    }

    public final Rect getItemDecorInsetsForChild(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        boolean z = layoutParams.mInsetsDirty;
        Rect rect = layoutParams.mDecorInsets;
        if (!z || (this.mState.mInPreLayout && (layoutParams.mViewHolder.isUpdated() || layoutParams.mViewHolder.isInvalid()))) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.mItemDecorations;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Rect rect2 = this.mTempRect;
            rect2.set(0, 0, 0, 0);
            ((ItemDecoration) arrayList.get(i)).getItemOffsets(rect2, view, this);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        layoutParams.mInsetsDirty = false;
        return rect;
    }

    public final NestedScrollingChildHelper getScrollingChildHelper() {
        if (this.mScrollingChildHelper == null) {
            this.mScrollingChildHelper = new NestedScrollingChildHelper(this);
        }
        return this.mScrollingChildHelper;
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().hasNestedScrollingParent(0);
    }

    public final boolean hasPendingAdapterUpdates() {
        if (this.mFirstLayoutComplete && !this.mDataSetHasChangedAfterLayout && !this.mAdapterHelper.hasPendingUpdates()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.mIsAttached;
    }

    public final boolean isComputingLayout() {
        if (this.mLayoutOrScrollCounter > 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.mLayoutSuppressed;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().mIsNestedScrollingEnabled;
    }

    public final void jumpToPositionForSmoothScroller(int i) {
        if (this.mLayout == null) {
            return;
        }
        setScrollState(2);
        this.mLayout.scrollToPosition(i);
        awakenScrollBars();
    }

    public final void markItemDecorInsetsDirty() {
        int unfilteredChildCount = this.mChildHelper.getUnfilteredChildCount();
        for (int i = 0; i < unfilteredChildCount; i++) {
            ((LayoutParams) this.mChildHelper.getUnfilteredChildAt(i).getLayoutParams()).mInsetsDirty = true;
        }
        ArrayList arrayList = this.mRecycler.mCachedViews;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            LayoutParams layoutParams = (LayoutParams) ((ViewHolder) arrayList.get(i2)).itemView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.mInsetsDirty = true;
            }
        }
    }

    public final void offsetPositionRecordsForRemove(int i, int i2, boolean z) {
        int i3 = i + i2;
        int unfilteredChildCount = this.mChildHelper.getUnfilteredChildCount();
        for (int i4 = 0; i4 < unfilteredChildCount; i4++) {
            ViewHolder childViewHolderInt = getChildViewHolderInt(this.mChildHelper.getUnfilteredChildAt(i4));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                int i5 = childViewHolderInt.mPosition;
                State state = this.mState;
                if (i5 >= i3) {
                    childViewHolderInt.offsetPosition(-i2, z);
                    state.mStructureChanged = true;
                } else if (i5 >= i) {
                    childViewHolderInt.addFlags(8);
                    childViewHolderInt.offsetPosition(-i2, z);
                    childViewHolderInt.mPosition = i - 1;
                    state.mStructureChanged = true;
                }
            }
        }
        Recycler recycler = this.mRecycler;
        ArrayList arrayList = recycler.mCachedViews;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ViewHolder viewHolder = (ViewHolder) arrayList.get(size);
            if (viewHolder != null) {
                int i6 = viewHolder.mPosition;
                if (i6 >= i3) {
                    viewHolder.offsetPosition(-i2, z);
                } else if (i6 >= i) {
                    viewHolder.addFlags(8);
                    recycler.recycleCachedViewAt(size);
                }
            }
        }
        requestLayout();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
    
        if (r1 >= 30.0f) goto L43;
     */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, androidx.recyclerview.widget.GapWorker] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onAttachedToWindow() {
        boolean z;
        float f;
        super.onAttachedToWindow();
        this.mLayoutOrScrollCounter = 0;
        this.mIsAttached = true;
        if (this.mFirstLayoutComplete && !isLayoutRequested()) {
            z = true;
        } else {
            z = false;
        }
        this.mFirstLayoutComplete = z;
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager != null) {
            layoutManager.mIsAttachedToWindow = true;
            layoutManager.onAttachedToWindow(this);
        }
        this.mPostedAnimatorRunner = false;
        ThreadLocal threadLocal = GapWorker.sGapWorker;
        GapWorker gapWorker = (GapWorker) threadLocal.get();
        this.mGapWorker = gapWorker;
        if (gapWorker == null) {
            ?? obj = new Object();
            obj.mRecyclerViews = new ArrayList();
            obj.mTasks = new ArrayList();
            this.mGapWorker = obj;
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            Display display = ViewCompat.Api17Impl.getDisplay(this);
            if (!isInEditMode() && display != null) {
                f = display.getRefreshRate();
            }
            f = 60.0f;
            GapWorker gapWorker2 = this.mGapWorker;
            gapWorker2.mFrameIntervalNs = 1.0E9f / f;
            threadLocal.set(gapWorker2);
        }
        this.mGapWorker.mRecyclerViews.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        LinearSmoothScroller linearSmoothScroller;
        super.onDetachedFromWindow();
        DefaultItemAnimator defaultItemAnimator = this.mItemAnimator;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.endAnimations();
        }
        setScrollState(0);
        ViewFlinger viewFlinger = this.mViewFlinger;
        RecyclerView.this.removeCallbacks(viewFlinger);
        viewFlinger.mOverScroller.abortAnimation();
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager != null && (linearSmoothScroller = layoutManager.mSmoothScroller) != null) {
            linearSmoothScroller.stop();
        }
        this.mIsAttached = false;
        LayoutManager layoutManager2 = this.mLayout;
        if (layoutManager2 != null) {
            layoutManager2.mIsAttachedToWindow = false;
            layoutManager2.onDetachedFromWindow(this);
        }
        this.mPendingAccessibilityImportanceChange.clear();
        removeCallbacks(this.mItemAnimatorRunner);
        this.mViewInfoStore.getClass();
        do {
        } while (ViewInfoStore$InfoRecord.sPool.acquire() != null);
        GapWorker gapWorker = this.mGapWorker;
        if (gapWorker != null) {
            gapWorker.mRecyclerViews.remove(this);
            this.mGapWorker = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.mItemDecorations;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ItemDecoration) arrayList.get(i)).onDraw(canvas, this);
        }
    }

    public final void onEnterLayoutOrScroll() {
        this.mLayoutOrScrollCounter++;
    }

    public final void onExitLayoutOrScroll(boolean z) {
        int i;
        AccessibilityManager accessibilityManager;
        int i2 = this.mLayoutOrScrollCounter - 1;
        this.mLayoutOrScrollCounter = i2;
        if (i2 < 1) {
            this.mLayoutOrScrollCounter = 0;
            if (z) {
                int i3 = this.mEatenAccessibilityChangeFlags;
                this.mEatenAccessibilityChangeFlags = 0;
                if (i3 != 0 && (accessibilityManager = this.mAccessibilityManager) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(2048);
                    AccessibilityEventCompat$Api19Impl.setContentChangeTypes(obtain, i3);
                    sendAccessibilityEventUnchecked(obtain);
                }
                ArrayList arrayList = this.mPendingAccessibilityImportanceChange;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ViewHolder viewHolder = (ViewHolder) arrayList.get(size);
                    if (viewHolder.itemView.getParent() == this && !viewHolder.shouldIgnore() && (i = viewHolder.mPendingAccessibilityState) != -1) {
                        View view = viewHolder.itemView;
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        ViewCompat.Api16Impl.setImportantForAccessibility(view, i);
                        viewHolder.mPendingAccessibilityState = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float f2;
        if (this.mLayout != null && !this.mLayoutSuppressed && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                if (this.mLayout.canScrollVertically()) {
                    f = -motionEvent.getAxisValue(9);
                } else {
                    f = 0.0f;
                }
                if (this.mLayout.canScrollHorizontally()) {
                    f2 = motionEvent.getAxisValue(10);
                    if (f == 0.0f || f2 != 0.0f) {
                        scrollByInternal((int) (f2 * this.mScaledHorizontalScrollFactor), (int) (f * this.mScaledVerticalScrollFactor), motionEvent);
                    }
                }
                f2 = 0.0f;
                if (f == 0.0f) {
                }
                scrollByInternal((int) (f2 * this.mScaledHorizontalScrollFactor), (int) (f * this.mScaledVerticalScrollFactor), motionEvent);
            } else {
                if ((motionEvent.getSource() & 4194304) != 0) {
                    float axisValue = motionEvent.getAxisValue(26);
                    if (this.mLayout.canScrollVertically()) {
                        f = -axisValue;
                        f2 = 0.0f;
                        if (f == 0.0f) {
                        }
                        scrollByInternal((int) (f2 * this.mScaledHorizontalScrollFactor), (int) (f * this.mScaledVerticalScrollFactor), motionEvent);
                    } else if (this.mLayout.canScrollHorizontally()) {
                        f2 = axisValue;
                        f = 0.0f;
                        if (f == 0.0f) {
                        }
                        scrollByInternal((int) (f2 * this.mScaledHorizontalScrollFactor), (int) (f * this.mScaledVerticalScrollFactor), motionEvent);
                    }
                }
                f = 0.0f;
                f2 = 0.0f;
                if (f == 0.0f) {
                }
                scrollByInternal((int) (f2 * this.mScaledHorizontalScrollFactor), (int) (f * this.mScaledVerticalScrollFactor), motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!this.mLayoutSuppressed) {
            this.mInterceptingOnItemTouchListener = null;
            if (findInterceptingOnItemTouchListener(motionEvent)) {
                resetScroll();
                setScrollState(0);
                return true;
            }
            LayoutManager layoutManager = this.mLayout;
            if (layoutManager != null) {
                boolean canScrollHorizontally = layoutManager.canScrollHorizontally();
                boolean canScrollVertically = this.mLayout.canScrollVertically();
                if (this.mVelocityTracker == null) {
                    this.mVelocityTracker = VelocityTracker.obtain();
                }
                this.mVelocityTracker.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked != 3) {
                                if (actionMasked != 5) {
                                    if (actionMasked == 6) {
                                        onPointerUp(motionEvent);
                                    }
                                } else {
                                    this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
                                    int x = (int) (motionEvent.getX(actionIndex) + 0.5f);
                                    this.mLastTouchX = x;
                                    this.mInitialTouchX = x;
                                    int y = (int) (motionEvent.getY(actionIndex) + 0.5f);
                                    this.mLastTouchY = y;
                                    this.mInitialTouchY = y;
                                }
                            } else {
                                resetScroll();
                                setScrollState(0);
                            }
                        } else {
                            int findPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                            if (findPointerIndex < 0) {
                                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                                return false;
                            }
                            int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                            int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                            if (this.mScrollState != 1) {
                                int i = x2 - this.mInitialTouchX;
                                int i2 = y2 - this.mInitialTouchY;
                                int i3 = this.mTouchSlop;
                                if (canScrollHorizontally != 0 && Math.abs(i) > i3) {
                                    this.mLastTouchX = x2;
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (canScrollVertically && Math.abs(i2) > i3) {
                                    this.mLastTouchY = y2;
                                    z = true;
                                }
                                if (z) {
                                    setScrollState(1);
                                }
                            }
                        }
                    } else {
                        this.mVelocityTracker.clear();
                        getScrollingChildHelper().stopNestedScroll(0);
                    }
                } else {
                    if (this.mIgnoreMotionEventTillDown) {
                        this.mIgnoreMotionEventTillDown = false;
                    }
                    this.mScrollPointerId = motionEvent.getPointerId(0);
                    int x3 = (int) (motionEvent.getX() + 0.5f);
                    this.mLastTouchX = x3;
                    this.mInitialTouchX = x3;
                    int y3 = (int) (motionEvent.getY() + 0.5f);
                    this.mLastTouchY = y3;
                    this.mInitialTouchY = y3;
                    if (this.mScrollState == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        getScrollingChildHelper().stopNestedScroll(1);
                    }
                    int[] iArr = this.mNestedOffsets;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i4 = canScrollHorizontally;
                    if (canScrollVertically) {
                        i4 = (canScrollHorizontally ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().startNestedScroll(i4, 0);
                }
                if (this.mScrollState == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = TraceCompat.$r8$clinit;
        TraceCompat.Api18Impl.beginSection("RV OnLayout");
        dispatchLayout();
        TraceCompat.Api18Impl.endSection();
        this.mFirstLayoutComplete = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager == null) {
            defaultOnMeasure(i, i2);
            return;
        }
        boolean isAutoMeasureEnabled = layoutManager.isAutoMeasureEnabled();
        State state = this.mState;
        if (isAutoMeasureEnabled) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.mLayout.mRecyclerView.defaultOnMeasure(i, i2);
            if ((mode != 1073741824 || mode2 != 1073741824) && this.mAdapter != null) {
                if (state.mLayoutStep == 1) {
                    dispatchLayoutStep1();
                }
                this.mLayout.setMeasureSpecs(i, i2);
                state.mIsMeasuring = true;
                dispatchLayoutStep2();
                this.mLayout.setMeasuredDimensionFromChildren(i, i2);
                if (this.mLayout.shouldMeasureTwice()) {
                    this.mLayout.setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                    state.mIsMeasuring = true;
                    dispatchLayoutStep2();
                    this.mLayout.setMeasuredDimensionFromChildren(i, i2);
                    return;
                }
                return;
            }
            return;
        }
        if (this.mHasFixedSize) {
            this.mLayout.mRecyclerView.defaultOnMeasure(i, i2);
            return;
        }
        if (this.mAdapterUpdateDuringMeasure) {
            startInterceptRequestLayout();
            onEnterLayoutOrScroll();
            processAdapterUpdatesAndSetAnimationFlags();
            onExitLayoutOrScroll(true);
            if (state.mRunPredictiveAnimations) {
                state.mInPreLayout = true;
            } else {
                this.mAdapterHelper.consumeUpdatesInOnePass();
                state.mInPreLayout = false;
            }
            this.mAdapterUpdateDuringMeasure = false;
            stopInterceptRequestLayout(false);
        } else if (state.mRunPredictiveAnimations) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        ActionMode actionMode = this.mAdapter;
        if (actionMode != null) {
            state.mItemCount = actionMode.getItemCount();
        } else {
            state.mItemCount = 0;
        }
        startInterceptRequestLayout();
        this.mLayout.mRecyclerView.defaultOnMeasure(i, i2);
        stopInterceptRequestLayout(false);
        state.mInPreLayout = false;
    }

    public final void onPointerUp(MotionEvent motionEvent) {
        int i;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mScrollPointerId) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.mScrollPointerId = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.mLastTouchX = x;
            this.mInitialTouchX = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.mLastTouchY = y;
            this.mInitialTouchY = y;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (isComputingLayout()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.mPendingSavedState = savedState;
        super.onRestoreInstanceState(savedState.mSuperState);
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager != null && (parcelable2 = this.mPendingSavedState.mLayoutState) != null) {
            layoutManager.onRestoreInstanceState(parcelable2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.os.Parcelable, androidx.recyclerview.widget.RecyclerView$SavedState, androidx.customview.view.AbsSavedState] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? absSavedState = new AbsSavedState(super.onSaveInstanceState());
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            absSavedState.mLayoutState = savedState.mLayoutState;
            return absSavedState;
        }
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager != null) {
            absSavedState.mLayoutState = layoutManager.onSaveInstanceState();
            return absSavedState;
        }
        absSavedState.mLayoutState = null;
        return absSavedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        this.mBottomGlow = null;
        this.mTopGlow = null;
        this.mRightGlow = null;
        this.mLeftGlow = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:195:0x03fb, code lost:
    
        if (r3 < r7) goto L470;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x020a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        float f;
        float f2;
        boolean z2;
        int i;
        int i2;
        int i3;
        RecyclerView recyclerView;
        LayoutManager layoutManager;
        int i4;
        boolean z3;
        LinearSmoothScroller linearSmoothScroller;
        float f3;
        EmojiCompat.Config config;
        boolean z4;
        boolean z5;
        int i5;
        int i6;
        PointF computeScrollVectorForPosition;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z6;
        int i11 = 0;
        if (!this.mLayoutSuppressed && !this.mIgnoreMotionEventTillDown) {
            FastScroller fastScroller = this.mInterceptingOnItemTouchListener;
            if (fastScroller == null) {
                if (motionEvent.getAction() == 0) {
                    z = false;
                } else {
                    z = findInterceptingOnItemTouchListener(motionEvent);
                }
            } else {
                int i12 = fastScroller.mMargin;
                if (fastScroller.mState != 0) {
                    if (motionEvent.getAction() == 0) {
                        boolean isPointInsideVerticalThumb = fastScroller.isPointInsideVerticalThumb(motionEvent.getX(), motionEvent.getY());
                        boolean isPointInsideHorizontalThumb = fastScroller.isPointInsideHorizontalThumb(motionEvent.getX(), motionEvent.getY());
                        if (isPointInsideVerticalThumb || isPointInsideHorizontalThumb) {
                            if (isPointInsideHorizontalThumb) {
                                fastScroller.mDragState = 1;
                                fastScroller.mHorizontalDragX = (int) motionEvent.getX();
                            } else if (isPointInsideVerticalThumb) {
                                fastScroller.mDragState = 2;
                                fastScroller.mVerticalDragY = (int) motionEvent.getY();
                            }
                            fastScroller.setState(2);
                        }
                    } else if (motionEvent.getAction() == 1 && fastScroller.mState == 2) {
                        fastScroller.mVerticalDragY = 0.0f;
                        fastScroller.mHorizontalDragX = 0.0f;
                        fastScroller.setState(1);
                        fastScroller.mDragState = 0;
                    } else if (motionEvent.getAction() == 2 && fastScroller.mState == 2) {
                        fastScroller.show();
                        if (fastScroller.mDragState == 1) {
                            float x = motionEvent.getX();
                            int[] iArr = fastScroller.mHorizontalRange;
                            iArr[0] = i12;
                            int i13 = fastScroller.mRecyclerViewWidth - i12;
                            iArr[1] = i13;
                            float max = Math.max(i12, Math.min(i13, x));
                            if (Math.abs(fastScroller.mHorizontalThumbCenterX - max) >= 2.0f) {
                                int scrollTo = FastScroller.scrollTo(fastScroller.mHorizontalDragX, max, iArr, fastScroller.mRecyclerView.computeHorizontalScrollRange(), fastScroller.mRecyclerView.computeHorizontalScrollOffset(), fastScroller.mRecyclerViewWidth);
                                if (scrollTo != 0) {
                                    fastScroller.mRecyclerView.scrollBy(scrollTo, 0);
                                }
                                fastScroller.mHorizontalDragX = max;
                            }
                        }
                        if (fastScroller.mDragState == 2) {
                            float y = motionEvent.getY();
                            int[] iArr2 = fastScroller.mVerticalRange;
                            iArr2[0] = i12;
                            int i14 = fastScroller.mRecyclerViewHeight - i12;
                            iArr2[1] = i14;
                            float max2 = Math.max(i12, Math.min(i14, y));
                            if (Math.abs(fastScroller.mVerticalThumbCenterY - max2) >= 2.0f) {
                                int scrollTo2 = FastScroller.scrollTo(fastScroller.mVerticalDragY, max2, iArr2, fastScroller.mRecyclerView.computeVerticalScrollRange(), fastScroller.mRecyclerView.computeVerticalScrollOffset(), fastScroller.mRecyclerViewHeight);
                                if (scrollTo2 != 0) {
                                    fastScroller.mRecyclerView.scrollBy(0, scrollTo2);
                                }
                                fastScroller.mVerticalDragY = max2;
                            }
                        }
                    }
                }
                int action = motionEvent.getAction();
                if (action == 3 || action == 1) {
                    this.mInterceptingOnItemTouchListener = null;
                }
                z = true;
            }
            if (z) {
                resetScroll();
                setScrollState(0);
                return true;
            }
            LayoutManager layoutManager2 = this.mLayout;
            if (layoutManager2 != null) {
                boolean canScrollHorizontally = layoutManager2.canScrollHorizontally();
                boolean canScrollVertically = this.mLayout.canScrollVertically();
                if (this.mVelocityTracker == null) {
                    this.mVelocityTracker = VelocityTracker.obtain();
                }
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                int[] iArr3 = this.mNestedOffsets;
                if (actionMasked == 0) {
                    iArr3[1] = 0;
                    iArr3[0] = 0;
                }
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.offsetLocation(iArr3[0], iArr3[1]);
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked != 3) {
                                if (actionMasked != 5) {
                                    if (actionMasked == 6) {
                                        onPointerUp(motionEvent);
                                    }
                                } else {
                                    this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
                                    int x2 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                                    this.mLastTouchX = x2;
                                    this.mInitialTouchX = x2;
                                    int y2 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                                    this.mLastTouchY = y2;
                                    this.mInitialTouchY = y2;
                                }
                            } else {
                                resetScroll();
                                setScrollState(0);
                            }
                        } else {
                            int findPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                            if (findPointerIndex < 0) {
                                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                                return false;
                            }
                            int x3 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                            int y3 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                            int i15 = this.mLastTouchX - x3;
                            int i16 = this.mLastTouchY - y3;
                            if (this.mScrollState != 1) {
                                int i17 = this.mTouchSlop;
                                if (canScrollHorizontally != 0) {
                                    if (i15 > 0) {
                                        i15 = Math.max(0, i15 - i17);
                                    } else {
                                        i15 = Math.min(0, i15 + i17);
                                    }
                                    if (i15 != 0) {
                                        z6 = true;
                                        if (canScrollVertically) {
                                            if (i16 > 0) {
                                                i16 = Math.max(0, i16 - i17);
                                            } else {
                                                i16 = Math.min(0, i16 + i17);
                                            }
                                            if (i16 != 0) {
                                                z6 = true;
                                            }
                                        }
                                        if (z6) {
                                            setScrollState(1);
                                        }
                                    }
                                }
                                z6 = false;
                                if (canScrollVertically) {
                                }
                                if (z6) {
                                }
                            }
                            if (this.mScrollState == 1) {
                                int[] iArr4 = this.mReusableIntPair;
                                iArr4[0] = 0;
                                iArr4[1] = 0;
                                if (canScrollHorizontally != 0) {
                                    i8 = i15;
                                } else {
                                    i8 = 0;
                                }
                                if (canScrollVertically) {
                                    i9 = i16;
                                } else {
                                    i9 = 0;
                                }
                                boolean dispatchNestedPreScroll = getScrollingChildHelper().dispatchNestedPreScroll(i8, i9, 0, iArr4, this.mScrollOffset);
                                int[] iArr5 = this.mScrollOffset;
                                if (dispatchNestedPreScroll) {
                                    i15 -= iArr4[0];
                                    i16 -= iArr4[1];
                                    iArr3[0] = iArr3[0] + iArr5[0];
                                    iArr3[1] = iArr3[1] + iArr5[1];
                                    getParent().requestDisallowInterceptTouchEvent(true);
                                }
                                this.mLastTouchX = x3 - iArr5[0];
                                this.mLastTouchY = y3 - iArr5[1];
                                if (canScrollHorizontally != 0) {
                                    i10 = i15;
                                } else {
                                    i10 = 0;
                                }
                                if (canScrollVertically) {
                                    i11 = i16;
                                }
                                if (scrollByInternal(i10, i11, motionEvent)) {
                                    getParent().requestDisallowInterceptTouchEvent(true);
                                }
                                GapWorker gapWorker = this.mGapWorker;
                                if (gapWorker != null && (i15 != 0 || i16 != 0)) {
                                    gapWorker.postFromTraversal(this, i15, i16);
                                }
                            }
                        }
                    } else {
                        this.mVelocityTracker.addMovement(obtain);
                        VelocityTracker velocityTracker = this.mVelocityTracker;
                        int i18 = this.mMaxFlingVelocity;
                        velocityTracker.computeCurrentVelocity(1000, i18);
                        if (canScrollHorizontally != 0) {
                            f = -this.mVelocityTracker.getXVelocity(this.mScrollPointerId);
                        } else {
                            f = 0.0f;
                        }
                        if (canScrollVertically) {
                            f2 = -this.mVelocityTracker.getYVelocity(this.mScrollPointerId);
                        } else {
                            f2 = 0.0f;
                        }
                        if (f != 0.0f || f2 != 0.0f) {
                            int i19 = (int) f;
                            int i20 = (int) f2;
                            LayoutManager layoutManager3 = this.mLayout;
                            if (layoutManager3 == null) {
                                Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                            } else if (!this.mLayoutSuppressed) {
                                boolean canScrollHorizontally2 = layoutManager3.canScrollHorizontally();
                                boolean canScrollVertically2 = this.mLayout.canScrollVertically();
                                int i21 = this.mMinFlingVelocity;
                                if (canScrollHorizontally2 == 0 || Math.abs(i19) < i21) {
                                    i19 = 0;
                                }
                                if (!canScrollVertically2 || Math.abs(i20) < i21) {
                                    i20 = 0;
                                }
                                if (i19 != 0 || i20 != 0) {
                                    float f4 = i19;
                                    float f5 = i20;
                                    if (!dispatchNestedPreFling(f4, f5)) {
                                        if (canScrollHorizontally2 == 0 && !canScrollVertically2) {
                                            z2 = false;
                                        } else {
                                            z2 = true;
                                        }
                                        dispatchNestedFling(f4, f5, z2);
                                        final MetadataRepo metadataRepo = this.mOnFlingListener;
                                        if (metadataRepo != null && (layoutManager = (recyclerView = (RecyclerView) metadataRepo.mMetadataList).mLayout) != 0 && recyclerView.mAdapter != null && ((Math.abs(i20) > (i4 = recyclerView.mMinFlingVelocity) || Math.abs(i19) > i4) && ((z3 = layoutManager instanceof RecyclerView$SmoothScroller$ScrollVectorProvider)))) {
                                            if (!z3) {
                                                f3 = 0.0f;
                                                linearSmoothScroller = null;
                                            } else {
                                                f3 = 0.0f;
                                                linearSmoothScroller = new LinearSmoothScroller(((RecyclerView) metadataRepo.mMetadataList).getContext()) { // from class: androidx.recyclerview.widget.PagerSnapHelper$1
                                                    @Override // androidx.recyclerview.widget.LinearSmoothScroller
                                                    public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                                                        return 100.0f / displayMetrics.densityDpi;
                                                    }

                                                    @Override // androidx.recyclerview.widget.LinearSmoothScroller
                                                    public final int calculateTimeForScrolling(int i22) {
                                                        return Math.min(100, super.calculateTimeForScrolling(i22));
                                                    }

                                                    @Override // androidx.recyclerview.widget.LinearSmoothScroller
                                                    public final void onTargetFound(View view, RecyclerView$SmoothScroller$Action recyclerView$SmoothScroller$Action) {
                                                        MetadataRepo metadataRepo2 = MetadataRepo.this;
                                                        int[] calculateDistanceToFinalSnap = metadataRepo2.calculateDistanceToFinalSnap(((RecyclerView) metadataRepo2.mMetadataList).mLayout, view);
                                                        int i22 = calculateDistanceToFinalSnap[0];
                                                        int i23 = calculateDistanceToFinalSnap[1];
                                                        int ceil = (int) Math.ceil(calculateTimeForScrolling(Math.max(Math.abs(i22), Math.abs(i23))) / 0.3356d);
                                                        if (ceil > 0) {
                                                            recyclerView$SmoothScroller$Action.mDx = i22;
                                                            recyclerView$SmoothScroller$Action.mDy = i23;
                                                            recyclerView$SmoothScroller$Action.mDuration = ceil;
                                                            recyclerView$SmoothScroller$Action.mInterpolator = this.mDecelerateInterpolator;
                                                            recyclerView$SmoothScroller$Action.mChanged = true;
                                                        }
                                                    }
                                                };
                                            }
                                            if (linearSmoothScroller != null) {
                                                int itemCount = layoutManager.getItemCount();
                                                if (itemCount != 0) {
                                                    if (layoutManager.canScrollVertically()) {
                                                        config = metadataRepo.getVerticalHelper(layoutManager);
                                                    } else if (layoutManager.canScrollHorizontally()) {
                                                        config = metadataRepo.getHorizontalHelper(layoutManager);
                                                    } else {
                                                        config = null;
                                                    }
                                                    if (config != null) {
                                                        int childCount = layoutManager.getChildCount();
                                                        int i22 = Integer.MIN_VALUE;
                                                        int i23 = Integer.MAX_VALUE;
                                                        View view = null;
                                                        View view2 = null;
                                                        i2 = 1;
                                                        int i24 = 0;
                                                        int i25 = canScrollHorizontally2;
                                                        while (i24 < childCount) {
                                                            int i26 = i25;
                                                            View childAt = layoutManager.getChildAt(i24);
                                                            if (childAt == null) {
                                                                i7 = childCount;
                                                            } else {
                                                                i7 = childCount;
                                                                int distanceToCenter = MetadataRepo.distanceToCenter(childAt, config);
                                                                if (distanceToCenter <= 0 && distanceToCenter > i22) {
                                                                    view2 = childAt;
                                                                    i22 = distanceToCenter;
                                                                }
                                                                if (distanceToCenter >= 0 && distanceToCenter < i23) {
                                                                    view = childAt;
                                                                    i23 = distanceToCenter;
                                                                }
                                                            }
                                                            i24++;
                                                            i25 = i26;
                                                            childCount = i7;
                                                        }
                                                        i = i25;
                                                        if (!layoutManager.canScrollHorizontally() ? i20 > 0 : i19 > 0) {
                                                            z4 = true;
                                                        } else {
                                                            z4 = false;
                                                        }
                                                        if (z4 && view != null) {
                                                            i6 = LayoutManager.getPosition(view);
                                                        } else if (!z4 && view2 != null) {
                                                            i6 = LayoutManager.getPosition(view2);
                                                        } else {
                                                            if (z4) {
                                                                view = view2;
                                                            }
                                                            if (view != null) {
                                                                int position = LayoutManager.getPosition(view);
                                                                int itemCount2 = layoutManager.getItemCount();
                                                                if (!z3 || (computeScrollVectorForPosition = ((RecyclerView$SmoothScroller$ScrollVectorProvider) layoutManager).computeScrollVectorForPosition(itemCount2 - 1)) == null || (computeScrollVectorForPosition.x >= f3 && computeScrollVectorForPosition.y >= f3)) {
                                                                    z5 = false;
                                                                } else {
                                                                    z5 = true;
                                                                }
                                                                if (z5 == z4) {
                                                                    i5 = -1;
                                                                } else {
                                                                    i5 = 1;
                                                                }
                                                                i6 = i5 + position;
                                                                if (i6 >= 0) {
                                                                }
                                                            }
                                                            i6 = -1;
                                                        }
                                                        if (i6 != -1) {
                                                            linearSmoothScroller.mTargetPosition = i6;
                                                            layoutManager.startSmoothScroll(linearSmoothScroller);
                                                            resetScroll();
                                                            obtain.recycle();
                                                            return true;
                                                        }
                                                        if (z2) {
                                                            if (canScrollVertically2) {
                                                                i3 = i | 2;
                                                            } else {
                                                                i3 = i;
                                                            }
                                                            getScrollingChildHelper().startNestedScroll(i3, i2);
                                                            int i27 = -i18;
                                                            int max3 = Math.max(i27, Math.min(i19, i18));
                                                            int max4 = Math.max(i27, Math.min(i20, i18));
                                                            ViewFlinger viewFlinger = this.mViewFlinger;
                                                            RecyclerView recyclerView2 = RecyclerView.this;
                                                            recyclerView2.setScrollState(2);
                                                            viewFlinger.mLastFlingY = 0;
                                                            viewFlinger.mLastFlingX = 0;
                                                            Interpolator interpolator = viewFlinger.mInterpolator;
                                                            ViewDragHelper.AnonymousClass1 anonymousClass1 = sQuinticInterpolator;
                                                            if (interpolator != anonymousClass1) {
                                                                viewFlinger.mInterpolator = anonymousClass1;
                                                                viewFlinger.mOverScroller = new OverScroller(recyclerView2.getContext(), anonymousClass1);
                                                            }
                                                            viewFlinger.mOverScroller.fling(0, 0, max3, max4, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                            viewFlinger.postOnAnimation();
                                                            resetScroll();
                                                            obtain.recycle();
                                                            return true;
                                                        }
                                                    }
                                                }
                                                i = canScrollHorizontally2 ? 1 : 0;
                                                i2 = 1;
                                                i6 = -1;
                                                if (i6 != -1) {
                                                }
                                                if (z2) {
                                                }
                                            }
                                        }
                                        i = canScrollHorizontally2 ? 1 : 0;
                                        i2 = 1;
                                        if (z2) {
                                        }
                                    }
                                }
                            }
                            i11 = 0;
                        }
                        setScrollState(i11);
                        resetScroll();
                        obtain.recycle();
                        return true;
                    }
                } else {
                    this.mScrollPointerId = motionEvent.getPointerId(0);
                    int x4 = (int) (motionEvent.getX() + 0.5f);
                    this.mLastTouchX = x4;
                    this.mInitialTouchX = x4;
                    int y4 = (int) (motionEvent.getY() + 0.5f);
                    this.mLastTouchY = y4;
                    this.mInitialTouchY = y4;
                    int i28 = canScrollHorizontally;
                    if (canScrollVertically) {
                        i28 = (canScrollHorizontally ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().startNestedScroll(i28, 0);
                }
                this.mVelocityTracker.addMovement(obtain);
                obtain.recycle();
                return true;
            }
        }
        return false;
    }

    public final void postAnimationRunner() {
        if (!this.mPostedAnimatorRunner && this.mIsAttached) {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            ViewCompat.Api16Impl.postOnAnimation(this, this.mItemAnimatorRunner);
            this.mPostedAnimatorRunner = true;
        }
    }

    public final void processAdapterUpdatesAndSetAnimationFlags() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if (this.mDataSetHasChangedAfterLayout) {
            AdapterHelper adapterHelper = this.mAdapterHelper;
            adapterHelper.recycleUpdateOpsAndClearList((ArrayList) adapterHelper.mPendingUpdates);
            adapterHelper.recycleUpdateOpsAndClearList((ArrayList) adapterHelper.mPostponedList);
            adapterHelper.mExistingUpdateTypes = 0;
            if (this.mDispatchItemsChangedEvent) {
                this.mLayout.onItemsChanged();
            }
        }
        DefaultItemAnimator defaultItemAnimator = this.mItemAnimator;
        if (defaultItemAnimator != null && this.mLayout.supportsPredictiveItemAnimations()) {
            this.mAdapterHelper.preProcess();
        } else {
            this.mAdapterHelper.consumeUpdatesInOnePass();
        }
        if (!this.mItemsAddedOrRemoved && !this.mItemsChanged) {
            z = false;
        } else {
            z = true;
        }
        if (this.mFirstLayoutComplete && defaultItemAnimator != null && (((z3 = this.mDataSetHasChangedAfterLayout) || z || this.mLayout.mRequestedSimpleAnimations) && (!z3 || this.mAdapter.mTitleOptionalHint))) {
            z2 = true;
        } else {
            z2 = false;
        }
        State state = this.mState;
        state.mRunSimpleAnimations = z2;
        if (z2 && z && !this.mDataSetHasChangedAfterLayout && defaultItemAnimator != null && this.mLayout.supportsPredictiveItemAnimations()) {
            z4 = true;
        }
        state.mRunPredictiveAnimations = z4;
    }

    public final void processDataSetCompletelyChanged(boolean z) {
        this.mDispatchItemsChangedEvent = z | this.mDispatchItemsChangedEvent;
        this.mDataSetHasChangedAfterLayout = true;
        int unfilteredChildCount = this.mChildHelper.getUnfilteredChildCount();
        for (int i = 0; i < unfilteredChildCount; i++) {
            ViewHolder childViewHolderInt = getChildViewHolderInt(this.mChildHelper.getUnfilteredChildAt(i));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.addFlags(6);
            }
        }
        markItemDecorInsetsDirty();
        Recycler recycler = this.mRecycler;
        ArrayList arrayList = recycler.mCachedViews;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ViewHolder viewHolder = (ViewHolder) arrayList.get(i2);
            if (viewHolder != null) {
                viewHolder.addFlags(6);
                viewHolder.addFlags(1024);
            }
        }
        ActionMode actionMode = RecyclerView.this.mAdapter;
        if (actionMode != null && actionMode.mTitleOptionalHint) {
            return;
        }
        recycler.recycleAndClearCachedViews();
    }

    public final void recordAnimationInfoIfBouncedHiddenView(ViewHolder viewHolder, Version.ECB ecb) {
        viewHolder.mFlags &= -8193;
        boolean z = this.mState.mTrackOldChangeHolders;
        KeyPair keyPair = this.mViewInfoStore;
        if (z && viewHolder.isUpdated() && !viewHolder.isRemoved() && !viewHolder.shouldIgnore()) {
            ((LongSparseArray) keyPair.publicKey).put(getChangedHolderKey(viewHolder), viewHolder);
        }
        SimpleArrayMap simpleArrayMap = (SimpleArrayMap) keyPair.privateKey;
        ViewInfoStore$InfoRecord viewInfoStore$InfoRecord = (ViewInfoStore$InfoRecord) simpleArrayMap.get(viewHolder);
        if (viewInfoStore$InfoRecord == null) {
            viewInfoStore$InfoRecord = ViewInfoStore$InfoRecord.obtain();
            simpleArrayMap.put(viewHolder, viewInfoStore$InfoRecord);
        }
        viewInfoStore$InfoRecord.preInfo = ecb;
        viewInfoStore$InfoRecord.flags |= 4;
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        ViewHolder childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (childViewHolderInt.isTmpDetached()) {
                childViewHolderInt.mFlags &= -257;
            } else if (!childViewHolderInt.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + childViewHolderInt + exceptionLabel());
            }
        }
        view.clearAnimation();
        getChildViewHolderInt(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        LinearSmoothScroller linearSmoothScroller = this.mLayout.mSmoothScroller;
        if ((linearSmoothScroller == null || !linearSmoothScroller.mRunning) && !isComputingLayout() && view2 != null) {
            requestChildOnScreen(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    public final void requestChildOnScreen(View view, View view2) {
        View view3;
        boolean z;
        if (view2 != null) {
            view3 = view2;
        } else {
            view3 = view;
        }
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.mTempRect;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            if (!layoutParams2.mInsetsDirty) {
                Rect rect2 = layoutParams2.mDecorInsets;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        LayoutManager layoutManager = this.mLayout;
        boolean z2 = !this.mFirstLayoutComplete;
        if (view2 == null) {
            z = true;
        } else {
            z = false;
        }
        layoutManager.requestChildRectangleOnScreen(this, view, this.mTempRect, z2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.mLayout.requestChildRectangleOnScreen(this, view, rect, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ArrayList arrayList = this.mOnItemTouchListeners;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((FastScroller) arrayList.get(i)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.mInterceptRequestLayoutDepth == 0 && !this.mLayoutSuppressed) {
            super.requestLayout();
        } else {
            this.mLayoutWasDefered = true;
        }
    }

    public final void resetScroll() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean z = false;
        getScrollingChildHelper().stopNestedScroll(0);
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = this.mLeftGlow.isFinished();
        }
        EdgeEffect edgeEffect2 = this.mTopGlow;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mRightGlow;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z |= this.mBottomGlow.isFinished();
        }
        if (z) {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            ViewCompat.Api16Impl.postInvalidateOnAnimation(this);
        }
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (!this.mLayoutSuppressed) {
            boolean canScrollHorizontally = layoutManager.canScrollHorizontally();
            boolean canScrollVertically = this.mLayout.canScrollVertically();
            if (!canScrollHorizontally && !canScrollVertically) {
                return;
            }
            if (!canScrollHorizontally) {
                i = 0;
            }
            if (!canScrollVertically) {
                i2 = 0;
            }
            scrollByInternal(i, i2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean scrollByInternal(int i, int i2, MotionEvent motionEvent) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        float f;
        boolean z2;
        consumePendingUpdateOperations();
        ActionMode actionMode = this.mAdapter;
        int[] iArr = this.mReusableIntPair;
        if (actionMode != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            scrollStep(i, i2, iArr);
            int i7 = iArr[0];
            int i8 = iArr[1];
            i5 = i - i7;
            i6 = i2 - i8;
            i3 = i7;
            i4 = i8;
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        }
        if (!this.mItemDecorations.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        getScrollingChildHelper().dispatchNestedScrollInternal(i3, i4, i5, i6, this.mScrollOffset, 0, iArr);
        int i9 = iArr[0];
        int i10 = i5 - i9;
        int i11 = iArr[1];
        int i12 = i6 - i11;
        if (i9 == 0 && i11 == 0) {
            z = false;
        } else {
            z = true;
        }
        int i13 = this.mLastTouchX;
        int[] iArr2 = this.mScrollOffset;
        int i14 = iArr2[0];
        this.mLastTouchX = i13 - i14;
        int i15 = this.mLastTouchY;
        int i16 = iArr2[1];
        this.mLastTouchY = i15 - i16;
        int[] iArr3 = this.mNestedOffsets;
        iArr3[0] = iArr3[0] + i14;
        iArr3[1] = iArr3[1] + i16;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && (motionEvent.getSource() & 8194) != 8194) {
                float x = motionEvent.getX();
                float f2 = i10;
                float y = motionEvent.getY();
                float f3 = i12;
                if (f2 < 0.0f) {
                    ensureLeftGlow();
                    f = 0.0f;
                    EdgeEffectCompat$Api21Impl.onPull(this.mLeftGlow, (-f2) / getWidth(), 1.0f - (y / getHeight()));
                } else {
                    f = 0.0f;
                    if (f2 > 0.0f) {
                        ensureRightGlow();
                        EdgeEffectCompat$Api21Impl.onPull(this.mRightGlow, f2 / getWidth(), y / getHeight());
                    } else {
                        z2 = false;
                        if (f3 >= f) {
                            ensureTopGlow();
                            EdgeEffectCompat$Api21Impl.onPull(this.mTopGlow, (-f3) / getHeight(), x / getWidth());
                        } else {
                            if (f3 > f) {
                                ensureBottomGlow();
                                EdgeEffectCompat$Api21Impl.onPull(this.mBottomGlow, f3 / getHeight(), 1.0f - (x / getWidth()));
                            }
                            if (!z2 || f2 != f || f3 != f) {
                                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                                ViewCompat.Api16Impl.postInvalidateOnAnimation(this);
                            }
                        }
                        z2 = true;
                        if (!z2) {
                        }
                        WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                        ViewCompat.Api16Impl.postInvalidateOnAnimation(this);
                    }
                }
                z2 = true;
                if (f3 >= f) {
                }
                z2 = true;
                if (!z2) {
                }
                WeakHashMap weakHashMap22 = ViewCompat.sViewPropertyAnimatorMap;
                ViewCompat.Api16Impl.postInvalidateOnAnimation(this);
            }
            considerReleasingGlowsOnScroll(i, i2);
        }
        if (i3 != 0 || i4 != 0) {
            dispatchOnScrolled(i3, i4);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        if (z || i3 != 0 || i4 != 0) {
            return true;
        }
        return false;
    }

    public final void scrollStep(int i, int i2, int[] iArr) {
        int i3;
        int i4;
        ViewHolder viewHolder;
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        int i5 = TraceCompat.$r8$clinit;
        TraceCompat.Api18Impl.beginSection("RV Scroll");
        State state = this.mState;
        fillRemainingScrollValues(state);
        Recycler recycler = this.mRecycler;
        if (i != 0) {
            i3 = this.mLayout.scrollHorizontallyBy(i, recycler, state);
        } else {
            i3 = 0;
        }
        if (i2 != 0) {
            i4 = this.mLayout.scrollVerticallyBy(i2, recycler, state);
        } else {
            i4 = 0;
        }
        TraceCompat.Api18Impl.endSection();
        MenuHostHelper menuHostHelper = this.mChildHelper;
        int childCount = menuHostHelper.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = menuHostHelper.getChildAt(i6);
            ViewHolder childViewHolder = getChildViewHolder(childAt);
            if (childViewHolder != null && (viewHolder = childViewHolder.mShadowingHolder) != null) {
                View view = viewHolder.itemView;
                int left = childAt.getLeft();
                int top = childAt.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        onExitLayoutOrScroll(true);
        stopInterceptRequestLayout(false);
        if (iArr != null) {
            iArr[0] = i3;
            iArr[1] = i4;
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    public final void scrollToPosition(int i) {
        LinearSmoothScroller linearSmoothScroller;
        if (this.mLayoutSuppressed) {
            return;
        }
        setScrollState(0);
        ViewFlinger viewFlinger = this.mViewFlinger;
        RecyclerView.this.removeCallbacks(viewFlinger);
        viewFlinger.mOverScroller.abortAnimation();
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager != null && (linearSmoothScroller = layoutManager.mSmoothScroller) != null) {
            linearSmoothScroller.stop();
        }
        LayoutManager layoutManager2 = this.mLayout;
        if (layoutManager2 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            layoutManager2.scrollToPosition(i);
            awakenScrollBars();
        }
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        int i;
        if (isComputingLayout()) {
            int i2 = 0;
            if (accessibilityEvent != null) {
                i = AccessibilityEventCompat$Api19Impl.getContentChangeTypes(accessibilityEvent);
            } else {
                i = 0;
            }
            if (i != 0) {
                i2 = i;
            }
            this.mEatenAccessibilityChangeFlags |= i2;
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public final void setAdapter(ActionMode actionMode) {
        suppressLayout(false);
        ActionMode actionMode2 = this.mAdapter;
        RecyclerViewDataObserver recyclerViewDataObserver = this.mObserver;
        if (actionMode2 != null) {
            ((AdapterDataObservable) actionMode2.mTag).unregisterObserver(recyclerViewDataObserver);
            this.mAdapter.getClass();
        }
        DefaultItemAnimator defaultItemAnimator = this.mItemAnimator;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.endAnimations();
        }
        LayoutManager layoutManager = this.mLayout;
        Recycler recycler = this.mRecycler;
        if (layoutManager != null) {
            layoutManager.removeAndRecycleAllViews(recycler);
            this.mLayout.removeAndRecycleScrapInt(recycler);
        }
        recycler.mAttachedScrap.clear();
        recycler.recycleAndClearCachedViews();
        AdapterHelper adapterHelper = this.mAdapterHelper;
        adapterHelper.recycleUpdateOpsAndClearList((ArrayList) adapterHelper.mPendingUpdates);
        adapterHelper.recycleUpdateOpsAndClearList((ArrayList) adapterHelper.mPostponedList);
        adapterHelper.mExistingUpdateTypes = 0;
        ActionMode actionMode3 = this.mAdapter;
        this.mAdapter = actionMode;
        if (actionMode != null) {
            ((AdapterDataObservable) actionMode.mTag).registerObserver(recyclerViewDataObserver);
        }
        ActionMode actionMode4 = this.mAdapter;
        recycler.mAttachedScrap.clear();
        recycler.recycleAndClearCachedViews();
        AlertDialog.Builder recycledViewPool = recycler.getRecycledViewPool();
        if (actionMode3 != null) {
            recycledViewPool.mTheme--;
        }
        if (recycledViewPool.mTheme == 0) {
            SparseArray sparseArray = (SparseArray) recycledViewPool.P;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((RecyclerView$RecycledViewPool$ScrapData) sparseArray.valueAt(i)).mScrapHeap.clear();
            }
        }
        if (actionMode4 != null) {
            recycledViewPool.mTheme++;
        }
        this.mState.mStructureChanged = true;
        processDataSetCompletelyChanged(false);
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public final void setClipToPadding(boolean z) {
        if (z != this.mClipToPadding) {
            this.mBottomGlow = null;
            this.mTopGlow = null;
            this.mRightGlow = null;
            this.mLeftGlow = null;
        }
        this.mClipToPadding = z;
        super.setClipToPadding(z);
        if (this.mFirstLayoutComplete) {
            requestLayout();
        }
    }

    public final void setLayoutManager(LayoutManager layoutManager) {
        LinearSmoothScroller linearSmoothScroller;
        if (layoutManager == this.mLayout) {
            return;
        }
        setScrollState(0);
        ViewFlinger viewFlinger = this.mViewFlinger;
        RecyclerView.this.removeCallbacks(viewFlinger);
        viewFlinger.mOverScroller.abortAnimation();
        LayoutManager layoutManager2 = this.mLayout;
        if (layoutManager2 != null && (linearSmoothScroller = layoutManager2.mSmoothScroller) != null) {
            linearSmoothScroller.stop();
        }
        LayoutManager layoutManager3 = this.mLayout;
        Recycler recycler = this.mRecycler;
        if (layoutManager3 != null) {
            DefaultItemAnimator defaultItemAnimator = this.mItemAnimator;
            if (defaultItemAnimator != null) {
                defaultItemAnimator.endAnimations();
            }
            this.mLayout.removeAndRecycleAllViews(recycler);
            this.mLayout.removeAndRecycleScrapInt(recycler);
            recycler.mAttachedScrap.clear();
            recycler.recycleAndClearCachedViews();
            if (this.mIsAttached) {
                LayoutManager layoutManager4 = this.mLayout;
                layoutManager4.mIsAttachedToWindow = false;
                layoutManager4.onDetachedFromWindow(this);
            }
            this.mLayout.setRecyclerView(null);
            this.mLayout = null;
        } else {
            recycler.mAttachedScrap.clear();
            recycler.recycleAndClearCachedViews();
        }
        MenuHostHelper menuHostHelper = this.mChildHelper;
        RecyclerView recyclerView = RecyclerView.this;
        ((ChildHelper$Bucket) menuHostHelper.mMenuProviders).reset();
        ArrayList arrayList = (ArrayList) menuHostHelper.mProviderToLifecycleContainers;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ViewHolder childViewHolderInt = getChildViewHolderInt((View) arrayList.get(size));
            if (childViewHolderInt != null) {
                int i = childViewHolderInt.mWasImportantForAccessibilityBeforeHidden;
                if (recyclerView.isComputingLayout()) {
                    childViewHolderInt.mPendingAccessibilityState = i;
                    recyclerView.mPendingAccessibilityImportanceChange.add(childViewHolderInt);
                } else {
                    View view = childViewHolderInt.itemView;
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    ViewCompat.Api16Impl.setImportantForAccessibility(view, i);
                }
                childViewHolderInt.mWasImportantForAccessibilityBeforeHidden = 0;
            }
            arrayList.remove(size);
        }
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            getChildViewHolderInt(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.mLayout = layoutManager;
        if (layoutManager != null) {
            if (layoutManager.mRecyclerView == null) {
                layoutManager.setRecyclerView(this);
                if (this.mIsAttached) {
                    LayoutManager layoutManager5 = this.mLayout;
                    layoutManager5.mIsAttachedToWindow = true;
                    layoutManager5.onAttachedToWindow(this);
                }
            } else {
                throw new IllegalArgumentException("LayoutManager " + layoutManager + " is already attached to a RecyclerView:" + layoutManager.mRecyclerView.exceptionLabel());
            }
        }
        recycler.updateViewCacheSize();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public final void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
            return;
        }
        throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
    }

    @Override // android.view.View
    public final void setNestedScrollingEnabled(boolean z) {
        NestedScrollingChildHelper scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.mIsNestedScrollingEnabled) {
            ViewGroup viewGroup = scrollingChildHelper.mView;
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            ViewCompat.Api21Impl.stopNestedScroll(viewGroup);
        }
        scrollingChildHelper.mIsNestedScrollingEnabled = z;
    }

    public final void setScrollState(int i) {
        LinearSmoothScroller linearSmoothScroller;
        if (i != this.mScrollState) {
            this.mScrollState = i;
            if (i != 2) {
                ViewFlinger viewFlinger = this.mViewFlinger;
                RecyclerView.this.removeCallbacks(viewFlinger);
                viewFlinger.mOverScroller.abortAnimation();
                LayoutManager layoutManager = this.mLayout;
                if (layoutManager != null && (linearSmoothScroller = layoutManager.mSmoothScroller) != null) {
                    linearSmoothScroller.stop();
                }
            }
            LayoutManager layoutManager2 = this.mLayout;
            if (layoutManager2 != null) {
                layoutManager2.onScrollStateChanged(i);
            }
            ArrayList arrayList = this.mScrollListeners;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((OnScrollListener) this.mScrollListeners.get(size)).onScrollStateChanged(this, i);
                }
            }
        }
    }

    public final void smoothScrollBy$1(int i, int i2, boolean z) {
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (!this.mLayoutSuppressed) {
            int i3 = 0;
            if (!layoutManager.canScrollHorizontally()) {
                i = 0;
            }
            if (!this.mLayout.canScrollVertically()) {
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return;
            }
            if (z) {
                if (i != 0) {
                    i3 = 1;
                }
                if (i2 != 0) {
                    i3 |= 2;
                }
                getScrollingChildHelper().startNestedScroll(i3, 1);
            }
            this.mViewFlinger.smoothScrollBy(i, i2, Integer.MIN_VALUE, null);
        }
    }

    public final void startInterceptRequestLayout() {
        int i = this.mInterceptRequestLayoutDepth + 1;
        this.mInterceptRequestLayoutDepth = i;
        if (i == 1 && !this.mLayoutSuppressed) {
            this.mLayoutWasDefered = false;
        }
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return getScrollingChildHelper().startNestedScroll(i, 0);
    }

    public final void stopInterceptRequestLayout(boolean z) {
        if (this.mInterceptRequestLayoutDepth < 1) {
            this.mInterceptRequestLayoutDepth = 1;
        }
        if (!z && !this.mLayoutSuppressed) {
            this.mLayoutWasDefered = false;
        }
        if (this.mInterceptRequestLayoutDepth == 1) {
            if (z && this.mLayoutWasDefered && !this.mLayoutSuppressed && this.mLayout != null && this.mAdapter != null) {
                dispatchLayout();
            }
            if (!this.mLayoutSuppressed) {
                this.mLayoutWasDefered = false;
            }
        }
        this.mInterceptRequestLayoutDepth--;
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().stopNestedScroll(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        LinearSmoothScroller linearSmoothScroller;
        if (z != this.mLayoutSuppressed) {
            assertNotInLayoutOrScroll("Do not suppressLayout in layout or scroll");
            if (!z) {
                this.mLayoutSuppressed = false;
                if (this.mLayoutWasDefered && this.mLayout != null && this.mAdapter != null) {
                    requestLayout();
                }
                this.mLayoutWasDefered = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.mLayoutSuppressed = true;
            this.mIgnoreMotionEventTillDown = true;
            setScrollState(0);
            ViewFlinger viewFlinger = this.mViewFlinger;
            RecyclerView.this.removeCallbacks(viewFlinger);
            viewFlinger.mOverScroller.abortAnimation();
            LayoutManager layoutManager = this.mLayout;
            if (layoutManager != null && (linearSmoothScroller = layoutManager.mSmoothScroller) != null) {
                linearSmoothScroller.stop();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [androidx.recyclerview.widget.DefaultItemAnimator, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.transition.Transition$1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.Object, androidx.collection.CircularArray] */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Object, androidx.recyclerview.widget.RecyclerView$State] */
    public RecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        float legacyScrollFactor;
        float legacyScrollFactor2;
        int i2;
        TypedArray typedArray;
        char c;
        boolean z;
        char c2;
        AttributeSet attributeSet2;
        int i3;
        ClassLoader classLoader;
        Constructor constructor;
        this.mObserver = new RecyclerViewDataObserver();
        this.mRecycler = new Recycler();
        this.mViewInfoStore = new KeyPair(17);
        this.mUpdateChildViewsRunnable = new Runnable(this) { // from class: androidx.recyclerview.widget.RecyclerView.1
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ RecyclerView this$0;

            public /* synthetic */ AnonymousClass1(RecyclerView this, int i4) {
                r2 = i4;
                this.this$0 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z2;
                long j;
                int i4 = r2;
                RecyclerView recyclerView = this.this$0;
                switch (i4) {
                    case 0:
                        if (recyclerView.mFirstLayoutComplete && !recyclerView.isLayoutRequested()) {
                            if (!recyclerView.mIsAttached) {
                                recyclerView.requestLayout();
                                return;
                            } else if (recyclerView.mLayoutSuppressed) {
                                recyclerView.mLayoutWasDefered = true;
                                return;
                            } else {
                                recyclerView.consumePendingUpdateOperations();
                                return;
                            }
                        }
                        return;
                    default:
                        final DefaultItemAnimator defaultItemAnimator = recyclerView.mItemAnimator;
                        if (defaultItemAnimator != null) {
                            long j2 = defaultItemAnimator.mRemoveDuration;
                            ArrayList arrayList = defaultItemAnimator.mPendingRemovals;
                            boolean isEmpty = arrayList.isEmpty();
                            ArrayList arrayList2 = defaultItemAnimator.mPendingMoves;
                            boolean isEmpty2 = arrayList2.isEmpty();
                            ArrayList arrayList3 = defaultItemAnimator.mPendingChanges;
                            boolean isEmpty3 = arrayList3.isEmpty();
                            ArrayList arrayList4 = defaultItemAnimator.mPendingAdditions;
                            boolean isEmpty4 = arrayList4.isEmpty();
                            if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    ViewHolder viewHolder = (ViewHolder) it.next();
                                    View view = viewHolder.itemView;
                                    ViewPropertyAnimator animate = view.animate();
                                    defaultItemAnimator.mRemoveAnimations.add(viewHolder);
                                    animate.setDuration(j2).alpha(0.0f).setListener(new DefaultItemAnimator.AnonymousClass4(viewHolder, animate, view)).start();
                                    arrayList = arrayList;
                                    isEmpty = isEmpty;
                                }
                                boolean z22 = isEmpty;
                                arrayList.clear();
                                if (!isEmpty2) {
                                    final ArrayList arrayList5 = new ArrayList();
                                    arrayList5.addAll(arrayList2);
                                    defaultItemAnimator.mMovesList.add(arrayList5);
                                    arrayList2.clear();
                                    final int i22 = 0;
                                    Runnable runnable = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final View view22;
                                            switch (i22) {
                                                case 0:
                                                    ArrayList arrayList62 = arrayList5;
                                                    Iterator it2 = arrayList62.iterator();
                                                    while (true) {
                                                        boolean hasNext = it2.hasNext();
                                                        final DefaultItemAnimator defaultItemAnimator2 = defaultItemAnimator;
                                                        if (hasNext) {
                                                            MoveInfo moveInfo = (MoveInfo) it2.next();
                                                            final RecyclerView.ViewHolder viewHolder2 = moveInfo.holder;
                                                            int i32 = moveInfo.fromX;
                                                            int i42 = moveInfo.fromY;
                                                            int i5 = moveInfo.toX;
                                                            int i6 = moveInfo.toY;
                                                            defaultItemAnimator2.getClass();
                                                            final View view32 = viewHolder2.itemView;
                                                            final int i7 = i5 - i32;
                                                            final int i8 = i6 - i42;
                                                            if (i7 != 0) {
                                                                view32.animate().translationX(0.0f);
                                                            }
                                                            if (i8 != 0) {
                                                                view32.animate().translationY(0.0f);
                                                            }
                                                            final ViewPropertyAnimator animate2 = view32.animate();
                                                            defaultItemAnimator2.mMoveAnimations.add(viewHolder2);
                                                            animate2.setDuration(defaultItemAnimator2.mMoveDuration).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.6
                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationCancel(Animator animator) {
                                                                    int i9 = i7;
                                                                    View view4 = view32;
                                                                    if (i9 != 0) {
                                                                        view4.setTranslationX(0.0f);
                                                                    }
                                                                    if (i8 != 0) {
                                                                        view4.setTranslationY(0.0f);
                                                                    }
                                                                }

                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationEnd(Animator animator) {
                                                                    animate2.setListener(null);
                                                                    DefaultItemAnimator defaultItemAnimator3 = DefaultItemAnimator.this;
                                                                    RecyclerView.ViewHolder viewHolder3 = viewHolder2;
                                                                    defaultItemAnimator3.dispatchAnimationFinished(viewHolder3);
                                                                    defaultItemAnimator3.mMoveAnimations.remove(viewHolder3);
                                                                    defaultItemAnimator3.dispatchFinishedWhenDone();
                                                                }

                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationStart(Animator animator) {
                                                                    DefaultItemAnimator.this.getClass();
                                                                }
                                                            }).start();
                                                        } else {
                                                            arrayList62.clear();
                                                            defaultItemAnimator2.mMovesList.remove(arrayList62);
                                                            return;
                                                        }
                                                    }
                                                case 1:
                                                    ArrayList arrayList72 = arrayList5;
                                                    Iterator it3 = arrayList72.iterator();
                                                    while (true) {
                                                        boolean hasNext2 = it3.hasNext();
                                                        final DefaultItemAnimator defaultItemAnimator3 = defaultItemAnimator;
                                                        if (hasNext2) {
                                                            final ChangeInfo changeInfo = (ChangeInfo) it3.next();
                                                            ArrayList arrayList8 = defaultItemAnimator3.mChangeAnimations;
                                                            long j3 = defaultItemAnimator3.mChangeDuration;
                                                            RecyclerView.ViewHolder viewHolder3 = changeInfo.oldHolder;
                                                            View view4 = null;
                                                            if (viewHolder3 == null) {
                                                                view22 = null;
                                                            } else {
                                                                view22 = viewHolder3.itemView;
                                                            }
                                                            RecyclerView.ViewHolder viewHolder4 = changeInfo.newHolder;
                                                            if (viewHolder4 != null) {
                                                                view4 = viewHolder4.itemView;
                                                            }
                                                            final View view5 = view4;
                                                            if (view22 != null) {
                                                                final ViewPropertyAnimator duration = view22.animate().setDuration(j3);
                                                                arrayList8.add(changeInfo.oldHolder);
                                                                duration.translationX(changeInfo.toX - changeInfo.fromX);
                                                                duration.translationY(changeInfo.toY - changeInfo.fromY);
                                                                final int i9 = 0;
                                                                duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationEnd(Animator animator) {
                                                                        switch (i9) {
                                                                            case 0:
                                                                                duration.setListener(null);
                                                                                View view6 = view22;
                                                                                view6.setAlpha(1.0f);
                                                                                view6.setTranslationX(0.0f);
                                                                                view6.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo2 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo2.oldHolder;
                                                                                DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator3;
                                                                                defaultItemAnimator4.dispatchAnimationFinished(viewHolder5);
                                                                                defaultItemAnimator4.mChangeAnimations.remove(changeInfo2.oldHolder);
                                                                                defaultItemAnimator4.dispatchFinishedWhenDone();
                                                                                return;
                                                                            default:
                                                                                duration.setListener(null);
                                                                                View view7 = view22;
                                                                                view7.setAlpha(1.0f);
                                                                                view7.setTranslationX(0.0f);
                                                                                view7.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo3 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo3.newHolder;
                                                                                DefaultItemAnimator defaultItemAnimator5 = defaultItemAnimator3;
                                                                                defaultItemAnimator5.dispatchAnimationFinished(viewHolder6);
                                                                                defaultItemAnimator5.mChangeAnimations.remove(changeInfo3.newHolder);
                                                                                defaultItemAnimator5.dispatchFinishedWhenDone();
                                                                                return;
                                                                        }
                                                                    }

                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationStart(Animator animator) {
                                                                        switch (i9) {
                                                                            case 0:
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo.oldHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                            default:
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo.newHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                        }
                                                                    }
                                                                }).start();
                                                            }
                                                            if (view5 != null) {
                                                                final ViewPropertyAnimator animate3 = view5.animate();
                                                                arrayList8.add(changeInfo.newHolder);
                                                                final int i10 = 1;
                                                                animate3.translationX(0.0f).translationY(0.0f).setDuration(j3).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationEnd(Animator animator) {
                                                                        switch (i10) {
                                                                            case 0:
                                                                                animate3.setListener(null);
                                                                                View view6 = view5;
                                                                                view6.setAlpha(1.0f);
                                                                                view6.setTranslationX(0.0f);
                                                                                view6.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo2 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo2.oldHolder;
                                                                                DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator3;
                                                                                defaultItemAnimator4.dispatchAnimationFinished(viewHolder5);
                                                                                defaultItemAnimator4.mChangeAnimations.remove(changeInfo2.oldHolder);
                                                                                defaultItemAnimator4.dispatchFinishedWhenDone();
                                                                                return;
                                                                            default:
                                                                                animate3.setListener(null);
                                                                                View view7 = view5;
                                                                                view7.setAlpha(1.0f);
                                                                                view7.setTranslationX(0.0f);
                                                                                view7.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo3 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo3.newHolder;
                                                                                DefaultItemAnimator defaultItemAnimator5 = defaultItemAnimator3;
                                                                                defaultItemAnimator5.dispatchAnimationFinished(viewHolder6);
                                                                                defaultItemAnimator5.mChangeAnimations.remove(changeInfo3.newHolder);
                                                                                defaultItemAnimator5.dispatchFinishedWhenDone();
                                                                                return;
                                                                        }
                                                                    }

                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationStart(Animator animator) {
                                                                        switch (i10) {
                                                                            case 0:
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo.oldHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                            default:
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo.newHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                        }
                                                                    }
                                                                }).start();
                                                            }
                                                        } else {
                                                            arrayList72.clear();
                                                            defaultItemAnimator3.mChangesList.remove(arrayList72);
                                                            return;
                                                        }
                                                    }
                                                default:
                                                    ArrayList arrayList9 = arrayList5;
                                                    Iterator it4 = arrayList9.iterator();
                                                    while (true) {
                                                        boolean hasNext3 = it4.hasNext();
                                                        DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator;
                                                        if (hasNext3) {
                                                            RecyclerView.ViewHolder viewHolder5 = (RecyclerView.ViewHolder) it4.next();
                                                            defaultItemAnimator4.getClass();
                                                            View view6 = viewHolder5.itemView;
                                                            ViewPropertyAnimator animate4 = view6.animate();
                                                            defaultItemAnimator4.mAddAnimations.add(viewHolder5);
                                                            animate4.alpha(1.0f).setDuration(defaultItemAnimator4.mAddDuration).setListener(new AnonymousClass4(viewHolder5, view6, animate4)).start();
                                                        } else {
                                                            arrayList9.clear();
                                                            defaultItemAnimator4.mAdditionsList.remove(arrayList9);
                                                            return;
                                                        }
                                                    }
                                            }
                                        }
                                    };
                                    if (!z22) {
                                        View view2 = ((DefaultItemAnimator.MoveInfo) arrayList5.get(0)).holder.itemView;
                                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                                        ViewCompat.Api16Impl.postOnAnimationDelayed(view2, runnable, j2);
                                    } else {
                                        runnable.run();
                                    }
                                }
                                if (!isEmpty3) {
                                    final ArrayList arrayList6 = new ArrayList();
                                    arrayList6.addAll(arrayList3);
                                    defaultItemAnimator.mChangesList.add(arrayList6);
                                    arrayList3.clear();
                                    final int i32 = 1;
                                    Runnable runnable2 = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final View view22;
                                            switch (i32) {
                                                case 0:
                                                    ArrayList arrayList62 = arrayList6;
                                                    Iterator it2 = arrayList62.iterator();
                                                    while (true) {
                                                        boolean hasNext = it2.hasNext();
                                                        final DefaultItemAnimator defaultItemAnimator2 = defaultItemAnimator;
                                                        if (hasNext) {
                                                            MoveInfo moveInfo = (MoveInfo) it2.next();
                                                            final RecyclerView.ViewHolder viewHolder2 = moveInfo.holder;
                                                            int i322 = moveInfo.fromX;
                                                            int i42 = moveInfo.fromY;
                                                            int i5 = moveInfo.toX;
                                                            int i6 = moveInfo.toY;
                                                            defaultItemAnimator2.getClass();
                                                            final View view32 = viewHolder2.itemView;
                                                            final int i7 = i5 - i322;
                                                            final int i8 = i6 - i42;
                                                            if (i7 != 0) {
                                                                view32.animate().translationX(0.0f);
                                                            }
                                                            if (i8 != 0) {
                                                                view32.animate().translationY(0.0f);
                                                            }
                                                            final ViewPropertyAnimator animate2 = view32.animate();
                                                            defaultItemAnimator2.mMoveAnimations.add(viewHolder2);
                                                            animate2.setDuration(defaultItemAnimator2.mMoveDuration).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.6
                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationCancel(Animator animator) {
                                                                    int i9 = i7;
                                                                    View view4 = view32;
                                                                    if (i9 != 0) {
                                                                        view4.setTranslationX(0.0f);
                                                                    }
                                                                    if (i8 != 0) {
                                                                        view4.setTranslationY(0.0f);
                                                                    }
                                                                }

                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationEnd(Animator animator) {
                                                                    animate2.setListener(null);
                                                                    DefaultItemAnimator defaultItemAnimator3 = DefaultItemAnimator.this;
                                                                    RecyclerView.ViewHolder viewHolder3 = viewHolder2;
                                                                    defaultItemAnimator3.dispatchAnimationFinished(viewHolder3);
                                                                    defaultItemAnimator3.mMoveAnimations.remove(viewHolder3);
                                                                    defaultItemAnimator3.dispatchFinishedWhenDone();
                                                                }

                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationStart(Animator animator) {
                                                                    DefaultItemAnimator.this.getClass();
                                                                }
                                                            }).start();
                                                        } else {
                                                            arrayList62.clear();
                                                            defaultItemAnimator2.mMovesList.remove(arrayList62);
                                                            return;
                                                        }
                                                    }
                                                case 1:
                                                    ArrayList arrayList72 = arrayList6;
                                                    Iterator it3 = arrayList72.iterator();
                                                    while (true) {
                                                        boolean hasNext2 = it3.hasNext();
                                                        final DefaultItemAnimator defaultItemAnimator3 = defaultItemAnimator;
                                                        if (hasNext2) {
                                                            final ChangeInfo changeInfo = (ChangeInfo) it3.next();
                                                            ArrayList arrayList8 = defaultItemAnimator3.mChangeAnimations;
                                                            long j3 = defaultItemAnimator3.mChangeDuration;
                                                            RecyclerView.ViewHolder viewHolder3 = changeInfo.oldHolder;
                                                            View view4 = null;
                                                            if (viewHolder3 == null) {
                                                                view22 = null;
                                                            } else {
                                                                view22 = viewHolder3.itemView;
                                                            }
                                                            RecyclerView.ViewHolder viewHolder4 = changeInfo.newHolder;
                                                            if (viewHolder4 != null) {
                                                                view4 = viewHolder4.itemView;
                                                            }
                                                            final View view5 = view4;
                                                            if (view22 != null) {
                                                                final ViewPropertyAnimator duration = view22.animate().setDuration(j3);
                                                                arrayList8.add(changeInfo.oldHolder);
                                                                duration.translationX(changeInfo.toX - changeInfo.fromX);
                                                                duration.translationY(changeInfo.toY - changeInfo.fromY);
                                                                final int i9 = 0;
                                                                duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationEnd(Animator animator) {
                                                                        switch (i9) {
                                                                            case 0:
                                                                                duration.setListener(null);
                                                                                View view6 = view22;
                                                                                view6.setAlpha(1.0f);
                                                                                view6.setTranslationX(0.0f);
                                                                                view6.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo2 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo2.oldHolder;
                                                                                DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator3;
                                                                                defaultItemAnimator4.dispatchAnimationFinished(viewHolder5);
                                                                                defaultItemAnimator4.mChangeAnimations.remove(changeInfo2.oldHolder);
                                                                                defaultItemAnimator4.dispatchFinishedWhenDone();
                                                                                return;
                                                                            default:
                                                                                duration.setListener(null);
                                                                                View view7 = view22;
                                                                                view7.setAlpha(1.0f);
                                                                                view7.setTranslationX(0.0f);
                                                                                view7.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo3 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo3.newHolder;
                                                                                DefaultItemAnimator defaultItemAnimator5 = defaultItemAnimator3;
                                                                                defaultItemAnimator5.dispatchAnimationFinished(viewHolder6);
                                                                                defaultItemAnimator5.mChangeAnimations.remove(changeInfo3.newHolder);
                                                                                defaultItemAnimator5.dispatchFinishedWhenDone();
                                                                                return;
                                                                        }
                                                                    }

                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationStart(Animator animator) {
                                                                        switch (i9) {
                                                                            case 0:
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo.oldHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                            default:
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo.newHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                        }
                                                                    }
                                                                }).start();
                                                            }
                                                            if (view5 != null) {
                                                                final ViewPropertyAnimator animate3 = view5.animate();
                                                                arrayList8.add(changeInfo.newHolder);
                                                                final int i10 = 1;
                                                                animate3.translationX(0.0f).translationY(0.0f).setDuration(j3).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationEnd(Animator animator) {
                                                                        switch (i10) {
                                                                            case 0:
                                                                                animate3.setListener(null);
                                                                                View view6 = view5;
                                                                                view6.setAlpha(1.0f);
                                                                                view6.setTranslationX(0.0f);
                                                                                view6.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo2 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo2.oldHolder;
                                                                                DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator3;
                                                                                defaultItemAnimator4.dispatchAnimationFinished(viewHolder5);
                                                                                defaultItemAnimator4.mChangeAnimations.remove(changeInfo2.oldHolder);
                                                                                defaultItemAnimator4.dispatchFinishedWhenDone();
                                                                                return;
                                                                            default:
                                                                                animate3.setListener(null);
                                                                                View view7 = view5;
                                                                                view7.setAlpha(1.0f);
                                                                                view7.setTranslationX(0.0f);
                                                                                view7.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo3 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo3.newHolder;
                                                                                DefaultItemAnimator defaultItemAnimator5 = defaultItemAnimator3;
                                                                                defaultItemAnimator5.dispatchAnimationFinished(viewHolder6);
                                                                                defaultItemAnimator5.mChangeAnimations.remove(changeInfo3.newHolder);
                                                                                defaultItemAnimator5.dispatchFinishedWhenDone();
                                                                                return;
                                                                        }
                                                                    }

                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationStart(Animator animator) {
                                                                        switch (i10) {
                                                                            case 0:
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo.oldHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                            default:
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo.newHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                        }
                                                                    }
                                                                }).start();
                                                            }
                                                        } else {
                                                            arrayList72.clear();
                                                            defaultItemAnimator3.mChangesList.remove(arrayList72);
                                                            return;
                                                        }
                                                    }
                                                default:
                                                    ArrayList arrayList9 = arrayList6;
                                                    Iterator it4 = arrayList9.iterator();
                                                    while (true) {
                                                        boolean hasNext3 = it4.hasNext();
                                                        DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator;
                                                        if (hasNext3) {
                                                            RecyclerView.ViewHolder viewHolder5 = (RecyclerView.ViewHolder) it4.next();
                                                            defaultItemAnimator4.getClass();
                                                            View view6 = viewHolder5.itemView;
                                                            ViewPropertyAnimator animate4 = view6.animate();
                                                            defaultItemAnimator4.mAddAnimations.add(viewHolder5);
                                                            animate4.alpha(1.0f).setDuration(defaultItemAnimator4.mAddDuration).setListener(new AnonymousClass4(viewHolder5, view6, animate4)).start();
                                                        } else {
                                                            arrayList9.clear();
                                                            defaultItemAnimator4.mAdditionsList.remove(arrayList9);
                                                            return;
                                                        }
                                                    }
                                            }
                                        }
                                    };
                                    if (!z22) {
                                        View view3 = ((DefaultItemAnimator.ChangeInfo) arrayList6.get(0)).oldHolder.itemView;
                                        WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                                        ViewCompat.Api16Impl.postOnAnimationDelayed(view3, runnable2, j2);
                                    } else {
                                        runnable2.run();
                                    }
                                }
                                if (!isEmpty4) {
                                    final ArrayList arrayList7 = new ArrayList();
                                    arrayList7.addAll(arrayList4);
                                    defaultItemAnimator.mAdditionsList.add(arrayList7);
                                    arrayList4.clear();
                                    final int i42 = 2;
                                    Runnable runnable3 = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final View view22;
                                            switch (i42) {
                                                case 0:
                                                    ArrayList arrayList62 = arrayList7;
                                                    Iterator it2 = arrayList62.iterator();
                                                    while (true) {
                                                        boolean hasNext = it2.hasNext();
                                                        final DefaultItemAnimator defaultItemAnimator2 = defaultItemAnimator;
                                                        if (hasNext) {
                                                            MoveInfo moveInfo = (MoveInfo) it2.next();
                                                            final RecyclerView.ViewHolder viewHolder2 = moveInfo.holder;
                                                            int i322 = moveInfo.fromX;
                                                            int i422 = moveInfo.fromY;
                                                            int i5 = moveInfo.toX;
                                                            int i6 = moveInfo.toY;
                                                            defaultItemAnimator2.getClass();
                                                            final View view32 = viewHolder2.itemView;
                                                            final int i7 = i5 - i322;
                                                            final int i8 = i6 - i422;
                                                            if (i7 != 0) {
                                                                view32.animate().translationX(0.0f);
                                                            }
                                                            if (i8 != 0) {
                                                                view32.animate().translationY(0.0f);
                                                            }
                                                            final ViewPropertyAnimator animate2 = view32.animate();
                                                            defaultItemAnimator2.mMoveAnimations.add(viewHolder2);
                                                            animate2.setDuration(defaultItemAnimator2.mMoveDuration).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.6
                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationCancel(Animator animator) {
                                                                    int i9 = i7;
                                                                    View view4 = view32;
                                                                    if (i9 != 0) {
                                                                        view4.setTranslationX(0.0f);
                                                                    }
                                                                    if (i8 != 0) {
                                                                        view4.setTranslationY(0.0f);
                                                                    }
                                                                }

                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationEnd(Animator animator) {
                                                                    animate2.setListener(null);
                                                                    DefaultItemAnimator defaultItemAnimator3 = DefaultItemAnimator.this;
                                                                    RecyclerView.ViewHolder viewHolder3 = viewHolder2;
                                                                    defaultItemAnimator3.dispatchAnimationFinished(viewHolder3);
                                                                    defaultItemAnimator3.mMoveAnimations.remove(viewHolder3);
                                                                    defaultItemAnimator3.dispatchFinishedWhenDone();
                                                                }

                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationStart(Animator animator) {
                                                                    DefaultItemAnimator.this.getClass();
                                                                }
                                                            }).start();
                                                        } else {
                                                            arrayList62.clear();
                                                            defaultItemAnimator2.mMovesList.remove(arrayList62);
                                                            return;
                                                        }
                                                    }
                                                case 1:
                                                    ArrayList arrayList72 = arrayList7;
                                                    Iterator it3 = arrayList72.iterator();
                                                    while (true) {
                                                        boolean hasNext2 = it3.hasNext();
                                                        final DefaultItemAnimator defaultItemAnimator3 = defaultItemAnimator;
                                                        if (hasNext2) {
                                                            final ChangeInfo changeInfo = (ChangeInfo) it3.next();
                                                            ArrayList arrayList8 = defaultItemAnimator3.mChangeAnimations;
                                                            long j3 = defaultItemAnimator3.mChangeDuration;
                                                            RecyclerView.ViewHolder viewHolder3 = changeInfo.oldHolder;
                                                            View view4 = null;
                                                            if (viewHolder3 == null) {
                                                                view22 = null;
                                                            } else {
                                                                view22 = viewHolder3.itemView;
                                                            }
                                                            RecyclerView.ViewHolder viewHolder4 = changeInfo.newHolder;
                                                            if (viewHolder4 != null) {
                                                                view4 = viewHolder4.itemView;
                                                            }
                                                            final View view5 = view4;
                                                            if (view22 != null) {
                                                                final ViewPropertyAnimator duration = view22.animate().setDuration(j3);
                                                                arrayList8.add(changeInfo.oldHolder);
                                                                duration.translationX(changeInfo.toX - changeInfo.fromX);
                                                                duration.translationY(changeInfo.toY - changeInfo.fromY);
                                                                final int i9 = 0;
                                                                duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationEnd(Animator animator) {
                                                                        switch (i9) {
                                                                            case 0:
                                                                                duration.setListener(null);
                                                                                View view6 = view22;
                                                                                view6.setAlpha(1.0f);
                                                                                view6.setTranslationX(0.0f);
                                                                                view6.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo2 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo2.oldHolder;
                                                                                DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator3;
                                                                                defaultItemAnimator4.dispatchAnimationFinished(viewHolder5);
                                                                                defaultItemAnimator4.mChangeAnimations.remove(changeInfo2.oldHolder);
                                                                                defaultItemAnimator4.dispatchFinishedWhenDone();
                                                                                return;
                                                                            default:
                                                                                duration.setListener(null);
                                                                                View view7 = view22;
                                                                                view7.setAlpha(1.0f);
                                                                                view7.setTranslationX(0.0f);
                                                                                view7.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo3 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo3.newHolder;
                                                                                DefaultItemAnimator defaultItemAnimator5 = defaultItemAnimator3;
                                                                                defaultItemAnimator5.dispatchAnimationFinished(viewHolder6);
                                                                                defaultItemAnimator5.mChangeAnimations.remove(changeInfo3.newHolder);
                                                                                defaultItemAnimator5.dispatchFinishedWhenDone();
                                                                                return;
                                                                        }
                                                                    }

                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationStart(Animator animator) {
                                                                        switch (i9) {
                                                                            case 0:
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo.oldHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                            default:
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo.newHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                        }
                                                                    }
                                                                }).start();
                                                            }
                                                            if (view5 != null) {
                                                                final ViewPropertyAnimator animate3 = view5.animate();
                                                                arrayList8.add(changeInfo.newHolder);
                                                                final int i10 = 1;
                                                                animate3.translationX(0.0f).translationY(0.0f).setDuration(j3).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationEnd(Animator animator) {
                                                                        switch (i10) {
                                                                            case 0:
                                                                                animate3.setListener(null);
                                                                                View view6 = view5;
                                                                                view6.setAlpha(1.0f);
                                                                                view6.setTranslationX(0.0f);
                                                                                view6.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo2 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo2.oldHolder;
                                                                                DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator3;
                                                                                defaultItemAnimator4.dispatchAnimationFinished(viewHolder5);
                                                                                defaultItemAnimator4.mChangeAnimations.remove(changeInfo2.oldHolder);
                                                                                defaultItemAnimator4.dispatchFinishedWhenDone();
                                                                                return;
                                                                            default:
                                                                                animate3.setListener(null);
                                                                                View view7 = view5;
                                                                                view7.setAlpha(1.0f);
                                                                                view7.setTranslationX(0.0f);
                                                                                view7.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo3 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo3.newHolder;
                                                                                DefaultItemAnimator defaultItemAnimator5 = defaultItemAnimator3;
                                                                                defaultItemAnimator5.dispatchAnimationFinished(viewHolder6);
                                                                                defaultItemAnimator5.mChangeAnimations.remove(changeInfo3.newHolder);
                                                                                defaultItemAnimator5.dispatchFinishedWhenDone();
                                                                                return;
                                                                        }
                                                                    }

                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationStart(Animator animator) {
                                                                        switch (i10) {
                                                                            case 0:
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo.oldHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                            default:
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo.newHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                        }
                                                                    }
                                                                }).start();
                                                            }
                                                        } else {
                                                            arrayList72.clear();
                                                            defaultItemAnimator3.mChangesList.remove(arrayList72);
                                                            return;
                                                        }
                                                    }
                                                default:
                                                    ArrayList arrayList9 = arrayList7;
                                                    Iterator it4 = arrayList9.iterator();
                                                    while (true) {
                                                        boolean hasNext3 = it4.hasNext();
                                                        DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator;
                                                        if (hasNext3) {
                                                            RecyclerView.ViewHolder viewHolder5 = (RecyclerView.ViewHolder) it4.next();
                                                            defaultItemAnimator4.getClass();
                                                            View view6 = viewHolder5.itemView;
                                                            ViewPropertyAnimator animate4 = view6.animate();
                                                            defaultItemAnimator4.mAddAnimations.add(viewHolder5);
                                                            animate4.alpha(1.0f).setDuration(defaultItemAnimator4.mAddDuration).setListener(new AnonymousClass4(viewHolder5, view6, animate4)).start();
                                                        } else {
                                                            arrayList9.clear();
                                                            defaultItemAnimator4.mAdditionsList.remove(arrayList9);
                                                            return;
                                                        }
                                                    }
                                            }
                                        }
                                    };
                                    if (z22 && isEmpty2 && isEmpty3) {
                                        runnable3.run();
                                    } else {
                                        long j3 = 0;
                                        if (z22) {
                                            j2 = 0;
                                        }
                                        if (!isEmpty2) {
                                            j = defaultItemAnimator.mMoveDuration;
                                        } else {
                                            j = 0;
                                        }
                                        if (!isEmpty3) {
                                            j3 = defaultItemAnimator.mChangeDuration;
                                        }
                                        long max = Math.max(j, j3) + j2;
                                        z2 = false;
                                        View view4 = ((ViewHolder) arrayList7.get(0)).itemView;
                                        WeakHashMap weakHashMap3 = ViewCompat.sViewPropertyAnimatorMap;
                                        ViewCompat.Api16Impl.postOnAnimationDelayed(view4, runnable3, max);
                                        recyclerView.mPostedAnimatorRunner = z2;
                                        return;
                                    }
                                }
                            }
                        }
                        z2 = false;
                        recyclerView.mPostedAnimatorRunner = z2;
                        return;
                }
            }
        };
        this.mTempRect = new Rect();
        this.mTempRect2 = new Rect();
        this.mTempRectF = new RectF();
        this.mItemDecorations = new ArrayList();
        this.mOnItemTouchListeners = new ArrayList();
        this.mInterceptRequestLayoutDepth = 0;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        this.mLayoutOrScrollCounter = 0;
        this.mDispatchScrollCounter = 0;
        this.mEdgeEffectFactory = new Object();
        ?? obj = new Object();
        Object[] objArr = null;
        obj.mListener = null;
        obj.mFinishedListeners = new ArrayList();
        obj.mAddDuration = 120L;
        obj.mRemoveDuration = 120L;
        obj.mMoveDuration = 250L;
        obj.mChangeDuration = 250L;
        obj.mSupportsChangeAnimations = true;
        obj.mPendingRemovals = new ArrayList();
        obj.mPendingAdditions = new ArrayList();
        obj.mPendingMoves = new ArrayList();
        obj.mPendingChanges = new ArrayList();
        obj.mAdditionsList = new ArrayList();
        obj.mMovesList = new ArrayList();
        obj.mChangesList = new ArrayList();
        obj.mAddAnimations = new ArrayList();
        obj.mMoveAnimations = new ArrayList();
        obj.mRemoveAnimations = new ArrayList();
        obj.mChangeAnimations = new ArrayList();
        this.mItemAnimator = obj;
        this.mScrollState = 0;
        this.mScrollPointerId = -1;
        this.mScaledHorizontalScrollFactor = Float.MIN_VALUE;
        this.mScaledVerticalScrollFactor = Float.MIN_VALUE;
        this.mPreserveFocusAfterLayout = true;
        this.mViewFlinger = new ViewFlinger();
        this.mPrefetchRegistry = new Object();
        ?? obj2 = new Object();
        obj2.mTargetPosition = -1;
        obj2.mPreviousLayoutItemCount = 0;
        obj2.mDeletedInvisibleItemCountSincePreviousLayout = 0;
        obj2.mLayoutStep = 1;
        obj2.mItemCount = 0;
        obj2.mStructureChanged = false;
        obj2.mInPreLayout = false;
        obj2.mTrackOldChangeHolders = false;
        obj2.mIsMeasuring = false;
        obj2.mRunSimpleAnimations = false;
        obj2.mRunPredictiveAnimations = false;
        this.mState = obj2;
        this.mItemsAddedOrRemoved = false;
        this.mItemsChanged = false;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        this.mPostedAnimatorRunner = false;
        this.mMinMaxLayoutPositions = new int[2];
        this.mScrollOffset = new int[2];
        this.mNestedOffsets = new int[2];
        this.mReusableIntPair = new int[2];
        this.mPendingAccessibilityImportanceChange = new ArrayList();
        this.mItemAnimatorRunner = new Runnable(this) { // from class: androidx.recyclerview.widget.RecyclerView.1
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ RecyclerView this$0;

            public /* synthetic */ AnonymousClass1(RecyclerView this, int i4) {
                r2 = i4;
                this.this$0 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z2;
                long j;
                int i4 = r2;
                RecyclerView recyclerView = this.this$0;
                switch (i4) {
                    case 0:
                        if (recyclerView.mFirstLayoutComplete && !recyclerView.isLayoutRequested()) {
                            if (!recyclerView.mIsAttached) {
                                recyclerView.requestLayout();
                                return;
                            } else if (recyclerView.mLayoutSuppressed) {
                                recyclerView.mLayoutWasDefered = true;
                                return;
                            } else {
                                recyclerView.consumePendingUpdateOperations();
                                return;
                            }
                        }
                        return;
                    default:
                        final DefaultItemAnimator defaultItemAnimator = recyclerView.mItemAnimator;
                        if (defaultItemAnimator != null) {
                            long j2 = defaultItemAnimator.mRemoveDuration;
                            ArrayList arrayList = defaultItemAnimator.mPendingRemovals;
                            boolean isEmpty = arrayList.isEmpty();
                            ArrayList arrayList2 = defaultItemAnimator.mPendingMoves;
                            boolean isEmpty2 = arrayList2.isEmpty();
                            ArrayList arrayList3 = defaultItemAnimator.mPendingChanges;
                            boolean isEmpty3 = arrayList3.isEmpty();
                            ArrayList arrayList4 = defaultItemAnimator.mPendingAdditions;
                            boolean isEmpty4 = arrayList4.isEmpty();
                            if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    ViewHolder viewHolder = (ViewHolder) it.next();
                                    View view = viewHolder.itemView;
                                    ViewPropertyAnimator animate = view.animate();
                                    defaultItemAnimator.mRemoveAnimations.add(viewHolder);
                                    animate.setDuration(j2).alpha(0.0f).setListener(new DefaultItemAnimator.AnonymousClass4(viewHolder, animate, view)).start();
                                    arrayList = arrayList;
                                    isEmpty = isEmpty;
                                }
                                boolean z22 = isEmpty;
                                arrayList.clear();
                                if (!isEmpty2) {
                                    final ArrayList arrayList5 = new ArrayList();
                                    arrayList5.addAll(arrayList2);
                                    defaultItemAnimator.mMovesList.add(arrayList5);
                                    arrayList2.clear();
                                    final int i22 = 0;
                                    Runnable runnable = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final View view22;
                                            switch (i22) {
                                                case 0:
                                                    ArrayList arrayList62 = arrayList5;
                                                    Iterator it2 = arrayList62.iterator();
                                                    while (true) {
                                                        boolean hasNext = it2.hasNext();
                                                        final DefaultItemAnimator defaultItemAnimator2 = defaultItemAnimator;
                                                        if (hasNext) {
                                                            MoveInfo moveInfo = (MoveInfo) it2.next();
                                                            final RecyclerView.ViewHolder viewHolder2 = moveInfo.holder;
                                                            int i322 = moveInfo.fromX;
                                                            int i422 = moveInfo.fromY;
                                                            int i5 = moveInfo.toX;
                                                            int i6 = moveInfo.toY;
                                                            defaultItemAnimator2.getClass();
                                                            final View view32 = viewHolder2.itemView;
                                                            final int i7 = i5 - i322;
                                                            final int i8 = i6 - i422;
                                                            if (i7 != 0) {
                                                                view32.animate().translationX(0.0f);
                                                            }
                                                            if (i8 != 0) {
                                                                view32.animate().translationY(0.0f);
                                                            }
                                                            final ViewPropertyAnimator animate2 = view32.animate();
                                                            defaultItemAnimator2.mMoveAnimations.add(viewHolder2);
                                                            animate2.setDuration(defaultItemAnimator2.mMoveDuration).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.6
                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationCancel(Animator animator) {
                                                                    int i9 = i7;
                                                                    View view4 = view32;
                                                                    if (i9 != 0) {
                                                                        view4.setTranslationX(0.0f);
                                                                    }
                                                                    if (i8 != 0) {
                                                                        view4.setTranslationY(0.0f);
                                                                    }
                                                                }

                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationEnd(Animator animator) {
                                                                    animate2.setListener(null);
                                                                    DefaultItemAnimator defaultItemAnimator3 = DefaultItemAnimator.this;
                                                                    RecyclerView.ViewHolder viewHolder3 = viewHolder2;
                                                                    defaultItemAnimator3.dispatchAnimationFinished(viewHolder3);
                                                                    defaultItemAnimator3.mMoveAnimations.remove(viewHolder3);
                                                                    defaultItemAnimator3.dispatchFinishedWhenDone();
                                                                }

                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationStart(Animator animator) {
                                                                    DefaultItemAnimator.this.getClass();
                                                                }
                                                            }).start();
                                                        } else {
                                                            arrayList62.clear();
                                                            defaultItemAnimator2.mMovesList.remove(arrayList62);
                                                            return;
                                                        }
                                                    }
                                                case 1:
                                                    ArrayList arrayList72 = arrayList5;
                                                    Iterator it3 = arrayList72.iterator();
                                                    while (true) {
                                                        boolean hasNext2 = it3.hasNext();
                                                        final DefaultItemAnimator defaultItemAnimator3 = defaultItemAnimator;
                                                        if (hasNext2) {
                                                            final ChangeInfo changeInfo = (ChangeInfo) it3.next();
                                                            ArrayList arrayList8 = defaultItemAnimator3.mChangeAnimations;
                                                            long j3 = defaultItemAnimator3.mChangeDuration;
                                                            RecyclerView.ViewHolder viewHolder3 = changeInfo.oldHolder;
                                                            View view4 = null;
                                                            if (viewHolder3 == null) {
                                                                view22 = null;
                                                            } else {
                                                                view22 = viewHolder3.itemView;
                                                            }
                                                            RecyclerView.ViewHolder viewHolder4 = changeInfo.newHolder;
                                                            if (viewHolder4 != null) {
                                                                view4 = viewHolder4.itemView;
                                                            }
                                                            final View view5 = view4;
                                                            if (view22 != null) {
                                                                final ViewPropertyAnimator duration = view22.animate().setDuration(j3);
                                                                arrayList8.add(changeInfo.oldHolder);
                                                                duration.translationX(changeInfo.toX - changeInfo.fromX);
                                                                duration.translationY(changeInfo.toY - changeInfo.fromY);
                                                                final int i9 = 0;
                                                                duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationEnd(Animator animator) {
                                                                        switch (i9) {
                                                                            case 0:
                                                                                duration.setListener(null);
                                                                                View view6 = view22;
                                                                                view6.setAlpha(1.0f);
                                                                                view6.setTranslationX(0.0f);
                                                                                view6.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo2 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo2.oldHolder;
                                                                                DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator3;
                                                                                defaultItemAnimator4.dispatchAnimationFinished(viewHolder5);
                                                                                defaultItemAnimator4.mChangeAnimations.remove(changeInfo2.oldHolder);
                                                                                defaultItemAnimator4.dispatchFinishedWhenDone();
                                                                                return;
                                                                            default:
                                                                                duration.setListener(null);
                                                                                View view7 = view22;
                                                                                view7.setAlpha(1.0f);
                                                                                view7.setTranslationX(0.0f);
                                                                                view7.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo3 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo3.newHolder;
                                                                                DefaultItemAnimator defaultItemAnimator5 = defaultItemAnimator3;
                                                                                defaultItemAnimator5.dispatchAnimationFinished(viewHolder6);
                                                                                defaultItemAnimator5.mChangeAnimations.remove(changeInfo3.newHolder);
                                                                                defaultItemAnimator5.dispatchFinishedWhenDone();
                                                                                return;
                                                                        }
                                                                    }

                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationStart(Animator animator) {
                                                                        switch (i9) {
                                                                            case 0:
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo.oldHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                            default:
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo.newHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                        }
                                                                    }
                                                                }).start();
                                                            }
                                                            if (view5 != null) {
                                                                final ViewPropertyAnimator animate3 = view5.animate();
                                                                arrayList8.add(changeInfo.newHolder);
                                                                final int i10 = 1;
                                                                animate3.translationX(0.0f).translationY(0.0f).setDuration(j3).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationEnd(Animator animator) {
                                                                        switch (i10) {
                                                                            case 0:
                                                                                animate3.setListener(null);
                                                                                View view6 = view5;
                                                                                view6.setAlpha(1.0f);
                                                                                view6.setTranslationX(0.0f);
                                                                                view6.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo2 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo2.oldHolder;
                                                                                DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator3;
                                                                                defaultItemAnimator4.dispatchAnimationFinished(viewHolder5);
                                                                                defaultItemAnimator4.mChangeAnimations.remove(changeInfo2.oldHolder);
                                                                                defaultItemAnimator4.dispatchFinishedWhenDone();
                                                                                return;
                                                                            default:
                                                                                animate3.setListener(null);
                                                                                View view7 = view5;
                                                                                view7.setAlpha(1.0f);
                                                                                view7.setTranslationX(0.0f);
                                                                                view7.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo3 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo3.newHolder;
                                                                                DefaultItemAnimator defaultItemAnimator5 = defaultItemAnimator3;
                                                                                defaultItemAnimator5.dispatchAnimationFinished(viewHolder6);
                                                                                defaultItemAnimator5.mChangeAnimations.remove(changeInfo3.newHolder);
                                                                                defaultItemAnimator5.dispatchFinishedWhenDone();
                                                                                return;
                                                                        }
                                                                    }

                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationStart(Animator animator) {
                                                                        switch (i10) {
                                                                            case 0:
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo.oldHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                            default:
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo.newHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                        }
                                                                    }
                                                                }).start();
                                                            }
                                                        } else {
                                                            arrayList72.clear();
                                                            defaultItemAnimator3.mChangesList.remove(arrayList72);
                                                            return;
                                                        }
                                                    }
                                                default:
                                                    ArrayList arrayList9 = arrayList5;
                                                    Iterator it4 = arrayList9.iterator();
                                                    while (true) {
                                                        boolean hasNext3 = it4.hasNext();
                                                        DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator;
                                                        if (hasNext3) {
                                                            RecyclerView.ViewHolder viewHolder5 = (RecyclerView.ViewHolder) it4.next();
                                                            defaultItemAnimator4.getClass();
                                                            View view6 = viewHolder5.itemView;
                                                            ViewPropertyAnimator animate4 = view6.animate();
                                                            defaultItemAnimator4.mAddAnimations.add(viewHolder5);
                                                            animate4.alpha(1.0f).setDuration(defaultItemAnimator4.mAddDuration).setListener(new AnonymousClass4(viewHolder5, view6, animate4)).start();
                                                        } else {
                                                            arrayList9.clear();
                                                            defaultItemAnimator4.mAdditionsList.remove(arrayList9);
                                                            return;
                                                        }
                                                    }
                                            }
                                        }
                                    };
                                    if (!z22) {
                                        View view2 = ((DefaultItemAnimator.MoveInfo) arrayList5.get(0)).holder.itemView;
                                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                                        ViewCompat.Api16Impl.postOnAnimationDelayed(view2, runnable, j2);
                                    } else {
                                        runnable.run();
                                    }
                                }
                                if (!isEmpty3) {
                                    final ArrayList arrayList6 = new ArrayList();
                                    arrayList6.addAll(arrayList3);
                                    defaultItemAnimator.mChangesList.add(arrayList6);
                                    arrayList3.clear();
                                    final int i32 = 1;
                                    Runnable runnable2 = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final View view22;
                                            switch (i32) {
                                                case 0:
                                                    ArrayList arrayList62 = arrayList6;
                                                    Iterator it2 = arrayList62.iterator();
                                                    while (true) {
                                                        boolean hasNext = it2.hasNext();
                                                        final DefaultItemAnimator defaultItemAnimator2 = defaultItemAnimator;
                                                        if (hasNext) {
                                                            MoveInfo moveInfo = (MoveInfo) it2.next();
                                                            final RecyclerView.ViewHolder viewHolder2 = moveInfo.holder;
                                                            int i322 = moveInfo.fromX;
                                                            int i422 = moveInfo.fromY;
                                                            int i5 = moveInfo.toX;
                                                            int i6 = moveInfo.toY;
                                                            defaultItemAnimator2.getClass();
                                                            final View view32 = viewHolder2.itemView;
                                                            final int i7 = i5 - i322;
                                                            final int i8 = i6 - i422;
                                                            if (i7 != 0) {
                                                                view32.animate().translationX(0.0f);
                                                            }
                                                            if (i8 != 0) {
                                                                view32.animate().translationY(0.0f);
                                                            }
                                                            final ViewPropertyAnimator animate2 = view32.animate();
                                                            defaultItemAnimator2.mMoveAnimations.add(viewHolder2);
                                                            animate2.setDuration(defaultItemAnimator2.mMoveDuration).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.6
                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationCancel(Animator animator) {
                                                                    int i9 = i7;
                                                                    View view4 = view32;
                                                                    if (i9 != 0) {
                                                                        view4.setTranslationX(0.0f);
                                                                    }
                                                                    if (i8 != 0) {
                                                                        view4.setTranslationY(0.0f);
                                                                    }
                                                                }

                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationEnd(Animator animator) {
                                                                    animate2.setListener(null);
                                                                    DefaultItemAnimator defaultItemAnimator3 = DefaultItemAnimator.this;
                                                                    RecyclerView.ViewHolder viewHolder3 = viewHolder2;
                                                                    defaultItemAnimator3.dispatchAnimationFinished(viewHolder3);
                                                                    defaultItemAnimator3.mMoveAnimations.remove(viewHolder3);
                                                                    defaultItemAnimator3.dispatchFinishedWhenDone();
                                                                }

                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationStart(Animator animator) {
                                                                    DefaultItemAnimator.this.getClass();
                                                                }
                                                            }).start();
                                                        } else {
                                                            arrayList62.clear();
                                                            defaultItemAnimator2.mMovesList.remove(arrayList62);
                                                            return;
                                                        }
                                                    }
                                                case 1:
                                                    ArrayList arrayList72 = arrayList6;
                                                    Iterator it3 = arrayList72.iterator();
                                                    while (true) {
                                                        boolean hasNext2 = it3.hasNext();
                                                        final DefaultItemAnimator defaultItemAnimator3 = defaultItemAnimator;
                                                        if (hasNext2) {
                                                            final ChangeInfo changeInfo = (ChangeInfo) it3.next();
                                                            ArrayList arrayList8 = defaultItemAnimator3.mChangeAnimations;
                                                            long j3 = defaultItemAnimator3.mChangeDuration;
                                                            RecyclerView.ViewHolder viewHolder3 = changeInfo.oldHolder;
                                                            View view4 = null;
                                                            if (viewHolder3 == null) {
                                                                view22 = null;
                                                            } else {
                                                                view22 = viewHolder3.itemView;
                                                            }
                                                            RecyclerView.ViewHolder viewHolder4 = changeInfo.newHolder;
                                                            if (viewHolder4 != null) {
                                                                view4 = viewHolder4.itemView;
                                                            }
                                                            final View view5 = view4;
                                                            if (view22 != null) {
                                                                final ViewPropertyAnimator duration = view22.animate().setDuration(j3);
                                                                arrayList8.add(changeInfo.oldHolder);
                                                                duration.translationX(changeInfo.toX - changeInfo.fromX);
                                                                duration.translationY(changeInfo.toY - changeInfo.fromY);
                                                                final int i9 = 0;
                                                                duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationEnd(Animator animator) {
                                                                        switch (i9) {
                                                                            case 0:
                                                                                duration.setListener(null);
                                                                                View view6 = view22;
                                                                                view6.setAlpha(1.0f);
                                                                                view6.setTranslationX(0.0f);
                                                                                view6.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo2 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo2.oldHolder;
                                                                                DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator3;
                                                                                defaultItemAnimator4.dispatchAnimationFinished(viewHolder5);
                                                                                defaultItemAnimator4.mChangeAnimations.remove(changeInfo2.oldHolder);
                                                                                defaultItemAnimator4.dispatchFinishedWhenDone();
                                                                                return;
                                                                            default:
                                                                                duration.setListener(null);
                                                                                View view7 = view22;
                                                                                view7.setAlpha(1.0f);
                                                                                view7.setTranslationX(0.0f);
                                                                                view7.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo3 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo3.newHolder;
                                                                                DefaultItemAnimator defaultItemAnimator5 = defaultItemAnimator3;
                                                                                defaultItemAnimator5.dispatchAnimationFinished(viewHolder6);
                                                                                defaultItemAnimator5.mChangeAnimations.remove(changeInfo3.newHolder);
                                                                                defaultItemAnimator5.dispatchFinishedWhenDone();
                                                                                return;
                                                                        }
                                                                    }

                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationStart(Animator animator) {
                                                                        switch (i9) {
                                                                            case 0:
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo.oldHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                            default:
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo.newHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                        }
                                                                    }
                                                                }).start();
                                                            }
                                                            if (view5 != null) {
                                                                final ViewPropertyAnimator animate3 = view5.animate();
                                                                arrayList8.add(changeInfo.newHolder);
                                                                final int i10 = 1;
                                                                animate3.translationX(0.0f).translationY(0.0f).setDuration(j3).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationEnd(Animator animator) {
                                                                        switch (i10) {
                                                                            case 0:
                                                                                animate3.setListener(null);
                                                                                View view6 = view5;
                                                                                view6.setAlpha(1.0f);
                                                                                view6.setTranslationX(0.0f);
                                                                                view6.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo2 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo2.oldHolder;
                                                                                DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator3;
                                                                                defaultItemAnimator4.dispatchAnimationFinished(viewHolder5);
                                                                                defaultItemAnimator4.mChangeAnimations.remove(changeInfo2.oldHolder);
                                                                                defaultItemAnimator4.dispatchFinishedWhenDone();
                                                                                return;
                                                                            default:
                                                                                animate3.setListener(null);
                                                                                View view7 = view5;
                                                                                view7.setAlpha(1.0f);
                                                                                view7.setTranslationX(0.0f);
                                                                                view7.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo3 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo3.newHolder;
                                                                                DefaultItemAnimator defaultItemAnimator5 = defaultItemAnimator3;
                                                                                defaultItemAnimator5.dispatchAnimationFinished(viewHolder6);
                                                                                defaultItemAnimator5.mChangeAnimations.remove(changeInfo3.newHolder);
                                                                                defaultItemAnimator5.dispatchFinishedWhenDone();
                                                                                return;
                                                                        }
                                                                    }

                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationStart(Animator animator) {
                                                                        switch (i10) {
                                                                            case 0:
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo.oldHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                            default:
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo.newHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                        }
                                                                    }
                                                                }).start();
                                                            }
                                                        } else {
                                                            arrayList72.clear();
                                                            defaultItemAnimator3.mChangesList.remove(arrayList72);
                                                            return;
                                                        }
                                                    }
                                                default:
                                                    ArrayList arrayList9 = arrayList6;
                                                    Iterator it4 = arrayList9.iterator();
                                                    while (true) {
                                                        boolean hasNext3 = it4.hasNext();
                                                        DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator;
                                                        if (hasNext3) {
                                                            RecyclerView.ViewHolder viewHolder5 = (RecyclerView.ViewHolder) it4.next();
                                                            defaultItemAnimator4.getClass();
                                                            View view6 = viewHolder5.itemView;
                                                            ViewPropertyAnimator animate4 = view6.animate();
                                                            defaultItemAnimator4.mAddAnimations.add(viewHolder5);
                                                            animate4.alpha(1.0f).setDuration(defaultItemAnimator4.mAddDuration).setListener(new AnonymousClass4(viewHolder5, view6, animate4)).start();
                                                        } else {
                                                            arrayList9.clear();
                                                            defaultItemAnimator4.mAdditionsList.remove(arrayList9);
                                                            return;
                                                        }
                                                    }
                                            }
                                        }
                                    };
                                    if (!z22) {
                                        View view3 = ((DefaultItemAnimator.ChangeInfo) arrayList6.get(0)).oldHolder.itemView;
                                        WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                                        ViewCompat.Api16Impl.postOnAnimationDelayed(view3, runnable2, j2);
                                    } else {
                                        runnable2.run();
                                    }
                                }
                                if (!isEmpty4) {
                                    final ArrayList arrayList7 = new ArrayList();
                                    arrayList7.addAll(arrayList4);
                                    defaultItemAnimator.mAdditionsList.add(arrayList7);
                                    arrayList4.clear();
                                    final int i42 = 2;
                                    Runnable runnable3 = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final View view22;
                                            switch (i42) {
                                                case 0:
                                                    ArrayList arrayList62 = arrayList7;
                                                    Iterator it2 = arrayList62.iterator();
                                                    while (true) {
                                                        boolean hasNext = it2.hasNext();
                                                        final DefaultItemAnimator defaultItemAnimator2 = defaultItemAnimator;
                                                        if (hasNext) {
                                                            MoveInfo moveInfo = (MoveInfo) it2.next();
                                                            final RecyclerView.ViewHolder viewHolder2 = moveInfo.holder;
                                                            int i322 = moveInfo.fromX;
                                                            int i422 = moveInfo.fromY;
                                                            int i5 = moveInfo.toX;
                                                            int i6 = moveInfo.toY;
                                                            defaultItemAnimator2.getClass();
                                                            final View view32 = viewHolder2.itemView;
                                                            final int i7 = i5 - i322;
                                                            final int i8 = i6 - i422;
                                                            if (i7 != 0) {
                                                                view32.animate().translationX(0.0f);
                                                            }
                                                            if (i8 != 0) {
                                                                view32.animate().translationY(0.0f);
                                                            }
                                                            final ViewPropertyAnimator animate2 = view32.animate();
                                                            defaultItemAnimator2.mMoveAnimations.add(viewHolder2);
                                                            animate2.setDuration(defaultItemAnimator2.mMoveDuration).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.6
                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationCancel(Animator animator) {
                                                                    int i9 = i7;
                                                                    View view4 = view32;
                                                                    if (i9 != 0) {
                                                                        view4.setTranslationX(0.0f);
                                                                    }
                                                                    if (i8 != 0) {
                                                                        view4.setTranslationY(0.0f);
                                                                    }
                                                                }

                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationEnd(Animator animator) {
                                                                    animate2.setListener(null);
                                                                    DefaultItemAnimator defaultItemAnimator3 = DefaultItemAnimator.this;
                                                                    RecyclerView.ViewHolder viewHolder3 = viewHolder2;
                                                                    defaultItemAnimator3.dispatchAnimationFinished(viewHolder3);
                                                                    defaultItemAnimator3.mMoveAnimations.remove(viewHolder3);
                                                                    defaultItemAnimator3.dispatchFinishedWhenDone();
                                                                }

                                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                public final void onAnimationStart(Animator animator) {
                                                                    DefaultItemAnimator.this.getClass();
                                                                }
                                                            }).start();
                                                        } else {
                                                            arrayList62.clear();
                                                            defaultItemAnimator2.mMovesList.remove(arrayList62);
                                                            return;
                                                        }
                                                    }
                                                case 1:
                                                    ArrayList arrayList72 = arrayList7;
                                                    Iterator it3 = arrayList72.iterator();
                                                    while (true) {
                                                        boolean hasNext2 = it3.hasNext();
                                                        final DefaultItemAnimator defaultItemAnimator3 = defaultItemAnimator;
                                                        if (hasNext2) {
                                                            final ChangeInfo changeInfo = (ChangeInfo) it3.next();
                                                            ArrayList arrayList8 = defaultItemAnimator3.mChangeAnimations;
                                                            long j3 = defaultItemAnimator3.mChangeDuration;
                                                            RecyclerView.ViewHolder viewHolder3 = changeInfo.oldHolder;
                                                            View view4 = null;
                                                            if (viewHolder3 == null) {
                                                                view22 = null;
                                                            } else {
                                                                view22 = viewHolder3.itemView;
                                                            }
                                                            RecyclerView.ViewHolder viewHolder4 = changeInfo.newHolder;
                                                            if (viewHolder4 != null) {
                                                                view4 = viewHolder4.itemView;
                                                            }
                                                            final View view5 = view4;
                                                            if (view22 != null) {
                                                                final ViewPropertyAnimator duration = view22.animate().setDuration(j3);
                                                                arrayList8.add(changeInfo.oldHolder);
                                                                duration.translationX(changeInfo.toX - changeInfo.fromX);
                                                                duration.translationY(changeInfo.toY - changeInfo.fromY);
                                                                final int i9 = 0;
                                                                duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationEnd(Animator animator) {
                                                                        switch (i9) {
                                                                            case 0:
                                                                                duration.setListener(null);
                                                                                View view6 = view22;
                                                                                view6.setAlpha(1.0f);
                                                                                view6.setTranslationX(0.0f);
                                                                                view6.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo2 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo2.oldHolder;
                                                                                DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator3;
                                                                                defaultItemAnimator4.dispatchAnimationFinished(viewHolder5);
                                                                                defaultItemAnimator4.mChangeAnimations.remove(changeInfo2.oldHolder);
                                                                                defaultItemAnimator4.dispatchFinishedWhenDone();
                                                                                return;
                                                                            default:
                                                                                duration.setListener(null);
                                                                                View view7 = view22;
                                                                                view7.setAlpha(1.0f);
                                                                                view7.setTranslationX(0.0f);
                                                                                view7.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo3 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo3.newHolder;
                                                                                DefaultItemAnimator defaultItemAnimator5 = defaultItemAnimator3;
                                                                                defaultItemAnimator5.dispatchAnimationFinished(viewHolder6);
                                                                                defaultItemAnimator5.mChangeAnimations.remove(changeInfo3.newHolder);
                                                                                defaultItemAnimator5.dispatchFinishedWhenDone();
                                                                                return;
                                                                        }
                                                                    }

                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationStart(Animator animator) {
                                                                        switch (i9) {
                                                                            case 0:
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo.oldHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                            default:
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo.newHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                        }
                                                                    }
                                                                }).start();
                                                            }
                                                            if (view5 != null) {
                                                                final ViewPropertyAnimator animate3 = view5.animate();
                                                                arrayList8.add(changeInfo.newHolder);
                                                                final int i10 = 1;
                                                                animate3.translationX(0.0f).translationY(0.0f).setDuration(j3).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationEnd(Animator animator) {
                                                                        switch (i10) {
                                                                            case 0:
                                                                                animate3.setListener(null);
                                                                                View view6 = view5;
                                                                                view6.setAlpha(1.0f);
                                                                                view6.setTranslationX(0.0f);
                                                                                view6.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo2 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo2.oldHolder;
                                                                                DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator3;
                                                                                defaultItemAnimator4.dispatchAnimationFinished(viewHolder5);
                                                                                defaultItemAnimator4.mChangeAnimations.remove(changeInfo2.oldHolder);
                                                                                defaultItemAnimator4.dispatchFinishedWhenDone();
                                                                                return;
                                                                            default:
                                                                                animate3.setListener(null);
                                                                                View view7 = view5;
                                                                                view7.setAlpha(1.0f);
                                                                                view7.setTranslationX(0.0f);
                                                                                view7.setTranslationY(0.0f);
                                                                                ChangeInfo changeInfo3 = changeInfo;
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo3.newHolder;
                                                                                DefaultItemAnimator defaultItemAnimator5 = defaultItemAnimator3;
                                                                                defaultItemAnimator5.dispatchAnimationFinished(viewHolder6);
                                                                                defaultItemAnimator5.mChangeAnimations.remove(changeInfo3.newHolder);
                                                                                defaultItemAnimator5.dispatchFinishedWhenDone();
                                                                                return;
                                                                        }
                                                                    }

                                                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                                    public final void onAnimationStart(Animator animator) {
                                                                        switch (i10) {
                                                                            case 0:
                                                                                RecyclerView.ViewHolder viewHolder5 = changeInfo.oldHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                            default:
                                                                                RecyclerView.ViewHolder viewHolder6 = changeInfo.newHolder;
                                                                                defaultItemAnimator3.getClass();
                                                                                return;
                                                                        }
                                                                    }
                                                                }).start();
                                                            }
                                                        } else {
                                                            arrayList72.clear();
                                                            defaultItemAnimator3.mChangesList.remove(arrayList72);
                                                            return;
                                                        }
                                                    }
                                                default:
                                                    ArrayList arrayList9 = arrayList7;
                                                    Iterator it4 = arrayList9.iterator();
                                                    while (true) {
                                                        boolean hasNext3 = it4.hasNext();
                                                        DefaultItemAnimator defaultItemAnimator4 = defaultItemAnimator;
                                                        if (hasNext3) {
                                                            RecyclerView.ViewHolder viewHolder5 = (RecyclerView.ViewHolder) it4.next();
                                                            defaultItemAnimator4.getClass();
                                                            View view6 = viewHolder5.itemView;
                                                            ViewPropertyAnimator animate4 = view6.animate();
                                                            defaultItemAnimator4.mAddAnimations.add(viewHolder5);
                                                            animate4.alpha(1.0f).setDuration(defaultItemAnimator4.mAddDuration).setListener(new AnonymousClass4(viewHolder5, view6, animate4)).start();
                                                        } else {
                                                            arrayList9.clear();
                                                            defaultItemAnimator4.mAdditionsList.remove(arrayList9);
                                                            return;
                                                        }
                                                    }
                                            }
                                        }
                                    };
                                    if (z22 && isEmpty2 && isEmpty3) {
                                        runnable3.run();
                                    } else {
                                        long j3 = 0;
                                        if (z22) {
                                            j2 = 0;
                                        }
                                        if (!isEmpty2) {
                                            j = defaultItemAnimator.mMoveDuration;
                                        } else {
                                            j = 0;
                                        }
                                        if (!isEmpty3) {
                                            j3 = defaultItemAnimator.mChangeDuration;
                                        }
                                        long max = Math.max(j, j3) + j2;
                                        z2 = false;
                                        View view4 = ((ViewHolder) arrayList7.get(0)).itemView;
                                        WeakHashMap weakHashMap3 = ViewCompat.sViewPropertyAnimatorMap;
                                        ViewCompat.Api16Impl.postOnAnimationDelayed(view4, runnable3, max);
                                        recyclerView.mPostedAnimatorRunner = z2;
                                        return;
                                    }
                                }
                            }
                        }
                        z2 = false;
                        recyclerView.mPostedAnimatorRunner = z2;
                        return;
                }
            }
        };
        this.mViewInfoProcessCallback = new AnonymousClass4();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 26) {
            Method method = ViewConfigurationCompat.sGetScaledScrollFactorMethod;
            legacyScrollFactor = ViewConfigurationCompat.Api26Impl.getScaledHorizontalScrollFactor(viewConfiguration);
        } else {
            legacyScrollFactor = ViewConfigurationCompat.getLegacyScrollFactor(viewConfiguration, context);
        }
        this.mScaledHorizontalScrollFactor = legacyScrollFactor;
        if (i4 >= 26) {
            legacyScrollFactor2 = ViewConfigurationCompat.Api26Impl.getScaledVerticalScrollFactor(viewConfiguration);
        } else {
            legacyScrollFactor2 = ViewConfigurationCompat.getLegacyScrollFactor(viewConfiguration, context);
        }
        this.mScaledVerticalScrollFactor = legacyScrollFactor2;
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        obj.mListener = anonymousClass4;
        this.mAdapterHelper = new AdapterHelper(new AnonymousClass4());
        this.mChildHelper = new MenuHostHelper(new AnonymousClass4());
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        if ((i4 >= 26 ? ViewCompat.Api26Impl.getImportantForAutofill(this) : 0) == 0 && i4 >= 26) {
            ViewCompat.Api26Impl.setImportantForAutofill(this, 8);
        }
        if (ViewCompat.Api16Impl.getImportantForAccessibility(this) == 0) {
            ViewCompat.Api16Impl.setImportantForAccessibility(this, 1);
        }
        this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate = new RecyclerViewAccessibilityDelegate(this);
        this.mAccessibilityDelegate = recyclerViewAccessibilityDelegate;
        ViewCompat.setAccessibilityDelegate(this, recyclerViewAccessibilityDelegate);
        int[] iArr = R$styleable.RecyclerView;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        if (i4 >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, i, 0);
        }
        String string = obtainStyledAttributes.getString(8);
        if (obtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.mClipToPadding = obtainStyledAttributes.getBoolean(1, true);
        if (obtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) obtainStyledAttributes.getDrawable(6);
            Drawable drawable = obtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) obtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = obtainStyledAttributes.getDrawable(5);
            if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
                Resources resources = getContext().getResources();
                c2 = 2;
                attributeSet2 = attributeSet;
                i2 = i;
                z = 1;
                typedArray = obtainStyledAttributes;
                i3 = 4;
                c = 3;
                new FastScroller(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.portal.wg.lite.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.portal.wg.lite.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.portal.wg.lite.R.dimen.fastscroll_margin));
            } else {
                throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + exceptionLabel());
            }
        } else {
            i2 = i;
            typedArray = obtainStyledAttributes;
            c = 3;
            z = 1;
            c2 = 2;
            attributeSet2 = attributeSet;
            i3 = 4;
        }
        typedArray.recycle();
        if (string != null) {
            String trim = string.trim();
            if (!trim.isEmpty()) {
                if (trim.charAt(0) == '.') {
                    trim = context.getPackageName() + trim;
                } else if (!trim.contains(".")) {
                    trim = RecyclerView.class.getPackage().getName() + '.' + trim;
                }
                String str = trim;
                try {
                    if (isInEditMode()) {
                        classLoader = getClass().getClassLoader();
                    } else {
                        classLoader = context.getClassLoader();
                    }
                    Class asSubclass = Class.forName(str, false, classLoader).asSubclass(LayoutManager.class);
                    try {
                        constructor = asSubclass.getConstructor(LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE);
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = context;
                        objArr2[z] = attributeSet2;
                        objArr2[c2] = Integer.valueOf(i2);
                        objArr2[c] = 0;
                        objArr = objArr2;
                    } catch (NoSuchMethodException e) {
                        try {
                            constructor = asSubclass.getConstructor(null);
                        } catch (NoSuchMethodException e2) {
                            e2.initCause(e);
                            throw new IllegalStateException(attributeSet2.getPositionDescription() + ": Error creating LayoutManager " + str, e2);
                        }
                    }
                    constructor.setAccessible(z);
                    setLayoutManager((LayoutManager) constructor.newInstance(objArr));
                } catch (ClassCastException e3) {
                    throw new IllegalStateException(attributeSet2.getPositionDescription() + ": Class is not a LayoutManager " + str, e3);
                } catch (ClassNotFoundException e4) {
                    throw new IllegalStateException(attributeSet2.getPositionDescription() + ": Unable to find LayoutManager " + str, e4);
                } catch (IllegalAccessException e5) {
                    throw new IllegalStateException(attributeSet2.getPositionDescription() + ": Cannot access non-public constructor " + str, e5);
                } catch (InstantiationException e6) {
                    throw new IllegalStateException(attributeSet2.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e6);
                } catch (InvocationTargetException e7) {
                    throw new IllegalStateException(attributeSet2.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e7);
                }
            }
        }
        int i5 = Build.VERSION.SDK_INT;
        int[] iArr2 = NESTED_SCROLLING_ATTRS;
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet2, iArr2, i2, 0);
        if (i5 >= 29) {
            saveAttributeDataForStyleable(context, iArr2, attributeSet2, obtainStyledAttributes2, i2, 0);
        }
        boolean z2 = obtainStyledAttributes2.getBoolean(0, true);
        obtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z2);
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public class LayoutParams extends ViewGroup.MarginLayoutParams {
        public final Rect mDecorInsets;
        public boolean mInsetsDirty;
        public boolean mPendingInvalidate;
        public ViewHolder mViewHolder;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.mDecorInsets = new Rect();
            this.mInsetsDirty = true;
            this.mPendingInvalidate = false;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.mDecorInsets = new Rect();
            this.mInsetsDirty = true;
            this.mPendingInvalidate = false;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.mDecorInsets = new Rect();
            this.mInsetsDirty = true;
            this.mPendingInvalidate = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.mDecorInsets = new Rect();
            this.mInsetsDirty = true;
            this.mPendingInvalidate = false;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.LayoutParams) layoutParams);
            this.mDecorInsets = new Rect();
            this.mInsetsDirty = true;
            this.mPendingInvalidate = false;
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        LayoutManager layoutManager = this.mLayout;
        if (layoutManager != null) {
            return layoutManager.generateLayoutParams(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class LayoutManager {
        public MenuHostHelper mChildHelper;
        public int mHeight;
        public int mHeightMode;
        public final KeyPair mHorizontalBoundCheck;
        public boolean mIsAttachedToWindow;
        public final boolean mItemPrefetchEnabled;
        public final boolean mMeasurementCacheEnabled;
        public int mPrefetchMaxCountObserved;
        public boolean mPrefetchMaxObservedInInitialPrefetch;
        public RecyclerView mRecyclerView;
        public boolean mRequestedSimpleAnimations;
        public LinearSmoothScroller mSmoothScroller;
        public final KeyPair mVerticalBoundCheck;
        public int mWidth;
        public int mWidthMode;

        /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
        /* renamed from: androidx.recyclerview.widget.RecyclerView$LayoutManager$1 */
        /* loaded from: classes.dex */
        public final class AnonymousClass1 {
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ LayoutManager this$0;

            public /* synthetic */ AnonymousClass1(LayoutManager layoutManager, int i) {
                this.$r8$classId = i;
                this.this$0 = layoutManager;
            }

            public final int getChildEnd(View view) {
                int right;
                int i;
                switch (this.$r8$classId) {
                    case 0:
                        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
                        right = view.getRight() + ((LayoutParams) view.getLayoutParams()).mDecorInsets.right;
                        i = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                        break;
                    default:
                        LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
                        right = view.getBottom() + ((LayoutParams) view.getLayoutParams()).mDecorInsets.bottom;
                        i = ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        break;
                }
                return right + i;
            }

            public final int getChildStart(View view) {
                int left;
                int i;
                switch (this.$r8$classId) {
                    case 0:
                        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
                        left = view.getLeft() - ((LayoutParams) view.getLayoutParams()).mDecorInsets.left;
                        i = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                        break;
                    default:
                        LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
                        left = view.getTop() - ((LayoutParams) view.getLayoutParams()).mDecorInsets.top;
                        i = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                        break;
                }
                return left - i;
            }

            public final int getParentEnd() {
                int i;
                int paddingRight;
                switch (this.$r8$classId) {
                    case 0:
                        LayoutManager layoutManager = this.this$0;
                        i = layoutManager.mWidth;
                        paddingRight = layoutManager.getPaddingRight();
                        break;
                    default:
                        LayoutManager layoutManager2 = this.this$0;
                        i = layoutManager2.mHeight;
                        paddingRight = layoutManager2.getPaddingBottom();
                        break;
                }
                return i - paddingRight;
            }

            public final int getParentStart() {
                switch (this.$r8$classId) {
                    case 0:
                        return this.this$0.getPaddingLeft();
                    default:
                        return this.this$0.getPaddingTop();
                }
            }
        }

        /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
        /* loaded from: classes.dex */
        public final class Properties {
            public int orientation;
            public boolean reverseLayout;
            public int spanCount;
            public boolean stackFromEnd;
        }

        public LayoutManager() {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this, 0);
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(this, 1);
            this.mHorizontalBoundCheck = new KeyPair(anonymousClass1);
            this.mVerticalBoundCheck = new KeyPair(anonymousClass12);
            this.mRequestedSimpleAnimations = false;
            this.mIsAttachedToWindow = false;
            this.mMeasurementCacheEnabled = true;
            this.mItemPrefetchEnabled = true;
        }

        public static int chooseSize(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode != Integer.MIN_VALUE) {
                if (mode != 1073741824) {
                    return Math.max(i2, i3);
                }
                return size;
            }
            return Math.min(size, Math.max(i2, i3));
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0018, code lost:
        
            if (r5 == 1073741824) goto L37;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int getChildMeasureSpec(int i, int i2, int i3, int i4, boolean z) {
            int max = Math.max(0, i - i3);
            if (z) {
                if (i4 < 0) {
                    if (i4 == -1) {
                        if (i2 != Integer.MIN_VALUE) {
                            if (i2 != 0) {
                            }
                        }
                        i4 = max;
                    }
                    i2 = 0;
                    i4 = 0;
                }
                i2 = 1073741824;
            } else {
                if (i4 < 0) {
                    if (i4 != -1) {
                        if (i4 == -2) {
                            if (i2 != Integer.MIN_VALUE && i2 != 1073741824) {
                                i4 = max;
                                i2 = 0;
                            } else {
                                i4 = max;
                                i2 = Integer.MIN_VALUE;
                            }
                        }
                        i2 = 0;
                        i4 = 0;
                    }
                    i4 = max;
                }
                i2 = 1073741824;
            }
            return View.MeasureSpec.makeMeasureSpec(i4, i2);
        }

        public static int getPosition(View view) {
            return ((LayoutParams) view.getLayoutParams()).mViewHolder.getLayoutPosition();
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [androidx.recyclerview.widget.RecyclerView$LayoutManager$Properties, java.lang.Object] */
        public static Properties getProperties(Context context, AttributeSet attributeSet, int i, int i2) {
            ?? obj = new Object();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RecyclerView, i, i2);
            obj.orientation = obtainStyledAttributes.getInt(0, 1);
            obj.spanCount = obtainStyledAttributes.getInt(10, 1);
            obj.reverseLayout = obtainStyledAttributes.getBoolean(9, false);
            obj.stackFromEnd = obtainStyledAttributes.getBoolean(11, false);
            obtainStyledAttributes.recycle();
            return obj;
        }

        public static boolean isMeasurementUpToDate(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode != Integer.MIN_VALUE) {
                if (mode == 0) {
                    return true;
                }
                if (mode != 1073741824 || size != i) {
                    return false;
                }
                return true;
            }
            if (size < i) {
                return false;
            }
            return true;
        }

        public static void layoutDecoratedWithMargins(View view, int i, int i2, int i3, int i4) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect rect = layoutParams.mDecorInsets;
            view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        }

        public final void addViewInt(View view, int i, boolean z) {
            int countOnesBefore;
            ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (!z && !childViewHolderInt.isRemoved()) {
                this.mRecyclerView.mViewInfoStore.removeFromDisappearedInLayout(childViewHolderInt);
            } else {
                SimpleArrayMap simpleArrayMap = (SimpleArrayMap) this.mRecyclerView.mViewInfoStore.privateKey;
                ViewInfoStore$InfoRecord viewInfoStore$InfoRecord = (ViewInfoStore$InfoRecord) simpleArrayMap.get(childViewHolderInt);
                if (viewInfoStore$InfoRecord == null) {
                    viewInfoStore$InfoRecord = ViewInfoStore$InfoRecord.obtain();
                    simpleArrayMap.put(childViewHolderInt, viewInfoStore$InfoRecord);
                }
                viewInfoStore$InfoRecord.flags |= 1;
            }
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (!childViewHolderInt.wasReturnedFromScrap() && !childViewHolderInt.isScrap()) {
                int i2 = -1;
                if (view.getParent() == this.mRecyclerView) {
                    MenuHostHelper menuHostHelper = this.mChildHelper;
                    ChildHelper$Bucket childHelper$Bucket = (ChildHelper$Bucket) menuHostHelper.mMenuProviders;
                    int indexOfChild = RecyclerView.this.indexOfChild(view);
                    if (indexOfChild == -1 || childHelper$Bucket.get(indexOfChild)) {
                        countOnesBefore = -1;
                    } else {
                        countOnesBefore = indexOfChild - childHelper$Bucket.countOnesBefore(indexOfChild);
                    }
                    if (i == -1) {
                        i = this.mChildHelper.getChildCount();
                    }
                    if (countOnesBefore != -1) {
                        if (countOnesBefore != i) {
                            LayoutManager layoutManager = this.mRecyclerView.mLayout;
                            View childAt = layoutManager.getChildAt(countOnesBefore);
                            if (childAt != null) {
                                layoutManager.getChildAt(countOnesBefore);
                                layoutManager.mChildHelper.detachViewFromParent(countOnesBefore);
                                LayoutParams layoutParams2 = (LayoutParams) childAt.getLayoutParams();
                                ViewHolder childViewHolderInt2 = RecyclerView.getChildViewHolderInt(childAt);
                                if (childViewHolderInt2.isRemoved()) {
                                    SimpleArrayMap simpleArrayMap2 = (SimpleArrayMap) layoutManager.mRecyclerView.mViewInfoStore.privateKey;
                                    ViewInfoStore$InfoRecord viewInfoStore$InfoRecord2 = (ViewInfoStore$InfoRecord) simpleArrayMap2.get(childViewHolderInt2);
                                    if (viewInfoStore$InfoRecord2 == null) {
                                        viewInfoStore$InfoRecord2 = ViewInfoStore$InfoRecord.obtain();
                                        simpleArrayMap2.put(childViewHolderInt2, viewInfoStore$InfoRecord2);
                                    }
                                    viewInfoStore$InfoRecord2.flags = 1 | viewInfoStore$InfoRecord2.flags;
                                } else {
                                    layoutManager.mRecyclerView.mViewInfoStore.removeFromDisappearedInLayout(childViewHolderInt2);
                                }
                                layoutManager.mChildHelper.attachViewToParent(childAt, i, layoutParams2, childViewHolderInt2.isRemoved());
                            } else {
                                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + countOnesBefore + layoutManager.mRecyclerView.toString());
                            }
                        }
                    } else {
                        throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.mRecyclerView.indexOfChild(view) + this.mRecyclerView.exceptionLabel());
                    }
                } else {
                    this.mChildHelper.addView(view, i, false);
                    layoutParams.mInsetsDirty = true;
                    LinearSmoothScroller linearSmoothScroller = this.mSmoothScroller;
                    if (linearSmoothScroller != null && linearSmoothScroller.mRunning) {
                        linearSmoothScroller.mRecyclerView.getClass();
                        ViewHolder childViewHolderInt3 = RecyclerView.getChildViewHolderInt(view);
                        if (childViewHolderInt3 != null) {
                            i2 = childViewHolderInt3.getLayoutPosition();
                        }
                        if (i2 == linearSmoothScroller.mTargetPosition) {
                            linearSmoothScroller.mTargetView = view;
                        }
                    }
                }
            } else {
                if (childViewHolderInt.isScrap()) {
                    childViewHolderInt.mScrapContainer.unscrapView(childViewHolderInt);
                } else {
                    childViewHolderInt.mFlags &= -33;
                }
                this.mChildHelper.attachViewToParent(view, i, view.getLayoutParams(), false);
            }
            if (layoutParams.mPendingInvalidate) {
                childViewHolderInt.itemView.invalidate();
                layoutParams.mPendingInvalidate = false;
            }
        }

        public void assertNotInLayoutOrScroll(String str) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.assertNotInLayoutOrScroll(str);
            }
        }

        public abstract boolean canScrollHorizontally();

        public abstract boolean canScrollVertically();

        public boolean checkLayoutParams(LayoutParams layoutParams) {
            if (layoutParams != null) {
                return true;
            }
            return false;
        }

        public abstract int computeHorizontalScrollExtent(State state);

        public abstract int computeHorizontalScrollOffset(State state);

        public abstract int computeHorizontalScrollRange(State state);

        public abstract int computeVerticalScrollExtent(State state);

        public abstract int computeVerticalScrollOffset(State state);

        public abstract int computeVerticalScrollRange(State state);

        public final void detachAndScrapAttachedViews(Recycler recycler) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = getChildAt(childCount);
                ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt);
                if (!childViewHolderInt.shouldIgnore()) {
                    if (childViewHolderInt.isInvalid() && !childViewHolderInt.isRemoved() && !this.mRecyclerView.mAdapter.mTitleOptionalHint) {
                        removeViewAt(childCount);
                        recycler.recycleViewHolderInternal(childViewHolderInt);
                    } else {
                        getChildAt(childCount);
                        this.mChildHelper.detachViewFromParent(childCount);
                        recycler.scrapView(childAt);
                        this.mRecyclerView.mViewInfoStore.removeFromDisappearedInLayout(childViewHolderInt);
                    }
                }
            }
        }

        public View findViewByPosition(int i) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt);
                if (childViewHolderInt != null && childViewHolderInt.getLayoutPosition() == i && !childViewHolderInt.shouldIgnore() && (this.mRecyclerView.mState.mInPreLayout || !childViewHolderInt.isRemoved())) {
                    return childAt;
                }
            }
            return null;
        }

        public abstract LayoutParams generateDefaultLayoutParams();

        public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof LayoutParams) {
                return new LayoutParams((LayoutParams) layoutParams);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            }
            return new LayoutParams(layoutParams);
        }

        public final View getChildAt(int i) {
            MenuHostHelper menuHostHelper = this.mChildHelper;
            if (menuHostHelper != null) {
                return menuHostHelper.getChildAt(i);
            }
            return null;
        }

        public final int getChildCount() {
            MenuHostHelper menuHostHelper = this.mChildHelper;
            if (menuHostHelper != null) {
                return menuHostHelper.getChildCount();
            }
            return 0;
        }

        public int getColumnCountForAccessibility(Recycler recycler, State state) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null && recyclerView.mAdapter != null && canScrollHorizontally()) {
                return this.mRecyclerView.mAdapter.getItemCount();
            }
            return 1;
        }

        public void getDecoratedBoundsWithMargins(View view, Rect rect) {
            RecyclerView.getDecoratedBoundsWithMarginsInt(view, rect);
        }

        public final int getItemCount() {
            ActionMode actionMode;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                actionMode = recyclerView.mAdapter;
            } else {
                actionMode = null;
            }
            if (actionMode != null) {
                return actionMode.getItemCount();
            }
            return 0;
        }

        public final int getLayoutDirection() {
            RecyclerView recyclerView = this.mRecyclerView;
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            return ViewCompat.Api17Impl.getLayoutDirection(recyclerView);
        }

        public final int getPaddingBottom() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public final int getPaddingLeft() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public final int getPaddingRight() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public final int getPaddingTop() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int getRowCountForAccessibility(Recycler recycler, State state) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null && recyclerView.mAdapter != null && canScrollVertically()) {
                return this.mRecyclerView.mAdapter.getItemCount();
            }
            return 1;
        }

        public final void getTransformedBoundingBox(View view, Rect rect) {
            Matrix matrix;
            Rect rect2 = ((LayoutParams) view.getLayoutParams()).mDecorInsets;
            rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            if (this.mRecyclerView != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.mRecyclerView.mTempRectF;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public boolean isAutoMeasureEnabled() {
            return false;
        }

        public void offsetChildrenHorizontal(int i) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                int childCount = recyclerView.mChildHelper.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    recyclerView.mChildHelper.getChildAt(i2).offsetLeftAndRight(i);
                }
            }
        }

        public void offsetChildrenVertical(int i) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                int childCount = recyclerView.mChildHelper.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    recyclerView.mChildHelper.getChildAt(i2).offsetTopAndBottom(i);
                }
            }
        }

        public abstract void onDetachedFromWindow(RecyclerView recyclerView);

        public abstract View onFocusSearchFailed(View view, int i, Recycler recycler, State state);

        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.mRecyclerView;
            Recycler recycler = recyclerView.mRecycler;
            if (accessibilityEvent != null) {
                boolean z = true;
                if (!recyclerView.canScrollVertically(1) && !this.mRecyclerView.canScrollVertically(-1) && !this.mRecyclerView.canScrollHorizontally(-1) && !this.mRecyclerView.canScrollHorizontally(1)) {
                    z = false;
                }
                accessibilityEvent.setScrollable(z);
                ActionMode actionMode = this.mRecyclerView.mAdapter;
                if (actionMode != null) {
                    accessibilityEvent.setItemCount(actionMode.getItemCount());
                }
            }
        }

        public final void onInitializeAccessibilityNodeInfoForItem(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt == null || childViewHolderInt.isRemoved()) {
                return;
            }
            MenuHostHelper menuHostHelper = this.mChildHelper;
            if (((ArrayList) menuHostHelper.mProviderToLifecycleContainers).contains(childViewHolderInt.itemView)) {
                return;
            }
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityNodeInfoForItem(recyclerView.mRecycler, recyclerView.mState, view, accessibilityNodeInfoCompat);
        }

        public abstract void onLayoutChildren(Recycler recycler, State state);

        public abstract void onLayoutCompleted(State state);

        public Parcelable onSaveInstanceState() {
            return null;
        }

        public final void removeAndRecycleAllViews(Recycler recycler) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                if (!RecyclerView.getChildViewHolderInt(getChildAt(childCount)).shouldIgnore()) {
                    View childAt = getChildAt(childCount);
                    removeViewAt(childCount);
                    recycler.recycleView(childAt);
                }
            }
        }

        public final void removeAndRecycleScrapInt(Recycler recycler) {
            ArrayList arrayList = recycler.mAttachedScrap;
            int size = arrayList.size();
            for (int i = size - 1; i >= 0; i--) {
                View view = ((ViewHolder) arrayList.get(i)).itemView;
                ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
                if (!childViewHolderInt.shouldIgnore()) {
                    childViewHolderInt.setIsRecyclable(false);
                    if (childViewHolderInt.isTmpDetached()) {
                        this.mRecyclerView.removeDetachedView(view, false);
                    }
                    DefaultItemAnimator defaultItemAnimator = this.mRecyclerView.mItemAnimator;
                    if (defaultItemAnimator != null) {
                        defaultItemAnimator.endAnimation(childViewHolderInt);
                    }
                    childViewHolderInt.setIsRecyclable(true);
                    ViewHolder childViewHolderInt2 = RecyclerView.getChildViewHolderInt(view);
                    childViewHolderInt2.mScrapContainer = null;
                    childViewHolderInt2.mInChangeScrap = false;
                    childViewHolderInt2.mFlags &= -33;
                    recycler.recycleViewHolderInternal(childViewHolderInt2);
                }
            }
            arrayList.clear();
            ArrayList arrayList2 = recycler.mChangedScrap;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
            if (size > 0) {
                this.mRecyclerView.invalidate();
            }
        }

        public final void removeAndRecycleView(View view, Recycler recycler) {
            MenuHostHelper menuHostHelper = this.mChildHelper;
            AnonymousClass4 anonymousClass4 = (AnonymousClass4) menuHostHelper.mOnInvalidateMenuCallback;
            int indexOfChild = RecyclerView.this.indexOfChild(view);
            if (indexOfChild >= 0) {
                if (((ChildHelper$Bucket) menuHostHelper.mMenuProviders).remove(indexOfChild)) {
                    menuHostHelper.unhideViewInternal(view);
                }
                anonymousClass4.removeViewAt(indexOfChild);
            }
            recycler.recycleView(view);
        }

        public final void removeViewAt(int i) {
            if (getChildAt(i) != null) {
                MenuHostHelper menuHostHelper = this.mChildHelper;
                int offset = menuHostHelper.getOffset(i);
                AnonymousClass4 anonymousClass4 = (AnonymousClass4) menuHostHelper.mOnInvalidateMenuCallback;
                View childAt = RecyclerView.this.getChildAt(offset);
                if (childAt != null) {
                    if (((ChildHelper$Bucket) menuHostHelper.mMenuProviders).remove(offset)) {
                        menuHostHelper.unhideViewInternal(childAt);
                    }
                    anonymousClass4.removeViewAt(offset);
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x00ab, code lost:
        
            if ((r5.bottom - r10) > r2) goto L65;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int paddingRight = this.mWidth - getPaddingRight();
            int paddingBottom = this.mHeight - getPaddingBottom();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int width = rect.width() + left;
            int height = rect.height() + top;
            int i = left - paddingLeft;
            int min = Math.min(0, i);
            int i2 = top - paddingTop;
            int min2 = Math.min(0, i2);
            int i3 = width - paddingRight;
            int max = Math.max(0, i3);
            int max2 = Math.max(0, height - paddingBottom);
            if (getLayoutDirection() == 1) {
                if (max == 0) {
                    max = Math.max(min, i3);
                }
            } else {
                if (min == 0) {
                    min = Math.min(i, max);
                }
                max = min;
            }
            if (min2 == 0) {
                min2 = Math.min(i2, max2);
            }
            int[] iArr = {max, min2};
            int i4 = iArr[0];
            int i5 = iArr[1];
            if (z2) {
                View focusedChild = recyclerView.getFocusedChild();
                if (focusedChild != null) {
                    int paddingLeft2 = getPaddingLeft();
                    int paddingTop2 = getPaddingTop();
                    int paddingRight2 = this.mWidth - getPaddingRight();
                    int paddingBottom2 = this.mHeight - getPaddingBottom();
                    Rect rect2 = this.mRecyclerView.mTempRect;
                    getDecoratedBoundsWithMargins(focusedChild, rect2);
                    if (rect2.left - i4 < paddingRight2) {
                        if (rect2.right - i4 > paddingLeft2) {
                            if (rect2.top - i5 < paddingBottom2) {
                            }
                        }
                    }
                }
                return false;
            }
            if (i4 != 0 || i5 != 0) {
                if (z) {
                    recyclerView.scrollBy(i4, i5);
                    return true;
                }
                recyclerView.smoothScrollBy$1(i4, i5, false);
                return true;
            }
            return false;
        }

        public final void requestLayout() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public abstract int scrollHorizontallyBy(int i, Recycler recycler, State state);

        public abstract void scrollToPosition(int i);

        public abstract int scrollVerticallyBy(int i, Recycler recycler, State state);

        public final void setExactMeasureSpecsFrom(RecyclerView recyclerView) {
            setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public final void setMeasureSpecs(int i, int i2) {
            this.mWidth = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            this.mWidthMode = mode;
            if (mode == 0) {
                int[] iArr = RecyclerView.NESTED_SCROLLING_ATTRS;
            }
            this.mHeight = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.mHeightMode = mode2;
            if (mode2 == 0) {
                int[] iArr2 = RecyclerView.NESTED_SCROLLING_ATTRS;
            }
        }

        public void setMeasuredDimension(Rect rect, int i, int i2) {
            int paddingRight = getPaddingRight() + getPaddingLeft() + rect.width();
            int paddingBottom = getPaddingBottom() + getPaddingTop() + rect.height();
            RecyclerView recyclerView = this.mRecyclerView;
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            this.mRecyclerView.setMeasuredDimension(chooseSize(i, paddingRight, ViewCompat.Api16Impl.getMinimumWidth(recyclerView)), chooseSize(i2, paddingBottom, ViewCompat.Api16Impl.getMinimumHeight(this.mRecyclerView)));
        }

        public final void setMeasuredDimensionFromChildren(int i, int i2) {
            int childCount = getChildCount();
            if (childCount == 0) {
                this.mRecyclerView.defaultOnMeasure(i, i2);
                return;
            }
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MAX_VALUE;
            int i5 = Integer.MIN_VALUE;
            int i6 = Integer.MAX_VALUE;
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                Rect rect = this.mRecyclerView.mTempRect;
                getDecoratedBoundsWithMargins(childAt, rect);
                int i8 = rect.left;
                if (i8 < i6) {
                    i6 = i8;
                }
                int i9 = rect.right;
                if (i9 > i3) {
                    i3 = i9;
                }
                int i10 = rect.top;
                if (i10 < i4) {
                    i4 = i10;
                }
                int i11 = rect.bottom;
                if (i11 > i5) {
                    i5 = i11;
                }
            }
            this.mRecyclerView.mTempRect.set(i6, i4, i3, i5);
            setMeasuredDimension(this.mRecyclerView.mTempRect, i, i2);
        }

        public final void setRecyclerView(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.mRecyclerView = null;
                this.mChildHelper = null;
                this.mWidth = 0;
                this.mHeight = 0;
            } else {
                this.mRecyclerView = recyclerView;
                this.mChildHelper = recyclerView.mChildHelper;
                this.mWidth = recyclerView.getWidth();
                this.mHeight = recyclerView.getHeight();
            }
            this.mWidthMode = 1073741824;
            this.mHeightMode = 1073741824;
        }

        public final boolean shouldMeasureChild(View view, int i, int i2, LayoutParams layoutParams) {
            if (!view.isLayoutRequested() && this.mMeasurementCacheEnabled && isMeasurementUpToDate(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) && isMeasurementUpToDate(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height)) {
                return false;
            }
            return true;
        }

        public boolean shouldMeasureTwice() {
            return false;
        }

        public final boolean shouldReMeasureChild(View view, int i, int i2, LayoutParams layoutParams) {
            if (this.mMeasurementCacheEnabled && isMeasurementUpToDate(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) && isMeasurementUpToDate(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height)) {
                return false;
            }
            return true;
        }

        public abstract void smoothScrollToPosition(RecyclerView recyclerView, int i);

        public final void startSmoothScroll(LinearSmoothScroller linearSmoothScroller) {
            LinearSmoothScroller linearSmoothScroller2 = this.mSmoothScroller;
            if (linearSmoothScroller2 != null && linearSmoothScroller != linearSmoothScroller2 && linearSmoothScroller2.mRunning) {
                linearSmoothScroller2.stop();
            }
            this.mSmoothScroller = linearSmoothScroller;
            RecyclerView recyclerView = this.mRecyclerView;
            ViewFlinger viewFlinger = recyclerView.mViewFlinger;
            RecyclerView.this.removeCallbacks(viewFlinger);
            viewFlinger.mOverScroller.abortAnimation();
            if (linearSmoothScroller.mStarted) {
                Log.w("RecyclerView", "An instance of " + linearSmoothScroller.getClass().getSimpleName() + " was started more than once. Each instance of" + linearSmoothScroller.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            linearSmoothScroller.mRecyclerView = recyclerView;
            linearSmoothScroller.mLayoutManager = this;
            int i = linearSmoothScroller.mTargetPosition;
            if (i != -1) {
                recyclerView.mState.mTargetPosition = i;
                linearSmoothScroller.mRunning = true;
                linearSmoothScroller.mPendingInitialRun = true;
                linearSmoothScroller.mTargetView = recyclerView.mLayout.findViewByPosition(i);
                linearSmoothScroller.mRecyclerView.mViewFlinger.postOnAnimation();
                linearSmoothScroller.mStarted = true;
                return;
            }
            throw new IllegalArgumentException("Invalid target position");
        }

        public boolean supportsPredictiveItemAnimations() {
            return false;
        }

        public LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
            return new LayoutParams(context, attributeSet);
        }

        public void onInitializeAccessibilityNodeInfoForItem(Recycler recycler, State state, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(canScrollVertically() ? getPosition(view) : 0, 1, canScrollHorizontally() ? getPosition(view) : 0, 1, false));
        }

        public void onAttachedToWindow(RecyclerView recyclerView) {
        }

        public void onRestoreInstanceState(Parcelable parcelable) {
        }

        public void onScrollStateChanged(int i) {
        }

        public void onItemsChanged() {
        }

        public void collectInitialPrefetchPositions(int i, CircularArray circularArray) {
        }

        public void onItemsAdded(int i, int i2) {
        }

        public void onItemsMoved(int i, int i2) {
        }

        public void onItemsRemoved(int i, int i2) {
        }

        public void onItemsUpdated(int i, int i2) {
        }

        public void collectAdjacentPrefetchPositions(int i, int i2, State state, CircularArray circularArray) {
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class ItemDecoration {
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView) {
            ((LayoutParams) view.getLayoutParams()).mViewHolder.getClass();
            rect.set(0, 0, 0, 0);
        }

        public void onDraw(Canvas canvas, RecyclerView recyclerView) {
        }

        public void onDrawOver(Canvas canvas, RecyclerView recyclerView) {
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class OnScrollListener {
        public abstract void onScrolled(RecyclerView recyclerView, int i, int i2);

        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        }
    }
}

package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.appcompat.view.menu.BaseMenuWrapper;
import androidx.core.os.CancellationSignal;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.portal.wg.lite.R;
import com.portal.wg.lite.crypto.KeyPair;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class DefaultSpecialEffectsController {
    public final ViewGroup container;
    public boolean isContainerPostponed;
    public boolean operationDirectionIsPop;
    public final ArrayList pendingOperations;
    public final ArrayList runningOperations;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class AnimationInfo extends BaseMenuWrapper {
        public KeyPair animation;
        public boolean isAnimLoaded;
        public final boolean isPop;

        public AnimationInfo(SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation, CancellationSignal cancellationSignal, boolean z) {
            super(specialEffectsController$FragmentStateManagerOperation, cancellationSignal);
            this.isPop = z;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0063 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x00c0  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final KeyPair getAnimation(Context context) {
            boolean z;
            int i;
            int i2;
            ViewGroup viewGroup;
            ViewGroup viewGroup2;
            Animation loadAnimation;
            KeyPair keyPair;
            int i3;
            if (this.isAnimLoaded) {
                return this.animation;
            }
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) this.mContext;
            Fragment fragment = specialEffectsController$FragmentStateManagerOperation.fragment;
            if (specialEffectsController$FragmentStateManagerOperation.finalState == 2) {
                z = true;
            } else {
                z = false;
            }
            Fragment.AnimationInfo animationInfo = fragment.mAnimationInfo;
            if (animationInfo == null) {
                i = 0;
            } else {
                i = animationInfo.mNextTransition;
            }
            if (this.isPop) {
                if (z) {
                    if (animationInfo != null) {
                        i2 = animationInfo.mPopEnterAnim;
                        fragment.setAnimations(0, 0, 0, 0);
                        viewGroup = fragment.mContainer;
                        KeyPair keyPair2 = null;
                        if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
                            fragment.mContainer.setTag(R.id.visible_removing_fragment_view_tag, null);
                        }
                        viewGroup2 = fragment.mContainer;
                        if (viewGroup2 != null || viewGroup2.getLayoutTransition() == null) {
                            if (i2 == 0 && i != 0) {
                                if (i == 4097) {
                                    if (i != 8194) {
                                        if (i != 8197) {
                                            if (i != 4099) {
                                                if (i != 4100) {
                                                    i3 = -1;
                                                } else if (z) {
                                                    i3 = FragmentKt.toActivityTransitResId(context, android.R.attr.activityOpenEnterAnimation);
                                                } else {
                                                    i3 = FragmentKt.toActivityTransitResId(context, android.R.attr.activityOpenExitAnimation);
                                                }
                                            } else if (z) {
                                                i3 = R.animator.fragment_fade_enter;
                                            } else {
                                                i3 = R.animator.fragment_fade_exit;
                                            }
                                        } else if (z) {
                                            i3 = FragmentKt.toActivityTransitResId(context, android.R.attr.activityCloseEnterAnimation);
                                        } else {
                                            i3 = FragmentKt.toActivityTransitResId(context, android.R.attr.activityCloseExitAnimation);
                                        }
                                    } else if (z) {
                                        i3 = R.animator.fragment_close_enter;
                                    } else {
                                        i3 = R.animator.fragment_close_exit;
                                    }
                                } else if (z) {
                                    i3 = R.animator.fragment_open_enter;
                                } else {
                                    i3 = R.animator.fragment_open_exit;
                                }
                                i2 = i3;
                            }
                            if (i2 != 0) {
                                boolean equals = "anim".equals(context.getResources().getResourceTypeName(i2));
                                try {
                                    if (equals) {
                                        try {
                                            loadAnimation = AnimationUtils.loadAnimation(context, i2);
                                        } catch (Resources.NotFoundException e) {
                                            throw e;
                                        } catch (RuntimeException unused) {
                                        }
                                        if (loadAnimation != null) {
                                            keyPair = new KeyPair(loadAnimation);
                                            keyPair2 = keyPair;
                                        }
                                    }
                                    Animator loadAnimator = AnimatorInflater.loadAnimator(context, i2);
                                    if (loadAnimator != null) {
                                        keyPair = new KeyPair(loadAnimator);
                                        keyPair2 = keyPair;
                                    }
                                } catch (RuntimeException e2) {
                                    if (!equals) {
                                        Animation loadAnimation2 = AnimationUtils.loadAnimation(context, i2);
                                        if (loadAnimation2 != null) {
                                            keyPair2 = new KeyPair(loadAnimation2);
                                        }
                                    } else {
                                        throw e2;
                                    }
                                }
                            }
                        }
                        this.animation = keyPair2;
                        this.isAnimLoaded = true;
                        return keyPair2;
                    }
                    i2 = 0;
                    fragment.setAnimations(0, 0, 0, 0);
                    viewGroup = fragment.mContainer;
                    KeyPair keyPair22 = null;
                    if (viewGroup != null) {
                        fragment.mContainer.setTag(R.id.visible_removing_fragment_view_tag, null);
                    }
                    viewGroup2 = fragment.mContainer;
                    if (viewGroup2 != null) {
                    }
                    if (i2 == 0) {
                        if (i == 4097) {
                        }
                        i2 = i3;
                    }
                    if (i2 != 0) {
                    }
                    this.animation = keyPair22;
                    this.isAnimLoaded = true;
                    return keyPair22;
                }
                if (animationInfo != null) {
                    i2 = animationInfo.mPopExitAnim;
                    fragment.setAnimations(0, 0, 0, 0);
                    viewGroup = fragment.mContainer;
                    KeyPair keyPair222 = null;
                    if (viewGroup != null) {
                    }
                    viewGroup2 = fragment.mContainer;
                    if (viewGroup2 != null) {
                    }
                    if (i2 == 0) {
                    }
                    if (i2 != 0) {
                    }
                    this.animation = keyPair222;
                    this.isAnimLoaded = true;
                    return keyPair222;
                }
                i2 = 0;
                fragment.setAnimations(0, 0, 0, 0);
                viewGroup = fragment.mContainer;
                KeyPair keyPair2222 = null;
                if (viewGroup != null) {
                }
                viewGroup2 = fragment.mContainer;
                if (viewGroup2 != null) {
                }
                if (i2 == 0) {
                }
                if (i2 != 0) {
                }
                this.animation = keyPair2222;
                this.isAnimLoaded = true;
                return keyPair2222;
            }
            if (z) {
                if (animationInfo != null) {
                    i2 = animationInfo.mEnterAnim;
                    fragment.setAnimations(0, 0, 0, 0);
                    viewGroup = fragment.mContainer;
                    KeyPair keyPair22222 = null;
                    if (viewGroup != null) {
                    }
                    viewGroup2 = fragment.mContainer;
                    if (viewGroup2 != null) {
                    }
                    if (i2 == 0) {
                    }
                    if (i2 != 0) {
                    }
                    this.animation = keyPair22222;
                    this.isAnimLoaded = true;
                    return keyPair22222;
                }
                i2 = 0;
                fragment.setAnimations(0, 0, 0, 0);
                viewGroup = fragment.mContainer;
                KeyPair keyPair222222 = null;
                if (viewGroup != null) {
                }
                viewGroup2 = fragment.mContainer;
                if (viewGroup2 != null) {
                }
                if (i2 == 0) {
                }
                if (i2 != 0) {
                }
                this.animation = keyPair222222;
                this.isAnimLoaded = true;
                return keyPair222222;
            }
            if (animationInfo != null) {
                i2 = animationInfo.mExitAnim;
                fragment.setAnimations(0, 0, 0, 0);
                viewGroup = fragment.mContainer;
                KeyPair keyPair2222222 = null;
                if (viewGroup != null) {
                }
                viewGroup2 = fragment.mContainer;
                if (viewGroup2 != null) {
                }
                if (i2 == 0) {
                }
                if (i2 != 0) {
                }
                this.animation = keyPair2222222;
                this.isAnimLoaded = true;
                return keyPair2222222;
            }
            i2 = 0;
            fragment.setAnimations(0, 0, 0, 0);
            viewGroup = fragment.mContainer;
            KeyPair keyPair22222222 = null;
            if (viewGroup != null) {
            }
            viewGroup2 = fragment.mContainer;
            if (viewGroup2 != null) {
            }
            if (i2 == 0) {
            }
            if (i2 != 0) {
            }
            this.animation = keyPair22222222;
            this.isAnimLoaded = true;
            return keyPair22222222;
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class TransitionInfo extends BaseMenuWrapper {
    }

    public DefaultSpecialEffectsController(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.container = container;
        this.pendingOperations = new ArrayList();
        this.runningOperations = new ArrayList();
    }

    public static final DefaultSpecialEffectsController getOrCreateController(ViewGroup container, FragmentManagerImpl fragmentManager) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullExpressionValue(fragmentManager.getSpecialEffectsControllerFactory(), "fragmentManager.specialEffectsControllerFactory");
        Object tag = container.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof DefaultSpecialEffectsController) {
            return (DefaultSpecialEffectsController) tag;
        }
        DefaultSpecialEffectsController defaultSpecialEffectsController = new DefaultSpecialEffectsController(container);
        container.setTag(R.id.special_effects_controller_view_tag, defaultSpecialEffectsController);
        return defaultSpecialEffectsController;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.core.os.CancellationSignal, java.lang.Object] */
    public final void enqueue(int i, int i2, FragmentStateManager fragmentStateManager) {
        synchronized (this.pendingOperations) {
            ?? obj = new Object();
            Fragment fragment = fragmentStateManager.mFragment;
            Intrinsics.checkNotNullExpressionValue(fragment, "fragmentStateManager.fragment");
            SpecialEffectsController$FragmentStateManagerOperation findPendingOperation = findPendingOperation(fragment);
            if (findPendingOperation != null) {
                findPendingOperation.mergeWith(i, i2);
                return;
            }
            final SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = new SpecialEffectsController$FragmentStateManagerOperation(i, i2, fragmentStateManager, obj);
            this.pendingOperations.add(specialEffectsController$FragmentStateManagerOperation);
            final int i3 = 0;
            specialEffectsController$FragmentStateManagerOperation.completionListeners.add(new Runnable(this) { // from class: androidx.fragment.app.SpecialEffectsController$$ExternalSyntheticLambda0
                public final /* synthetic */ DefaultSpecialEffectsController f$0;

                {
                    this.f$0 = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i3) {
                        case 0:
                            ArrayList arrayList = this.f$0.pendingOperations;
                            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation2 = specialEffectsController$FragmentStateManagerOperation;
                            if (arrayList.contains(specialEffectsController$FragmentStateManagerOperation2)) {
                                int i4 = specialEffectsController$FragmentStateManagerOperation2.finalState;
                                View view = specialEffectsController$FragmentStateManagerOperation2.fragment.mView;
                                Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
                                Fragment$$ExternalSyntheticOutline0._applyState(view, i4);
                                return;
                            }
                            return;
                        default:
                            DefaultSpecialEffectsController defaultSpecialEffectsController = this.f$0;
                            ArrayList arrayList2 = defaultSpecialEffectsController.pendingOperations;
                            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation3 = specialEffectsController$FragmentStateManagerOperation;
                            arrayList2.remove(specialEffectsController$FragmentStateManagerOperation3);
                            defaultSpecialEffectsController.runningOperations.remove(specialEffectsController$FragmentStateManagerOperation3);
                            return;
                    }
                }
            });
            final int i4 = 1;
            specialEffectsController$FragmentStateManagerOperation.completionListeners.add(new Runnable(this) { // from class: androidx.fragment.app.SpecialEffectsController$$ExternalSyntheticLambda0
                public final /* synthetic */ DefaultSpecialEffectsController f$0;

                {
                    this.f$0 = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i4) {
                        case 0:
                            ArrayList arrayList = this.f$0.pendingOperations;
                            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation2 = specialEffectsController$FragmentStateManagerOperation;
                            if (arrayList.contains(specialEffectsController$FragmentStateManagerOperation2)) {
                                int i42 = specialEffectsController$FragmentStateManagerOperation2.finalState;
                                View view = specialEffectsController$FragmentStateManagerOperation2.fragment.mView;
                                Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
                                Fragment$$ExternalSyntheticOutline0._applyState(view, i42);
                                return;
                            }
                            return;
                        default:
                            DefaultSpecialEffectsController defaultSpecialEffectsController = this.f$0;
                            ArrayList arrayList2 = defaultSpecialEffectsController.pendingOperations;
                            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation3 = specialEffectsController$FragmentStateManagerOperation;
                            arrayList2.remove(specialEffectsController$FragmentStateManagerOperation3);
                            defaultSpecialEffectsController.runningOperations.remove(specialEffectsController$FragmentStateManagerOperation3);
                            return;
                    }
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x022b, code lost:
    
        if (r11 != null) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0231, code lost:
    
        r11 = (android.animation.Animator) r11.publicKey;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0235, code lost:
    
        if (r11 != null) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x023b, code lost:
    
        r13 = (androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation) r4.mContext;
        r23 = r0;
        r0 = r13.fragment;
        r19 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x024f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r10.get(r13), java.lang.Boolean.TRUE) == false) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x027c, code lost:
    
        if (r13.finalState != 3) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x027e, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0281, code lost:
    
        if (r3 == false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0283, code lost:
    
        r9.remove(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0286, code lost:
    
        r2 = r0.mView;
        r15.startViewTransition(r2);
        r1 = r21;
        r20 = r9;
        r11.addListener(new androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$1(r1, r2, r3, r13, r4));
        r11.setTarget(r2);
        r11.start();
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x02a6, code lost:
    
        if (androidx.fragment.app.FragmentManagerImpl.isLoggingEnabled(r17) == false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x02a8, code lost:
    
        android.util.Log.v("FragmentManager", "Animator from operation " + r13 + " has started.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x02bc, code lost:
    
        ((androidx.core.os.CancellationSignal) r4.mMenuItems).setOnCancelListener(new androidx.fragment.app.DefaultSpecialEffectsController$$ExternalSyntheticLambda1(r11, r13));
        r0 = r23;
        r11 = r17;
        r2 = r19;
        r9 = r20;
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0280, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0255, code lost:
    
        if (androidx.fragment.app.FragmentManagerImpl.isLoggingEnabled(r17) == false) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0257, code lost:
    
        android.util.Log.v("FragmentManager", "Ignoring Animator set on " + r0 + " as this Fragment was involved in a Transition.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x026d, code lost:
    
        r4.completeSpecialEffect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0270, code lost:
    
        r1 = r21;
        r0 = r23;
        r11 = r17;
        r2 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0237, code lost:
    
        r2.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x021f, code lost:
    
        r23 = r0;
        r19 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x022d, code lost:
    
        r4.completeSpecialEffect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x021c, code lost:
    
        r4.completeSpecialEffect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02d2, code lost:
    
        r13 = r0;
        r20 = r9;
        r0 = r2.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02e0, code lost:
    
        if (r0.hasNext() == false) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02e2, code lost:
    
        r2 = (androidx.fragment.app.DefaultSpecialEffectsController.AnimationInfo) r0.next();
        r4 = (androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation) r2.mContext;
        r5 = r4.fragment;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02f0, code lost:
    
        if (r14 == false) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0310, code lost:
    
        if (r3 == false) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0330, code lost:
    
        r5 = r5.mView;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, "context");
        r10 = r2.getAnimation(r13);
        r22 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x033d, code lost:
    
        if (r10 == null) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x033f, code lost:
    
        r10 = (android.view.animation.Animation) r10.privateKey;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0343, code lost:
    
        if (r10 == null) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0345, code lost:
    
        r23 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x034a, code lost:
    
        if (r4.finalState == 1) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x034c, code lost:
    
        r5.startAnimation(r10);
        r2.completeSpecialEffect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0380, code lost:
    
        ((androidx.core.os.CancellationSignal) r2.mMenuItems).setOnCancelListener(new androidx.fragment.app.DefaultSpecialEffectsController$$ExternalSyntheticLambda2(r5, r2, r1, r4));
        r0 = r22;
        r3 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0353, code lost:
    
        r15.startViewTransition(r5);
        r0 = new androidx.fragment.app.FragmentAnim$EndViewTransitionAnimation(r10, r15, r5);
        r0.setAnimationListener(new androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$3(r5, r2, r1, r4));
        r5.startAnimation(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x036a, code lost:
    
        if (androidx.fragment.app.FragmentManagerImpl.isLoggingEnabled(r17) == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x036c, code lost:
    
        android.util.Log.v("FragmentManager", "Animation from operation " + r4 + " has started.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0397, code lost:
    
        throw new java.lang.IllegalStateException("Required value was null.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0052, code lost:
    
        r12 = (androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation) r4;
        r3 = r22.listIterator(r22.size());
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x039d, code lost:
    
        throw new java.lang.IllegalStateException("Required value was null.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0316, code lost:
    
        if (androidx.fragment.app.FragmentManagerImpl.isLoggingEnabled(r17) == false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0318, code lost:
    
        android.util.Log.v("FragmentManager", "Ignoring Animation set on " + r5 + " as Animations cannot run alongside Animators.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x032c, code lost:
    
        r2.completeSpecialEffect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02f6, code lost:
    
        if (androidx.fragment.app.FragmentManagerImpl.isLoggingEnabled(r17) == false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x02f8, code lost:
    
        android.util.Log.v("FragmentManager", "Ignoring Animation set on " + r5 + " as Animations cannot run alongside Transitions.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x030c, code lost:
    
        r2.completeSpecialEffect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x039e, code lost:
    
        r0 = r20.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x03a6, code lost:
    
        if (r0.hasNext() == false) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x03a8, code lost:
    
        r2 = (androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation) r0.next();
        r3 = r2.fragment.mView;
        r2 = r2.finalState;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "view");
        androidx.fragment.app.Fragment$$ExternalSyntheticOutline0._applyState(r3, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x03bd, code lost:
    
        r20.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
    
        if (r3.hasPrevious() == false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x03c4, code lost:
    
        if (androidx.fragment.app.FragmentManagerImpl.isLoggingEnabled(r17) == false) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x03c6, code lost:
    
        android.util.Log.v("FragmentManager", "Completed executing operations from " + r12 + " to " + r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03dd, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x03e5, code lost:
    
        throw new java.util.NoSuchElementException("List is empty.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0080, code lost:
    
        r14 = r14.getVisibility();
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0084, code lost:
    
        if (r14 == 0) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:
    
        r4 = r3.previous();
        r13 = (androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation) r4;
        r14 = r13.fragment.mView;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r14, "operation.fragment.mView");
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0086, code lost:
    
        if (r14 == 4) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0088, code lost:
    
        if (r14 != 8) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0094, code lost:
    
        throw new java.lang.IllegalArgumentException(androidx.fragment.app.Fragment$$ExternalSyntheticOutline0.m("Unknown visibility ", r14));
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0077, code lost:
    
        if (r14.getAlpha() != 0.0f) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007d, code lost:
    
        if (r14.getVisibility() != 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0097, code lost:
    
        if (r13.finalState != 2) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0099, code lost:
    
        r5 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009a, code lost:
    
        r6 = (androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation) r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a5, code lost:
    
        if (androidx.fragment.app.FragmentManagerImpl.isLoggingEnabled(2) == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a7, code lost:
    
        android.util.Log.v("FragmentManager", "Executing operations from " + r12 + " to " + r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00be, code lost:
    
        r3 = new java.util.ArrayList();
        r4 = new java.util.ArrayList();
        r9 = kotlin.collections.CollectionsKt.toMutableList(r22);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d0, code lost:
    
        if (r22.isEmpty() != false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d2, code lost:
    
        r5 = ((androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation) r22.get(kotlin.collections.CollectionsKt__CollectionsKt.getLastIndex(r22))).fragment;
        r10 = r22.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e6, code lost:
    
        if (r10.hasNext() == false) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e8, code lost:
    
        r13 = ((androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation) r10.next()).fragment.mAnimationInfo;
        r14 = r5.mAnimationInfo;
        r13.mEnterAnim = r14.mEnterAnim;
        r13.mExitAnim = r14.mExitAnim;
        r13.mPopEnterAnim = r14.mPopEnterAnim;
        r13.mPopExitAnim = r14.mPopExitAnim;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0105, code lost:
    
        r0 = r22.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x010d, code lost:
    
        if (r0.hasNext() == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x010f, code lost:
    
        r5 = (androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation) r0.next();
        r14 = new java.lang.Object();
        r5.onStart();
        r15 = r5.specialEffectsSignals;
        r15.add(r14);
        r3.add(new androidx.fragment.app.DefaultSpecialEffectsController.AnimationInfo(r5, r14, r23));
        r10 = new java.lang.Object();
        r5.onStart();
        r15.add(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0137, code lost:
    
        if (r23 == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0139, code lost:
    
        if (r5 != r12) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x013b, code lost:
    
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0142, code lost:
    
        r15 = r5.fragment;
        r14 = new androidx.appcompat.view.menu.BaseMenuWrapper(r5, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0149, code lost:
    
        if (r5.finalState != 2) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x014b, code lost:
    
        if (r23 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x014d, code lost:
    
        r10 = r15.mAnimationInfo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x015e, code lost:
    
        if (r5.finalState != 2) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0160, code lost:
    
        if (r23 == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0162, code lost:
    
        r10 = r15.mAnimationInfo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0165, code lost:
    
        r10 = r15.mAnimationInfo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0167, code lost:
    
        if (r13 == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0169, code lost:
    
        if (r23 == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x016b, code lost:
    
        r10 = r15.mAnimationInfo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0171, code lost:
    
        r4.add(r14);
        r5.completionListeners.add(new com.portal.wg.lite.QuickTileService$$ExternalSyntheticLambda0(r9, r5, r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x016e, code lost:
    
        r15.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0150, code lost:
    
        r15.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0154, code lost:
    
        if (r23 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0156, code lost:
    
        r10 = r15.mAnimationInfo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0159, code lost:
    
        r15.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x013d, code lost:
    
        r13 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x013f, code lost:
    
        if (r5 != r6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x017f, code lost:
    
        r10 = new java.util.LinkedHashMap();
        r0 = new java.util.ArrayList();
        r2 = r4.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0191, code lost:
    
        if (r2.hasNext() == false) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0193, code lost:
    
        r5 = r2.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019e, code lost:
    
        if (((androidx.fragment.app.DefaultSpecialEffectsController.TransitionInfo) r5).isVisibilityUnchanged() != false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01a0, code lost:
    
        r0.add(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01a4, code lost:
    
        r2 = new java.util.ArrayList();
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01b1, code lost:
    
        if (r0.hasNext() == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01b3, code lost:
    
        ((androidx.fragment.app.DefaultSpecialEffectsController.TransitionInfo) r0.next()).getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01bd, code lost:
    
        r0 = r2.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01c5, code lost:
    
        if (r0.hasNext() == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01c7, code lost:
    
        ((androidx.fragment.app.DefaultSpecialEffectsController.TransitionInfo) r0.next()).getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01d1, code lost:
    
        r0 = r4.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01d9, code lost:
    
        if (r0.hasNext() == false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01db, code lost:
    
        r2 = (androidx.fragment.app.DefaultSpecialEffectsController.TransitionInfo) r0.next();
        r10.put((androidx.fragment.app.SpecialEffectsController$FragmentStateManagerOperation) r2.mContext, java.lang.Boolean.FALSE);
        r2.completeSpecialEffect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01ee, code lost:
    
        r14 = r10.containsValue(java.lang.Boolean.TRUE);
        r15 = r1.container;
        r0 = r15.getContext();
        r2 = new java.util.ArrayList();
        r16 = r3.iterator();
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0204, code lost:
    
        r17 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x020e, code lost:
    
        if (r16.hasNext() == false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0210, code lost:
    
        r4 = (androidx.fragment.app.DefaultSpecialEffectsController.AnimationInfo) r16.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x021a, code lost:
    
        if (r4.isVisibilityUnchanged() == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0224, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "context");
        r11 = r4.getAnimation(r0);
     */
    /* JADX WARN: Type inference failed for: r10v11, types: [androidx.core.os.CancellationSignal, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v4, types: [androidx.core.os.CancellationSignal, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void executeOperations(ArrayList arrayList, boolean z) {
        Object obj;
        final DefaultSpecialEffectsController defaultSpecialEffectsController = this;
        Iterator it = arrayList.iterator();
        while (true) {
            Object obj2 = null;
            int i = 2;
            if (it.hasNext()) {
                obj = it.next();
                SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) obj;
                View view = specialEffectsController$FragmentStateManagerOperation.fragment.mView;
                Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
                if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                    int visibility = view.getVisibility();
                    if (visibility != 0) {
                        if (visibility != 4 && visibility != 8) {
                            throw new IllegalArgumentException(Fragment$$ExternalSyntheticOutline0.m("Unknown visibility ", visibility));
                        }
                    } else if (specialEffectsController$FragmentStateManagerOperation.finalState != 2) {
                        break;
                    }
                }
            } else {
                obj = null;
                break;
            }
        }
    }

    public final void executePendingOperations() {
        if (this.isContainerPostponed) {
            return;
        }
        ViewGroup viewGroup = this.container;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        if (!ViewCompat.Api19Impl.isAttachedToWindow(viewGroup)) {
            forceCompleteAllOperations();
            this.operationDirectionIsPop = false;
            return;
        }
        synchronized (this.pendingOperations) {
            try {
                if (!this.pendingOperations.isEmpty()) {
                    ArrayList mutableList = CollectionsKt.toMutableList(this.runningOperations);
                    this.runningOperations.clear();
                    Iterator it = mutableList.iterator();
                    while (it.hasNext()) {
                        SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) it.next();
                        if (FragmentManagerImpl.isLoggingEnabled(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + specialEffectsController$FragmentStateManagerOperation);
                        }
                        specialEffectsController$FragmentStateManagerOperation.cancel();
                        if (!specialEffectsController$FragmentStateManagerOperation.isComplete) {
                            this.runningOperations.add(specialEffectsController$FragmentStateManagerOperation);
                        }
                    }
                    updateFinalState();
                    ArrayList mutableList2 = CollectionsKt.toMutableList(this.pendingOperations);
                    this.pendingOperations.clear();
                    this.runningOperations.addAll(mutableList2);
                    if (FragmentManagerImpl.isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    Iterator it2 = mutableList2.iterator();
                    while (it2.hasNext()) {
                        ((SpecialEffectsController$FragmentStateManagerOperation) it2.next()).onStart();
                    }
                    executeOperations(mutableList2, this.operationDirectionIsPop);
                    this.operationDirectionIsPop = false;
                    if (FragmentManagerImpl.isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final SpecialEffectsController$FragmentStateManagerOperation findPendingOperation(Fragment fragment) {
        Object obj;
        Iterator it = this.pendingOperations.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) obj;
                if (Intrinsics.areEqual(specialEffectsController$FragmentStateManagerOperation.fragment, fragment) && !specialEffectsController$FragmentStateManagerOperation.isCanceled) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (SpecialEffectsController$FragmentStateManagerOperation) obj;
    }

    public final void forceCompleteAllOperations() {
        String str;
        String str2;
        if (FragmentManagerImpl.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        ViewGroup viewGroup = this.container;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        boolean isAttachedToWindow = ViewCompat.Api19Impl.isAttachedToWindow(viewGroup);
        synchronized (this.pendingOperations) {
            try {
                updateFinalState();
                Iterator it = this.pendingOperations.iterator();
                while (it.hasNext()) {
                    ((SpecialEffectsController$FragmentStateManagerOperation) it.next()).onStart();
                }
                Iterator it2 = CollectionsKt.toMutableList(this.runningOperations).iterator();
                while (it2.hasNext()) {
                    SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) it2.next();
                    if (FragmentManagerImpl.isLoggingEnabled(2)) {
                        if (isAttachedToWindow) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.container + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str2 + "Cancelling running operation " + specialEffectsController$FragmentStateManagerOperation);
                    }
                    specialEffectsController$FragmentStateManagerOperation.cancel();
                }
                Iterator it3 = CollectionsKt.toMutableList(this.pendingOperations).iterator();
                while (it3.hasNext()) {
                    SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation2 = (SpecialEffectsController$FragmentStateManagerOperation) it3.next();
                    if (FragmentManagerImpl.isLoggingEnabled(2)) {
                        if (isAttachedToWindow) {
                            str = "";
                        } else {
                            str = "Container " + this.container + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str + "Cancelling pending operation " + specialEffectsController$FragmentStateManagerOperation2);
                    }
                    specialEffectsController$FragmentStateManagerOperation2.cancel();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void updateFinalState() {
        Iterator it = this.pendingOperations.iterator();
        while (it.hasNext()) {
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperation = (SpecialEffectsController$FragmentStateManagerOperation) it.next();
            int i = 2;
            if (specialEffectsController$FragmentStateManagerOperation.lifecycleImpact == 2) {
                int visibility = specialEffectsController$FragmentStateManagerOperation.fragment.requireView().getVisibility();
                if (visibility != 0) {
                    i = 4;
                    if (visibility != 4) {
                        if (visibility == 8) {
                            i = 3;
                        } else {
                            throw new IllegalArgumentException(Fragment$$ExternalSyntheticOutline0.m("Unknown visibility ", visibility));
                        }
                    }
                }
                specialEffectsController$FragmentStateManagerOperation.mergeWith(i, 1);
            }
        }
    }
}

package com.portal.wg.lite.util;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlowImpl;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class UpdateProgress {
    public static final StateFlowImpl _state;
    public static final StateFlowImpl state;

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class State {

        /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
        /* loaded from: classes.dex */
        public final class Downloading extends State {
            public final String label;
            public final int percent;

            public Downloading(String label, int i) {
                Intrinsics.checkNotNullParameter(label, "label");
                this.percent = i;
                this.label = label;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Downloading)) {
                    return false;
                }
                Downloading downloading = (Downloading) obj;
                if (this.percent == downloading.percent && Intrinsics.areEqual(this.label, downloading.label)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.label.hashCode() + (Integer.hashCode(this.percent) * 31);
            }

            public final String toString() {
                return "Downloading(percent=" + this.percent + ", label=" + this.label + ")";
            }
        }

        /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
        /* loaded from: classes.dex */
        public final class Error extends State {
            public final String message;

            public Error(String str) {
                this.message = str;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof Error) && Intrinsics.areEqual(this.message, ((Error) obj).message)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.message.hashCode();
            }

            public final String toString() {
                return "Error(message=" + this.message + ")";
            }
        }

        /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
        /* loaded from: classes.dex */
        public final class Idle extends State {
            public static final Idle INSTANCE = new Object();
        }

        /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
        /* loaded from: classes.dex */
        public final class Installing extends State {
            public static final Installing INSTANCE = new Object();
        }
    }

    static {
        StateFlowImpl stateFlowImpl = new StateFlowImpl(State.Idle.INSTANCE);
        _state = stateFlowImpl;
        state = stateFlowImpl;
    }
}

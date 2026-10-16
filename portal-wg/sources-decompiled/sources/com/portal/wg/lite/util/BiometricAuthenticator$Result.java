package com.portal.wg.lite.util;

import androidx.emoji2.text.MetadataRepo;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class BiometricAuthenticator$Result {

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class Cancelled extends BiometricAuthenticator$Result {
        public static final Cancelled INSTANCE = new Object();
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class Failure extends BiometricAuthenticator$Result {
        public final Integer code;
        public final String message;

        public Failure(Integer num, String str) {
            this.code = num;
            this.message = str;
        }

        public final boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof Failure) {
                    Failure failure = (Failure) obj;
                    if (!Intrinsics.areEqual(this.code, failure.code) || !this.message.equals(failure.message)) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            int hashCode;
            Integer num = this.code;
            if (num == null) {
                hashCode = 0;
            } else {
                hashCode = num.hashCode();
            }
            return this.message.hashCode() + (hashCode * 31);
        }

        public final String toString() {
            return "Failure(code=" + this.code + ", message=" + ((Object) this.message) + ")";
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class HardwareUnavailableOrDisabled extends BiometricAuthenticator$Result {
        public static final HardwareUnavailableOrDisabled INSTANCE = new Object();
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public final class Success extends BiometricAuthenticator$Result {
        public final MetadataRepo cryptoObject;

        public Success(MetadataRepo metadataRepo) {
            this.cryptoObject = metadataRepo;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof Success) && Intrinsics.areEqual(this.cryptoObject, ((Success) obj).cryptoObject)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            MetadataRepo metadataRepo = this.cryptoObject;
            if (metadataRepo == null) {
                return 0;
            }
            return metadataRepo.hashCode();
        }

        public final String toString() {
            return "Success(cryptoObject=" + this.cryptoObject + ")";
        }
    }
}

package androidx.biometric;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.os.BundleKt;
import androidx.core.view.MenuHostHelper;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData$1;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.preference.ListPreferenceDialogFragmentCompat;
import com.portal.wg.lite.R;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public class FingerprintDialogFragment extends DialogFragment {
    public int mErrorTextColor;
    public ImageView mFingerprintIcon;
    public TextView mHelpMessageView;
    public int mNormalTextColor;
    public BiometricViewModel mViewModel;
    public final Handler mHandler = new Handler(Looper.getMainLooper());
    public final LiveData$1 mResetDialogRunnable = new LiveData$1(5, this);

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* renamed from: androidx.biometric.FingerprintDialogFragment$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements DialogInterface.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public final Object this$0;

        public /* synthetic */ AnonymousClass2(DialogFragment dialogFragment, int i) {
            this.$r8$classId = i;
            this.this$0 = dialogFragment;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            switch (this.$r8$classId) {
                case 0:
                    ((FingerprintDialogFragment) this.this$0).mViewModel.setNegativeButtonPressPending(true);
                    return;
                case 1:
                    WeakReference weakReference = (WeakReference) this.this$0;
                    if (weakReference.get() != null) {
                        ((BiometricViewModel) weakReference.get()).setNegativeButtonPressPending(true);
                        return;
                    }
                    return;
                default:
                    ListPreferenceDialogFragmentCompat listPreferenceDialogFragmentCompat = (ListPreferenceDialogFragmentCompat) this.this$0;
                    listPreferenceDialogFragmentCompat.mClickedDialogEntryIndex = i;
                    listPreferenceDialogFragmentCompat.mWhichButtonClicked = -1;
                    dialogInterface.dismiss();
                    return;
            }
        }

        public AnonymousClass2(BiometricViewModel biometricViewModel) {
            this.$r8$classId = 1;
            this.this$0 = new WeakReference(biometricViewModel);
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class Api21Impl {
        public static void startAnimation(Drawable drawable) {
            if (drawable instanceof AnimatedVectorDrawable) {
                ((AnimatedVectorDrawable) drawable).start();
            }
        }
    }

    /* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
    /* loaded from: classes.dex */
    public abstract class Api26Impl {
        public static int getColorErrorAttr() {
            return R.attr.colorError;
        }
    }

    public final int getThemedColorFor(int i) {
        Context context = getContext();
        AppCompatActivity activity = getActivity();
        if (context != null && activity != null) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(i, typedValue, true);
            TypedArray obtainStyledAttributes = activity.obtainStyledAttributes(typedValue.data, new int[]{i});
            int color = obtainStyledAttributes.getColor(0, 0);
            obtainStyledAttributes.recycle();
            return color;
        }
        Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
        return 0;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        BiometricViewModel biometricViewModel = this.mViewModel;
        if (biometricViewModel.mIsFingerprintDialogCancelPending == null) {
            biometricViewModel.mIsFingerprintDialogCancelPending = new MutableLiveData();
        }
        BiometricViewModel.updateValue(biometricViewModel.mIsFingerprintDialogCancelPending, Boolean.TRUE);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        AppCompatActivity activity = getActivity();
        if (activity != null) {
            BiometricViewModel biometricViewModel = (BiometricViewModel) new MenuHostHelper(activity, 8).get(BiometricViewModel.class);
            this.mViewModel = biometricViewModel;
            if (biometricViewModel.mFingerprintDialogState == null) {
                biometricViewModel.mFingerprintDialogState = new MutableLiveData();
            }
            final int i2 = 0;
            biometricViewModel.mFingerprintDialogState.observe(this, new Observer(this) { // from class: androidx.biometric.FingerprintDialogFragment.3
                public final /* synthetic */ FingerprintDialogFragment this$0;

                {
                    this.this$0 = this;
                }

                /* JADX WARN: Code restructure failed: missing block: B:32:0x0058, code lost:
                
                    if (r3 == 1) goto L28;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:35:0x005e, code lost:
                
                    if (r3 == 3) goto L28;
                 */
                @Override // androidx.lifecycle.Observer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void onChanged(Object obj) {
                    int i3;
                    switch (i2) {
                        case 0:
                            Integer num = (Integer) obj;
                            FingerprintDialogFragment fingerprintDialogFragment = this.this$0;
                            Handler handler = fingerprintDialogFragment.mHandler;
                            LiveData$1 liveData$1 = fingerprintDialogFragment.mResetDialogRunnable;
                            handler.removeCallbacks(liveData$1);
                            int intValue = num.intValue();
                            if (fingerprintDialogFragment.mFingerprintIcon != null) {
                                int i4 = fingerprintDialogFragment.mViewModel.mFingerprintDialogPreviousState;
                                Context context = fingerprintDialogFragment.getContext();
                                Drawable drawable = null;
                                if (context == null) {
                                    Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
                                } else {
                                    int i5 = R.drawable.fingerprint_dialog_fp_icon;
                                    if (i4 != 0 || intValue != 1) {
                                        if (i4 == 1 && intValue == 2) {
                                            i5 = R.drawable.fingerprint_dialog_error;
                                        } else {
                                            if (i4 == 2) {
                                            }
                                            if (i4 == 1) {
                                                break;
                                            }
                                        }
                                    }
                                    drawable = ContextCompat.Api21Impl.getDrawable(context, i5);
                                }
                                if (drawable != null) {
                                    fingerprintDialogFragment.mFingerprintIcon.setImageDrawable(drawable);
                                    if ((i4 != 0 || intValue != 1) && ((i4 == 1 && intValue == 2) || (i4 == 2 && intValue == 1))) {
                                        Api21Impl.startAnimation(drawable);
                                    }
                                    fingerprintDialogFragment.mViewModel.mFingerprintDialogPreviousState = intValue;
                                }
                            }
                            int intValue2 = num.intValue();
                            TextView textView = fingerprintDialogFragment.mHelpMessageView;
                            if (textView != null) {
                                if (intValue2 == 2) {
                                    i3 = fingerprintDialogFragment.mErrorTextColor;
                                } else {
                                    i3 = fingerprintDialogFragment.mNormalTextColor;
                                }
                                textView.setTextColor(i3);
                            }
                            handler.postDelayed(liveData$1, 2000L);
                            return;
                        default:
                            CharSequence charSequence = (CharSequence) obj;
                            FingerprintDialogFragment fingerprintDialogFragment2 = this.this$0;
                            Handler handler2 = fingerprintDialogFragment2.mHandler;
                            LiveData$1 liveData$12 = fingerprintDialogFragment2.mResetDialogRunnable;
                            handler2.removeCallbacks(liveData$12);
                            TextView textView2 = fingerprintDialogFragment2.mHelpMessageView;
                            if (textView2 != null) {
                                textView2.setText(charSequence);
                            }
                            handler2.postDelayed(liveData$12, 2000L);
                            return;
                    }
                }
            });
            BiometricViewModel biometricViewModel2 = this.mViewModel;
            if (biometricViewModel2.mFingerprintDialogHelpMessage == null) {
                biometricViewModel2.mFingerprintDialogHelpMessage = new MutableLiveData();
            }
            final int i3 = 1;
            biometricViewModel2.mFingerprintDialogHelpMessage.observe(this, new Observer(this) { // from class: androidx.biometric.FingerprintDialogFragment.3
                public final /* synthetic */ FingerprintDialogFragment this$0;

                {
                    this.this$0 = this;
                }

                /* JADX WARN: Code restructure failed: missing block: B:32:0x0058, code lost:
                
                    if (r3 == 1) goto L28;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:35:0x005e, code lost:
                
                    if (r3 == 3) goto L28;
                 */
                @Override // androidx.lifecycle.Observer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void onChanged(Object obj) {
                    int i32;
                    switch (i3) {
                        case 0:
                            Integer num = (Integer) obj;
                            FingerprintDialogFragment fingerprintDialogFragment = this.this$0;
                            Handler handler = fingerprintDialogFragment.mHandler;
                            LiveData$1 liveData$1 = fingerprintDialogFragment.mResetDialogRunnable;
                            handler.removeCallbacks(liveData$1);
                            int intValue = num.intValue();
                            if (fingerprintDialogFragment.mFingerprintIcon != null) {
                                int i4 = fingerprintDialogFragment.mViewModel.mFingerprintDialogPreviousState;
                                Context context = fingerprintDialogFragment.getContext();
                                Drawable drawable = null;
                                if (context == null) {
                                    Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
                                } else {
                                    int i5 = R.drawable.fingerprint_dialog_fp_icon;
                                    if (i4 != 0 || intValue != 1) {
                                        if (i4 == 1 && intValue == 2) {
                                            i5 = R.drawable.fingerprint_dialog_error;
                                        } else {
                                            if (i4 == 2) {
                                            }
                                            if (i4 == 1) {
                                                break;
                                            }
                                        }
                                    }
                                    drawable = ContextCompat.Api21Impl.getDrawable(context, i5);
                                }
                                if (drawable != null) {
                                    fingerprintDialogFragment.mFingerprintIcon.setImageDrawable(drawable);
                                    if ((i4 != 0 || intValue != 1) && ((i4 == 1 && intValue == 2) || (i4 == 2 && intValue == 1))) {
                                        Api21Impl.startAnimation(drawable);
                                    }
                                    fingerprintDialogFragment.mViewModel.mFingerprintDialogPreviousState = intValue;
                                }
                            }
                            int intValue2 = num.intValue();
                            TextView textView = fingerprintDialogFragment.mHelpMessageView;
                            if (textView != null) {
                                if (intValue2 == 2) {
                                    i32 = fingerprintDialogFragment.mErrorTextColor;
                                } else {
                                    i32 = fingerprintDialogFragment.mNormalTextColor;
                                }
                                textView.setTextColor(i32);
                            }
                            handler.postDelayed(liveData$1, 2000L);
                            return;
                        default:
                            CharSequence charSequence = (CharSequence) obj;
                            FingerprintDialogFragment fingerprintDialogFragment2 = this.this$0;
                            Handler handler2 = fingerprintDialogFragment2.mHandler;
                            LiveData$1 liveData$12 = fingerprintDialogFragment2.mResetDialogRunnable;
                            handler2.removeCallbacks(liveData$12);
                            TextView textView2 = fingerprintDialogFragment2.mHelpMessageView;
                            if (textView2 != null) {
                                textView2.setText(charSequence);
                            }
                            handler2.postDelayed(liveData$12, 2000L);
                            return;
                    }
                }
            });
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.mErrorTextColor = getThemedColorFor(Api26Impl.getColorErrorAttr());
        } else {
            Context context = getContext();
            if (context != null) {
                i = ContextCompat.Api23Impl.getColor(context, R.color.biometric_error_color);
            } else {
                i = 0;
            }
            this.mErrorTextColor = i;
        }
        this.mNormalTextColor = getThemedColorFor(android.R.attr.textColorSecondary);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog() {
        CharSequence charSequence;
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        AlertController.AlertParams alertParams = (AlertController.AlertParams) builder.P;
        Fragment.AnonymousClass7 anonymousClass7 = this.mViewModel.mPromptInfo;
        String str = null;
        if (anonymousClass7 != null) {
            charSequence = (CharSequence) anonymousClass7.this$0;
        } else {
            charSequence = null;
        }
        alertParams.mTitle = charSequence;
        View inflate = LayoutInflater.from(alertParams.mContext).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            this.mViewModel.getClass();
            if (TextUtils.isEmpty(null)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText((CharSequence) null);
            }
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            this.mViewModel.getClass();
            if (TextUtils.isEmpty(null)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText((CharSequence) null);
            }
        }
        this.mFingerprintIcon = (ImageView) inflate.findViewById(R.id.fingerprint_icon);
        this.mHelpMessageView = (TextView) inflate.findViewById(R.id.fingerprint_error);
        if (BundleKt.isDeviceCredentialAllowed(this.mViewModel.getAllowedAuthenticators())) {
            str = getString(R.string.confirm_device_credential_password);
        } else {
            BiometricViewModel biometricViewModel = this.mViewModel;
            String str2 = biometricViewModel.mNegativeButtonTextOverride;
            if (str2 != null) {
                str = str2;
            } else if (biometricViewModel.mPromptInfo != null) {
                str = "";
            }
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this, 0);
        alertParams.mNegativeButtonText = str;
        alertParams.mNegativeButtonListener = anonymousClass2;
        alertParams.mView = inflate;
        AlertDialog create = builder.create();
        create.setCanceledOnTouchOutside(false);
        return create;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        this.mCalled = true;
        this.mHandler.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        this.mCalled = true;
        BiometricViewModel biometricViewModel = this.mViewModel;
        biometricViewModel.mFingerprintDialogPreviousState = 0;
        biometricViewModel.setFingerprintDialogState(1);
        this.mViewModel.setFingerprintDialogHelpMessage(getString(R.string.fingerprint_dialog_touch_sensor));
    }
}

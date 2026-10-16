package com.portal.wg.lite.fragment;

import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import androidx.datastore.preferences.PreferencesProto$Value;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.textfield.ClearTextEndIconDelegate;
import com.google.android.material.textfield.DropdownMenuEndIconDelegate;
import com.google.android.material.textfield.PasswordToggleEndIconDelegate;
import com.portal.wg.lite.crypto.Key;
import com.portal.wg.lite.crypto.KeyPair;
import com.portal.wg.lite.databinding.TunnelEditorFragmentBinding;
import com.portal.wg.lite.viewmodel.ConfigProxy;
import com.portal.wg.lite.viewmodel.InterfaceProxy;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final /* synthetic */ class TunnelListFragment$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ TunnelListFragment$$ExternalSyntheticLambda2(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceProxy interfaceProxy;
        switch (this.$r8$classId) {
            case 0:
                ((TunnelListFragment) this.f$0).handleWarpGeneration();
                return;
            case 1:
                ((MaterialDatePicker) this.f$0).getDateSelector();
                throw null;
            case PreferencesProto$Value.FLOAT_FIELD_NUMBER /* 2 */:
                ClearTextEndIconDelegate clearTextEndIconDelegate = (ClearTextEndIconDelegate) this.f$0;
                EditText editText = clearTextEndIconDelegate.editText;
                if (editText != null) {
                    Editable text = editText.getText();
                    if (text != null) {
                        text.clear();
                    }
                    clearTextEndIconDelegate.refreshIconState();
                    return;
                }
                return;
            case PreferencesProto$Value.INTEGER_FIELD_NUMBER /* 3 */:
                ((DropdownMenuEndIconDelegate) this.f$0).showHideDropdown();
                return;
            case PreferencesProto$Value.LONG_FIELD_NUMBER /* 4 */:
                PasswordToggleEndIconDelegate passwordToggleEndIconDelegate = (PasswordToggleEndIconDelegate) this.f$0;
                EditText editText2 = passwordToggleEndIconDelegate.editText;
                if (editText2 != null) {
                    int selectionEnd = editText2.getSelectionEnd();
                    EditText editText3 = passwordToggleEndIconDelegate.editText;
                    if (editText3 != null && (editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                        passwordToggleEndIconDelegate.editText.setTransformationMethod(null);
                    } else {
                        passwordToggleEndIconDelegate.editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    }
                    if (selectionEnd >= 0) {
                        passwordToggleEndIconDelegate.editText.setSelection(selectionEnd);
                    }
                    passwordToggleEndIconDelegate.refreshIconState();
                    return;
                }
                return;
            default:
                ConfigProxy configProxy = ((TunnelEditorFragmentBinding) this.f$0).mConfig;
                if (configProxy != null && (interfaceProxy = configProxy.f0interface) != null) {
                    interfaceProxy.setPrivateKey(((Key) new KeyPair(0).privateKey).toBase64());
                    interfaceProxy.notifyPropertyChanged(33);
                    interfaceProxy.notifyPropertyChanged(34);
                    return;
                }
                return;
        }
    }
}

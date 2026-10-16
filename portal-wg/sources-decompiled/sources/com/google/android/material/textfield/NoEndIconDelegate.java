package com.google.android.material.textfield;

import androidx.fragment.app.FragmentKt;
import com.google.android.material.internal.CheckableImageButton;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class NoEndIconDelegate extends EndIconDelegate {
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NoEndIconDelegate(EndCompoundLayout endCompoundLayout, int i) {
        super(endCompoundLayout);
        this.$r8$classId = i;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    public void setUp() {
        switch (this.$r8$classId) {
            case 1:
                EndCompoundLayout endCompoundLayout = this.endLayout;
                endCompoundLayout.getClass();
                CheckableImageButton checkableImageButton = endCompoundLayout.endIconView;
                checkableImageButton.setOnLongClickListener(null);
                FragmentKt.setIconClickable(checkableImageButton);
                return;
            default:
                return;
        }
    }
}

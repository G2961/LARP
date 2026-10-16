package com.portal.wg.lite.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public abstract class TvActivityBinding extends ViewDataBinding {
    public final TextView deleteButton;
    public final View filesList;
    public final TextView filesRootLabel;
    public final View importButton;
    public Object mFiles;
    public Object mFilesRowConfigurationHandler;
    public Object mIsDeleting;
    public Object mTunnelRowConfigurationHandler;
    public Object mTunnels;
    public final ViewGroup tunnelList;

    public TvActivityBinding(View view, MaterialButton materialButton, RecyclerView recyclerView, TextView textView, MaterialButton materialButton2, RecyclerView recyclerView2) {
        super(null, view, 4);
        this.deleteButton = materialButton;
        this.filesList = recyclerView;
        this.filesRootLabel = textView;
        this.importButton = materialButton2;
        this.tunnelList = recyclerView2;
    }

    public TvActivityBinding(View view, TextInputEditText textInputEditText, AppCompatImageButton appCompatImageButton, TextInputEditText textInputEditText2, TextInputLayout textInputLayout, TextInputEditText textInputEditText3, TextInputEditText textInputEditText4, TextInputEditText textInputEditText5, CheckBox checkBox) {
        super(null, view, 2);
        this.deleteButton = textInputEditText;
        this.importButton = appCompatImageButton;
        this.filesList = textInputEditText2;
        this.tunnelList = textInputLayout;
        this.filesRootLabel = textInputEditText3;
        this.mIsDeleting = textInputEditText4;
        this.mFiles = textInputEditText5;
        this.mTunnels = checkBox;
    }
}

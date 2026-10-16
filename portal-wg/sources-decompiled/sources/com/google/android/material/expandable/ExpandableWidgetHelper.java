package com.google.android.material.expandable;

import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.core.view.ViewPropertyAnimatorListener;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ExpandableWidgetHelper implements ViewPropertyAnimatorListener {
    public boolean expanded;
    public int expandedComponentIdHint;
    public final View widget;

    public ExpandableWidgetHelper(FloatingActionButton floatingActionButton) {
        this.expanded = false;
        this.expandedComponentIdHint = 0;
        this.widget = floatingActionButton;
    }

    @Override // androidx.core.view.ViewPropertyAnimatorListener
    public void onAnimationCancel(View view) {
        this.expanded = true;
    }

    @Override // androidx.core.view.ViewPropertyAnimatorListener
    public void onAnimationEnd() {
        if (this.expanded) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.widget;
        actionBarContextView.mVisibilityAnim = null;
        ActionBarContextView.access$101(actionBarContextView, this.expandedComponentIdHint);
    }

    @Override // androidx.core.view.ViewPropertyAnimatorListener
    public void onAnimationStart() {
        ActionBarContextView.access$001((ActionBarContextView) this.widget);
        this.expanded = false;
    }

    public ExpandableWidgetHelper(ActionBarContextView actionBarContextView) {
        this.widget = actionBarContextView;
        this.expanded = false;
    }
}

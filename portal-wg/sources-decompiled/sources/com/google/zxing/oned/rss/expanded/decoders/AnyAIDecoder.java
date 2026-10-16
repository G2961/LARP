package com.google.zxing.oned.rss.expanded.decoders;

import androidx.appcompat.view.menu.BaseMenuWrapper;
import androidx.core.view.MenuHostHelper;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class AnyAIDecoder extends BaseMenuWrapper {
    @Override // androidx.appcompat.view.menu.BaseMenuWrapper
    public final String parseInformation() {
        return ((MenuHostHelper) this.mMenuItems).decodeAllCodes(new StringBuilder(), 5);
    }
}

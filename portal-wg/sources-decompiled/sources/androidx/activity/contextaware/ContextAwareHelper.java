package androidx.activity.contextaware;

import androidx.activity.ComponentActivity;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class ContextAwareHelper {
    public volatile ComponentActivity context;
    public final CopyOnWriteArraySet listeners = new CopyOnWriteArraySet();
}

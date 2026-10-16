package androidx.datastore.core;

import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelStoreOwner;
import com.portal.wg.lite.Application$$ExternalSyntheticLambda0;
import java.io.File;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: r8-map-id-3285c27fab5255e69c9832d180d42ea6bb94581ba39ceee827f30e61c8aaba2b */
/* loaded from: classes.dex */
public final class SingleProcessDataStore$file$2 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SingleProcessDataStore$file$2(int i, Object obj) {
        super(0);
        this.$r8$classId = i;
        this.this$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                File file = (File) ((SingleProcessDataStore) this.this$0).produceFile.invoke();
                String it = file.getAbsolutePath();
                synchronized (SingleProcessDataStore.activeFilesLock) {
                    LinkedHashSet linkedHashSet = SingleProcessDataStore.activeFiles;
                    if (!linkedHashSet.contains(it)) {
                        Intrinsics.checkNotNullExpressionValue(it, "it");
                        linkedHashSet.add(it);
                    } else {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + file + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                }
                return file;
            case 1:
                File file2 = (File) ((Application$$ExternalSyntheticLambda0) this.this$0).invoke();
                String name = file2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                String str = "";
                int lastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default(name, '.');
                if (lastIndexOf$default != -1) {
                    str = name.substring(lastIndexOf$default + 1, name.length());
                    Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
                }
                if (str.equals("preferences_pb")) {
                    return file2;
                }
                throw new IllegalStateException(("File extension for file: " + file2 + " does not match required extension for Preferences file: preferences_pb").toString());
            default:
                return LifecycleOwnerKt.getSavedStateHandlesVM((ViewModelStoreOwner) this.this$0);
        }
    }
}

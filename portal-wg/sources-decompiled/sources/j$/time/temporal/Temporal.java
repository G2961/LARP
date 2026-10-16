package j$.time.temporal;

/* loaded from: classes2.dex */
public interface Temporal extends m {
    Temporal i(long j, p pVar);

    Temporal l(long j, r rVar);

    long n(Temporal temporal, r rVar);

    default Temporal j(j$.time.h hVar) {
        return hVar.c(this);
    }

    default Temporal a(long j, r rVar) {
        return j == Long.MIN_VALUE ? l(Long.MAX_VALUE, rVar).l(1L, rVar) : l(-j, rVar);
    }
}

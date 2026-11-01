package ru.larp.desktop

/** Bound consecutive automatic reconnects; stable sessions regain the budget. */
internal class RecoveryBudget {
    private var attempts = 0
    private var stableSinceMs = 0L

    @Synchronized fun reset() { attempts = 0 }
    @Synchronized fun connected(nowMs: Long) { stableSinceMs = nowMs }
    @Synchronized fun unhealthy(nowMs: Long) { stableSinceMs = nowMs }
    @Synchronized fun healthy(nowMs: Long) {
        if (nowMs - stableSinceMs >= 60_000) reset()
    }
    @Synchronized fun allowRecovery(): Boolean {
        if (attempts >= 3) return false
        attempts++
        return true
    }
}

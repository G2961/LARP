package ru.larp.desktop

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class TrayUiTest {
    @Test
    fun mapsToggleStateToTrayState() {
        assertEquals(TrayState.OFF, TrayUi.stateOf(ToggleState.OFF))
        assertEquals(TrayState.CONNECTING, TrayUi.stateOf(ToggleState.CHECKING))
        assertEquals(TrayState.CONNECTING, TrayUi.stateOf(ToggleState.CONNECTING))
        assertEquals(TrayState.ON, TrayUi.stateOf(ToggleState.ON))
    }

    @Test
    fun toggleMenuItemReflectsState() {
        assertEquals("Подключить", TrayUi.toggleLabel(TrayState.OFF))
        assertEquals("Отменить подключение", TrayUi.toggleLabel(TrayState.CONNECTING))
        assertEquals("Отключить", TrayUi.toggleLabel(TrayState.ON))
        assertTrue(TrayUi.toggleEnabled(TrayState.CONNECTING))
        assertTrue(TrayUi.toggleEnabled(TrayState.OFF))
        assertTrue(TrayUi.toggleEnabled(TrayState.ON))
    }

    @Test
    fun tooltipDescribesState() {
        assertTrue(TrayUi.tooltip(TrayState.OFF).contains("Отключено"))
        assertTrue(TrayUi.tooltip(TrayState.CONNECTING).contains("Подключение"))
        assertTrue(TrayUi.tooltip(TrayState.ON).contains("Подключено"))
    }
}

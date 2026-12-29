package space.mai.mai_launcher.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class WidgetLayoutTest {
    @Test fun usesTargetCellsWhenGiven() {
        assertEquals(2 * 70 - 30, WidgetLayout.heightDp(40f, 2))
    }

    @Test fun minHeightWinsWhenLarger() {
        assertEquals(180, WidgetLayout.heightDp(180f, 2))
    }

    @Test fun fallsBackToMinHeightAndClamps() {
        assertEquals(110, WidgetLayout.heightDp(110f))
        assertEquals(WidgetLayout.MIN_DP, WidgetLayout.heightDp(10f))
        assertEquals(WidgetLayout.MAX_DP, WidgetLayout.heightDp(2000f))
    }
}

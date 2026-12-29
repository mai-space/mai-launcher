package space.mai.mai_launcher.domain

/**
 * Größe gehosteter Android-Widgets (ohne Android-Typen, damit testbar).
 *
 * Gehostete Widgets erscheinen nativ: ohne Mai-Panel, mit eigenem Hintergrund
 * und den abgerundeten Ecken des Systems – der Launcher ist nur ein anderer
 * Skin, die Widgets sehen aus wie in jedem anderen Launcher.
 */
object WidgetLayout {
    /** Zellhöhe wie im Android-Standard-Launcher (dp). */
    const val CELL_DP = 70
    const val MIN_DP = 56
    const val MAX_DP = 420

    /** Ecken-Radius gehosteter Widgets (Android 12: system_app_widget_background_radius, 16–28 dp). */
    const val CORNER_DP = 22

    /**
     * Höhe in dp: bevorzugt die Zielzellen der App (Android 12+), sonst die
     * Mindesthöhe; geklemmt auf [MIN_DP]..[MAX_DP].
     */
    fun heightDp(minHeightDp: Float, targetCellsHigh: Int = 0): Int {
        val fromCells = if (targetCellsHigh > 0) targetCellsHigh * CELL_DP - 30 else 0
        val h = maxOf(fromCells.toFloat(), minHeightDp)
        return h.toInt().coerceIn(MIN_DP, MAX_DP)
    }
}

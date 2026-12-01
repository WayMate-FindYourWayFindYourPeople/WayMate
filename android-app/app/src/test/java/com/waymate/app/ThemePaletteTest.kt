package com.waymate.app

import androidx.compose.ui.graphics.toArgb
import com.waymate.app.ui.theme.BorderSand
import com.waymate.app.ui.theme.BorderTaupe
import com.waymate.app.ui.theme.BronzeAccent
import com.waymate.app.ui.theme.DarkUmberInk
import com.waymate.app.ui.theme.ErrorCrimson
import com.waymate.app.ui.theme.MutedSandSurface
import com.waymate.app.ui.theme.MutedStoneText
import com.waymate.app.ui.theme.ObsidianInk
import com.waymate.app.ui.theme.ObsidianPrimary
import com.waymate.app.ui.theme.PureWhiteSurface
import com.waymate.app.ui.theme.SoftSandSurface
import com.waymate.app.ui.theme.SubtleStoneText
import com.waymate.app.ui.theme.WarmBeigeSurface
import com.waymate.app.ui.theme.WarmCreamBackground
import com.waymate.app.ui.theme.WarmLinenContainer
import com.waymate.app.ui.theme.WarmStoneSurface
import com.waymate.app.ui.theme.WarmTaupeAccent
import com.waymate.app.ui.theme.WarmUmberSecondary
import org.junit.Assert.assertEquals
import org.junit.Test

class ThemePaletteTest {

    @Test
    fun `theme palette tokens match extracted Figma hex values`() {
        assertEquals(0xFFFCF9F2.toInt(), WarmCreamBackground.toArgb())
        assertEquals(0xFFF6F3EC.toInt(), WarmBeigeSurface.toArgb())
        assertEquals(0xFFFFFFFF.toInt(), PureWhiteSurface.toArgb())
        assertEquals(0xFFF0EEE7.toInt(), WarmStoneSurface.toArgb())
        assertEquals(0xFFEBE8E1.toInt(), SoftSandSurface.toArgb())
        assertEquals(0xFFE5E2DB.toInt(), MutedSandSurface.toArgb())
        assertEquals(0xFFEAE1D9.toInt(), WarmLinenContainer.toArgb())
        assertEquals(0xFF000000.toInt(), ObsidianPrimary.toArgb())
        assertEquals(0xFF1C1C18.toInt(), ObsidianInk.toArgb())
        assertEquals(0xFF1F1B16.toInt(), DarkUmberInk.toArgb())
        assertEquals(0xFF4B463F.toInt(), WarmUmberSecondary.toArgb())
        assertEquals(0xFF635D57.toInt(), MutedStoneText.toArgb())
        assertEquals(0xFF69635D.toInt(), SubtleStoneText.toArgb())
        assertEquals(0xFF8C8374.toInt(), BronzeAccent.toArgb())
        assertEquals(0xFF7C766E.toInt(), WarmTaupeAccent.toArgb())
        assertEquals(0xFFCDC5BC.toInt(), BorderTaupe.toArgb())
        assertEquals(0xFFD8C9B5.toInt(), BorderSand.toArgb())
        assertEquals(0xFFBA1A1A.toInt(), ErrorCrimson.toArgb())
    }
}

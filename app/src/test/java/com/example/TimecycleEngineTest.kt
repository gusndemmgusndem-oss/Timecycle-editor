package com.example

import com.example.core.BatchOpType
import com.example.core.ColorMath
import com.example.core.GtaTimeSlots
import com.example.core.TimecycleTemplates
import com.example.core.XmlTimecycleEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TimecycleEngineTest {

    @Test
    fun parseTemplate_detectsParametersAndRgbTriplets() {
        val xml = TimecycleTemplates.defaultTemplate.xmlContent.toByteArray(Charsets.UTF_8)
        val engine = XmlTimecycleEngine(xml)

        assertEquals("timecycle_keyframe_data", engine.rootTagName)
        assertTrue(engine.totalParameterCount() >= 30)

        val colors = engine.snapshotColorGroups()
        assertTrue(colors.any { it.baseName == "sky_zenith_col" })
        assertTrue(colors.any { it.baseName == "sky_horizon_col" })
        assertTrue(colors.any { it.baseName == "fog_col" })
    }

    @Test
    fun placeholderTemplate_isPreservedAndCannotBeIntroduced() {
        val xml = TimecycleTemplates.defaultTemplate.xmlContent.toByteArray(Charsets.UTF_8)
        val engine = XmlTimecycleEngine(xml)
        val tplParam = engine.snapshotParameters().first { it.tagName == "reflection_tweak_template" }
        assertTrue(tplParam.hasPlaceholder)

        // Updating non-placeholder slots succeeds
        val tokens = tplParam.tokens.toMutableList()
        tokens[4] = "0.88"
        assertTrue(engine.editParameterRaw(tplParam.id, tokens.joinToString(" ")))

        // Introducing a new placeholder on slot 4 must throw
        tokens[4] = "P.PPPP"
        var threw = false
        try {
            engine.editParameterRaw(tplParam.id, tokens.joinToString(" "))
        } catch (_: IllegalArgumentException) {
            threw = true
        }
        assertTrue(threw)
    }

    @Test
    fun batchMultiply_andAtomicUndoRedo_workCorrectly() {
        val xml = TimecycleTemplates.defaultTemplate.xmlContent.toByteArray(Charsets.UTF_8)
        val engine = XmlTimecycleEngine(xml)
        val zenithR = engine.snapshotParameters().first { it.tagName == "sky_zenith_col_r" }
        val zenithG = engine.snapshotParameters().first { it.tagName == "sky_zenith_col_g" }
        val beforeR = zenithR.numericAt(8)!!
        val beforeG = zenithG.numericAt(8)!!

        val changed = engine.applyBatchOperation(
            targetIds = listOf(zenithR.id, zenithG.id),
            slotIndices = setOf(8),
            opType = BatchOpType.MULTIPLY,
            numericArg = 1.5,
        )
        assertEquals(2, changed)
        assertEquals(beforeR * 1.5, engine.parameterById(zenithR.id)!!.numericAt(8)!!, 0.02)
        assertEquals(beforeG * 1.5, engine.parameterById(zenithG.id)!!.numericAt(8)!!, 0.02)

        // Single undo reverts BOTH parameters atomically
        assertNotNull(engine.undo())
        assertEquals(beforeR, engine.parameterById(zenithR.id)!!.numericAt(8)!!, 0.001)
        assertEquals(beforeG, engine.parameterById(zenithG.id)!!.numericAt(8)!!, 0.001)
        assertEquals(0, engine.modifiedCount())

        // Redo re-applies both
        assertNotNull(engine.redo())
        assertEquals(2, engine.modifiedCount())
    }

    @Test
    fun colorMath_hexAndHsvRoundTrip() {
        val (r, g, b) = ColorMath.parseHex("#FFB347")!!
        val hsv = ColorMath.rgbToHsv(r, g, b)
        val (r2, g2, b2) = ColorMath.hsvToRgb(hsv[0], hsv[1], hsv[2])
        assertEquals("#FFB347", ColorMath.rgbToHex(r2, g2, b2))
    }

    @Test
    fun previewScene_samplesAcrossAllHoursSmoothly() {
        val xml = TimecycleTemplates.defaultTemplate.xmlContent.toByteArray(Charsets.UTF_8)
        val engine = XmlTimecycleEngine(xml)
        val noon = engine.samplePreviewScene(12f)
        val midnight = engine.samplePreviewScene(0f)
        assertFalse(noon.zenithColor == midnight.zenithColor)
        assertEquals("12:00", GtaTimeSlots.formatHour(12f))
        assertEquals(5, GtaTimeSlots.nearestSlotIndex(12.2f))
    }
}

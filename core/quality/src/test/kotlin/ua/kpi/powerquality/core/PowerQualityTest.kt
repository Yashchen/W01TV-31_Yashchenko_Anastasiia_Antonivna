package ua.kpi.powerquality.core

import org.junit.Assert.assertEquals
import org.junit.Test

class PowerQualityTest {
    @Test
    fun `nominal values are evaluated as good`() {
        val sample = PowerQualitySample(230.0, 50.0, 2.0, 0.96, 5.0, 1104.0, "test")
        assertEquals(QualityStatus.GOOD, PowerQualityAnalyzer.evaluate(sample))
    }

    @Test
    fun `high distortion is evaluated as warning`() {
        val sample = PowerQualitySample(230.0, 50.0, 6.0, 0.96, 5.0, 1104.0, "test")
        assertEquals(QualityStatus.WARNING, PowerQualityAnalyzer.evaluate(sample))
    }

    @Test
    fun `out of range voltage is evaluated as critical`() {
        val sample = PowerQualitySample(260.0, 50.0, 2.0, 0.96, 5.0, 1248.0, "test")
        assertEquals(QualityStatus.CRITICAL, PowerQualityAnalyzer.evaluate(sample))
    }

    @Test
    fun `voltage deviation uses 230 volt nominal value`() {
        assertEquals(0.0, PowerQualityAnalyzer.voltageDeviationPercent(230.0), 0.0001)
    }
}

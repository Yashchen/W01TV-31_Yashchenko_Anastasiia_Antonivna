package ua.kpi.powerquality.core

import kotlin.random.Random

/** Навчальна модель вимірювань системи контролю якості електроенергії. */
data class PowerQualitySample(
    val voltage: Double,
    val frequency: Double,
    val thd: Double,
    val powerFactor: Double,
    val current: Double,
    val activePower: Double,
    val measuredAt: String
)

enum class QualityStatus(val title: String, val description: String) {
    GOOD("У нормі", "Основні показники перебувають у заданих навчальних межах."),
    WARNING("Потрібна увага", "Один або кілька показників наблизилися до граничних значень."),
    CRITICAL("Відхилення", "Виявлено суттєве відхилення одного або кількох показників.")
}

/** Розрахункова логіка відокремлена від UI для повторного використання та тестування. */
object PowerQualityAnalyzer {
    const val NOMINAL_VOLTAGE = 230.0
    const val NOMINAL_FREQUENCY = 50.0

    /** Навчальні пороги для демонстрації. Вони не є нормативною оцінкою відповідності. */
    fun evaluate(sample: PowerQualitySample): QualityStatus {
        val critical = sample.voltage !in 207.0..253.0 ||
            sample.frequency !in 49.5..50.5 ||
            sample.thd > 8.0 ||
            sample.powerFactor < 0.80

        if (critical) return QualityStatus.CRITICAL

        val warning = sample.voltage !in 218.5..241.5 ||
            sample.frequency !in 49.8..50.2 ||
            sample.thd > 5.0 ||
            sample.powerFactor < 0.90

        return if (warning) QualityStatus.WARNING else QualityStatus.GOOD
    }

    fun voltageDeviationPercent(voltage: Double): Double =
        ((voltage - NOMINAL_VOLTAGE) / NOMINAL_VOLTAGE) * 100.0

    /** Генерує демонстраційний набір, який імітує показники вимірювального пристрою. */
    fun generateDemoSample(random: Random = Random.Default): PowerQualitySample {
        val voltage = random.nextDouble(215.0, 246.0)
        val frequency = random.nextDouble(49.72, 50.28)
        val thd = random.nextDouble(1.4, 6.8)
        val powerFactor = random.nextDouble(0.84, 0.99)
        val current = random.nextDouble(2.5, 12.0)
        val activePower = voltage * current * powerFactor

        return PowerQualitySample(
            voltage = voltage,
            frequency = frequency,
            thd = thd,
            powerFactor = powerFactor,
            current = current,
            activePower = activePower,
            measuredAt = "Демонстраційне вимірювання"
        )
    }
}

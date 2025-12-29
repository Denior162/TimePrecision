import org.example.SnapTime
import org.example.TimePrecision
import kotlin.test.Test
import kotlin.test.assertEquals

class SnapTimeTest {

    @Test
    fun `should snap to nearest 15 minutes in SmartHybrid mode`() {
        val time = SnapTime(10, 12, TimePrecision.SmartHybrid)
        assertEquals(10, time.snappedMinute)

        val time2 = SnapTime(10, 13, TimePrecision.SmartHybrid)
        assertEquals(15, time2.snappedMinute)
    }

    @Test
    fun `should increment hour when next step rolls over 60 minutes`() {
        val lastStep = SnapTime(23, 50, TimePrecision.SmartHybrid)
        val nextStep = lastStep.next()

        assertEquals(0, nextStep.hour)
        assertEquals(0, nextStep.snappedMinute)
    }

    @Test
    fun `should handle midnight correctly`() {
        val midnight = SnapTime(23, 59, TimePrecision.OneMinute)
        assertEquals(0, midnight.next().hour)
    }
}
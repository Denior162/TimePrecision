import org.example.TimePrecision
import kotlin.test.Test
import kotlin.test.assertEquals

class TimePrecisionTest {

    @Test
    fun `SmartHybrid should have exactly 8 steps`() {
        val precision = TimePrecision.SmartHybrid
        assertEquals(8, precision.getAllowedMinutes().size)
    }

    @Test
    fun `SmartHybrid should contain specific semantic points`() {
        val expected = listOf(0, 10, 15, 20, 30, 40, 45, 50)
        val actual = TimePrecision.SmartHybrid.getAllowedMinutes()

        assertEquals(expected, actual)
    }

    @Test
    fun `all precision levels should have steps matching their list size`() {
        val levels = listOf(
            TimePrecision.FiveMinutes,
            TimePrecision.TenMinutes,
            TimePrecision.SmartHybrid
        )

        levels.forEach {
            assertEquals(it.steps, it.getAllowedMinutes().size)
        }
    }
}
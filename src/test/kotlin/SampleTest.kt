package dev.jen.sample68
import org.junit.Test
import org.junit.Assert.assertEquals
class SampleTest {
    @Test fun boundaries() {
        assertEquals(setOf(1),toggle(emptySet(),1))
        assertEquals(setOf(2),toggle(setOf(1,2),1))
    }
}

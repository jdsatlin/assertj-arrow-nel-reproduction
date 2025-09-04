import arrow.core.nonEmptyListOf
import org.junit.jupiter.api.Test
import `in`.rcard.assertj.arrowcore.NonEmptyListAssert.Companion.assertThat
class ReproductionTest {
    @Test
    fun minimumReproduction() {
        val nel = nonEmptyListOf("a", "b", "c")

        /*
        Errors at runtime with
        java.lang.NoSuchMethodError: 'in.rcard.assertj.arrowcore.NonEmptyListAssert in.rcard.assertj.arrowcore.NonEmptyListAssert$Companion.assertThat-97PweJY(java.util.List)'
        with Arrow 2.1.2, but runs fine with arrow 1.2.4
         */
        assertThat(nel)
    }
}
import io.kotest.core.spec.style.AnnotationSpec
import io.kotest.matchers.shouldBe

class AnnotationSpecReproducerTest : AnnotationSpec() {
    @Test
    fun `this test passes`() {
        1 + 1 shouldBe 2
    }

    @Test
    fun `this test fails intentionally`() {
        1 + 1 shouldBe 3 // intentionally failing
    }

    @Test
    fun `this test also passes`() {
        "hello" shouldBe "hello"
    }
}

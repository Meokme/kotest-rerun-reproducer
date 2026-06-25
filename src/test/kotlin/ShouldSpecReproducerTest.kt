import io.kotest.core.spec.style.ShouldSpec
import io.kotest.matchers.shouldBe

class ShouldSpecReproducerTest :
    ShouldSpec({
        context("rerun failed tests reproducer") {
            should("this test passes") {
                1 + 1 shouldBe 2
            }
            should("this test fails intentionally") {
                1 + 1 shouldBe 3 // intentionally failing
            }
            should("this test also passes") {
                "hello" shouldBe "hello"
            }
        }
    })

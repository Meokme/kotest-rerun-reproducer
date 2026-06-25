import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class FunSpecReproducerTest :
    FunSpec({
        test("this test passes") {
            1 + 1 shouldBe 2
        }
        test("this test fails intentionally") {
            1 + 1 shouldBe 3 // intentionally failing
        }
        test("this test also passes") {
            "hello" shouldBe "hello"
        }
    })

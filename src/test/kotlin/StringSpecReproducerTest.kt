import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class StringSpecReproducerTest :
    StringSpec({
        "this test passes" {
            1 + 1 shouldBe 2
        }
        "this test fails intentionally" {
            1 + 1 shouldBe 3 // intentionally failing
        }
        "this test also passes" {
            "hello" shouldBe "hello"
        }
    })

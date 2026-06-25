import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.shouldBe

class WordSpecReproducerTest :
    WordSpec({
        "rerun failed tests reproducer" should {
            "this test passes" {
                1 + 1 shouldBe 2
            }
            "this test fails intentionally" {
                1 + 1 shouldBe 3 // intentionally failing
            }
            "this test also passes" {
                "hello" shouldBe "hello"
            }
        }
    })

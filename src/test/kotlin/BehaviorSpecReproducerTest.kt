import io.kotest.core.spec.style.BehaviorSpec
import io.kotest.matchers.shouldBe

class BehaviorSpecReproducerTest :
    BehaviorSpec({
        given("rerun failed tests reproducer") {
            `when`("running passing test") {
                then("this test passes") {
                    1 + 1 shouldBe 2
                }
            }
            `when`("running failing test") {
                then("this test fails intentionally") {
                    1 + 1 shouldBe 3 // intentionally failing
                }
            }
            `when`("running another passing test") {
                then("this test also passes") {
                    "hello" shouldBe "hello"
                }
            }
        }
    })

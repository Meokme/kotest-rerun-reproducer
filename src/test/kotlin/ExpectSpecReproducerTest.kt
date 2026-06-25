import io.kotest.core.spec.style.ExpectSpec
import io.kotest.matchers.shouldBe

class ExpectSpecReproducerTest :
    ExpectSpec({
        context("rerun failed tests reproducer") {
            expect("this test passes") {
                1 + 1 shouldBe 2
            }
            expect("this test fails intentionally") {
                1 + 1 shouldBe 3 // intentionally failing
            }
            expect("this test also passes") {
                "hello" shouldBe "hello"
            }
        }
    })

import io.kotest.core.spec.style.FeatureSpec
import io.kotest.matchers.shouldBe

class FeatureSpecReproducerTest :
    FeatureSpec({
        feature("rerun failed tests reproducer") {
            scenario("this test passes") {
                1 + 1 shouldBe 2
            }
            scenario("this test fails intentionally") {
                1 + 1 shouldBe 3 // intentionally failing
            }
            scenario("this test also passes") {
                "hello" shouldBe "hello"
            }
        }
    })

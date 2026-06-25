import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe

class DescribeSpecReproducerTest :
    DescribeSpec({

        describe("rerun failed tests reproducer") {

            it("this test passes") {
                1 + 1 shouldBe 2
            }

            it("this test fails intentionally") {
                1 + 1 shouldBe 3 // intentionally failing
            }

            it("this test also passes") {
                "hello" shouldBe "hello"
            }
        }
    })

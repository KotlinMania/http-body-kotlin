// port-lint: tests size_hint.rs
package io.github.kotlinmania.httpbody.sizehint

import io.github.kotlinmania.rustlang.core.clone.clone

public class SizeHintInlineTests {
    /**
     * Asserts that SizeHint addition is perfect with a basic proof
     */
    @kotlin.test.Test
    public fun sizeHintAdditionProof() {
        /**
         * Converts a SizeHint to a tuple for equality checks and matching
         */
        fun toParts(s: SizeHint): Pair<ULong, ULong?> = Pair(s.lower(), s.upper())

        //
        // Additionally, we assert a withExact remains intact if we add two withExact's together
        //
        // Additionally, we assert that all operations are equivalent if we do a + b vs b + a
        // asserts a + b == b + a == eq
        // assuming addition itself is perfect, there are 3 distinct states:
        // (_, Some(_)) + (_, Some(_)) => (_ + _, Some(_ + _))
        // (_, Some(_)) + (_, None) => (_ + _, None)
        // (_, None) + (_, None) => (_ + _, None)
        //
        // we can assert this in the typesystem! (and name them for our tests)
        run {
            val matchVal = Pair(toParts(SizeHint.new()), toParts(SizeHint.new()))
            when {
                matchVal.first.second != null && matchVal.second.second != null -> {}
                // 1
                matchVal.first.second == null && matchVal.second.second == null -> {}
                // 2
                // note that these cases are identical if we can prove lhs + rhs is equivalent to rhs + lhs
                // see below, we do prove that!
                matchVal.first.second != null && matchVal.second.second == null -> {}
                // 3
                else -> {}
            }
        }
        // note that we use increasing powers of two every time we fetch a number, this ensures all
        // numbers will add uniquely
        val exact1 = SizeHint.withExact(1uL)
        val exact2 = SizeHint.withExact(2uL)
        check(toParts(exact1.clone() + exact2.clone()) == toParts(SizeHint.withExact(1uL + 2uL)))
        check(toParts(exact2.clone() + exact1.clone()) == toParts(SizeHint.withExact(1uL + 2uL)))
        val someLhs = SizeHint(lower = 4uL, upper = 8uL)
        val someRhs = SizeHint(lower = 16uL, upper = 32uL)
        check(toParts(someLhs.clone() + someRhs.clone()) == Pair(4 + 16, 8 + 32))
        check(toParts(someRhs.clone() + someLhs.clone()) == Pair(4 + 16, 8 + 32))
        val noneLhs = SizeHint(lower = 64uL, upper = null)
        val noneRhs = SizeHint(lower = 128uL, upper = null)
        check(toParts(noneLhs.clone() + noneRhs.clone()) == Pair(64 + 128, null))
        check(toParts(noneRhs.clone() + noneLhs.clone()) == Pair(64 + 128, null))
        check(toParts(someLhs.clone() + noneRhs.clone()) == Pair(4 + 128, null))
        check(toParts(noneRhs.clone() + someLhs.clone()) == Pair(4 + 128, null))
    }

    /**
     * Asserts that some "real data" gets passed through without issue
     */
    @kotlin.test.Test
    public fun sizeHintAdditionBasic() {
        val exactL = SizeHint.withExact(20uL)
        val exactR = SizeHint.withExact(5uL)
        check(25 == (exactL + exactR).exact())
        val inexactL = SizeHint(lower = 25uL, upper = null)
        val inexactR = SizeHint(lower = 10uL, upper = 50uL)
        val inexact = inexactL + inexactR
        check(inexact.lower() == 35)
        check(inexact.upper() == null)
        val exactInexact = exactL + inexactR
        check(exactInexact.lower() == 30)
        check(exactInexact.upper() == 70)
        // same as previous but reversed operation order
        val inexactExact = inexactR + exactL
        check(inexactExact.lower() == 30)
        check(inexactExact.upper() == 70)
    }
}

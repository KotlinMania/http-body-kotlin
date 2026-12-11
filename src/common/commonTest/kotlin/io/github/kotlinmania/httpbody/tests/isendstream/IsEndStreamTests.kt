// port-lint: tests tests/is_end_stream.rs
package io.github.kotlinmania.httpbody.tests.isendstream

import io.github.kotlinmania.httpbody.Body
import io.github.kotlinmania.httpbody.frame.Frame
import io.github.kotlinmania.httpbody.sizehint.SizeHint
import io.github.kotlinmania.rustlang.alloc.alloc.Global
import io.github.kotlinmania.rustlang.alloc.vec.Vec
import io.github.kotlinmania.rustlang.core.clone.clone
import io.github.kotlinmania.rustlang.core.io.cursor.Cursor
import io.github.kotlinmania.rustlang.core.pin.Pin
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.task.poll.Poll
import io.github.kotlinmania.rustlang.core.task.wake.Context

public typealias Data = Cursor<Vec<UByte, Global>>

public typealias Error = Unit

public open class Mock(internal var sizeHint: SizeHint) : Body {
    public open fun pollFrame(cx: Context): Poll<Result<Frame<Cursor<Vec<UByte, Global>>>, Unit>?> {
        return Poll.Ready(null)
    }

    public open fun sizeHint(): SizeHint {
        return this.sizeHint
    }
}

public class IsEndStreamTests {
    @kotlin.test.Test
    public fun isEndStreamTrue() {
        val combos = listOf(Triple(null, null, false), Triple(123, null, false), Triple(0, 123, false), Triple(123, 123, false), Triple(0, 0, false))
        for ((lower, upper, isEndStream) in combos) {
            var sizeHint = SizeHint.new()
            check(0 == sizeHint.lower())
            check(sizeHint.upper() == null)
            if (lower != null) {
                val lower1 = lower
                sizeHint.setLower(lower1)
            }
            if (upper != null) {
                val upper1 = upper
                sizeHint.setUpper(upper1)
            }
            var mock = Mock(sizeHint = sizeHint)
            check(isEndStream == Pin.new(mock).isEndStream())
        }
    }

    @kotlin.test.Test
    public fun isEndStreamDefaultFalse() {
        var mock = Mock(sizeHint = SizeHint.default())
        check(!Pin.new(mock).isEndStream()) { "size_hint = ${mock.sizeHint.clone()}" }
    }
}

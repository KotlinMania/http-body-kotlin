package io.github.kotlinmania.httpbody

import io.github.kotlinmania.bytes.buf.bufimpl.Buf
import io.github.kotlinmania.bytes.bytes.Bytes
import io.github.kotlinmania.http.request.Request
import io.github.kotlinmania.http.response.Response
import io.github.kotlinmania.httpbody.frame.Frame
import io.github.kotlinmania.httpbody.sizehint.SizeHint
import io.github.kotlinmania.rustlang.alloc.string.RustAllocString
import io.github.kotlinmania.rustlang.core.convert.Infallible
import io.github.kotlinmania.rustlang.core.error.Error
import io.github.kotlinmania.rustlang.core.mem.take
import io.github.kotlinmania.rustlang.core.pin.Pin
import io.github.kotlinmania.rustlang.core.pin.getMut
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.getMut
import io.github.kotlinmania.rustlang.core.slice.len
import io.github.kotlinmania.rustlang.core.str.len
import io.github.kotlinmania.rustlang.core.task.poll.Poll
import io.github.kotlinmania.rustlang.core.task.wake.Context

public fun <Data, Error, P> Pin<P>.pollFrame(cx: Context): Poll<Result<Frame<Data>, Error>?> where Data : Buf = this.getMut().asMut().pollFrame(cx)

public fun <Data, Error, P> Pin<P>.isEndStream(): Boolean where Data : Buf = this.asRef().isEndStream()

public fun <Data, Error, P> Pin<P>.sizeHint(): SizeHint where Data : Buf = this.asRef().sizeHint()

public fun <Data, Error, B : Body<Data, Error>> Request<B>.pollFrame(cx: Context): Poll<Result<Frame<Data>, Error>?> where Data : Buf {
    // SAFETY:
    // A pin projection.
    return this.mapUncheckedMut(Request::bodyMut).pollFrame(cx)
}

public fun <Data, Error, B : Body<Data, Error>> Request<B>.isEndStream(): Boolean where Data : Buf = this.body().isEndStream()

public fun <Data, Error, B : Body<Data, Error>> Request<B>.sizeHint(): SizeHint where Data : Buf = this.body().sizeHint()

public fun <Data, Error, B : Body<Data, Error>> Response<B>.pollFrame(cx: Context): Poll<Result<Frame<Data>, Error>?> where Data : Buf {
    // SAFETY:
    // A pin projection.
    return this.mapUncheckedMut(Response::bodyMut).pollFrame(cx)
}

public fun <Data, Error, B : Body<Data, Error>> Response<B>.isEndStream(): Boolean where Data : Buf = this.body().isEndStream()

public fun <Data, Error, B : Body<Data, Error>> Response<B>.sizeHint(): SizeHint where Data : Buf = this.body().sizeHint()

public fun RustAllocString.pollFrame(cx: Context): Poll<Result<Frame<Bytes>, Infallible>?> =
    if (!this.isEmpty()) {
        val s = take(this.asStr(), { RustAllocString.default() })
        Poll.Ready(Result.Ok(Frame.data(s.intoBytes().into())))
    } else {
        Poll.Ready(null)
    }

public fun RustAllocString.isEndStream(): Boolean = this.isEmpty()

public fun RustAllocString.sizeHint(): SizeHint = SizeHint.withExact(this.len().toULong())

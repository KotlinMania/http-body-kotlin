package io.github.kotlinmania.httpbody

import io.github.kotlinmania.httpbody.frame.Frame
import io.github.kotlinmania.httpbody.sizehint.SizeHint
import io.github.kotlinmania.rustlang.core.error.Error
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.task.poll.Poll
import io.github.kotlinmania.rustlang.core.task.wake.Context

/**
 * Trait representing a streaming body of a Request or Response.
 *
 * Individual frames are streamed via the `pollFrame` function, which asynchronously yields
 * instances of [Frame.Data].
 *
 * Frames can contain a data buffer of type `Self.Data`. Frames can also contain an optional
 * set of trailers used to finalize the request/response exchange. This is mostly used when using
 * the HTTP/2.0 protocol.
 *
 * The `sizeHint` function provides insight into the total number of bytes that will be streamed.
 */
public interface Body<Data, Error> {
    /**
     * Attempt to pull out the next frame of this stream.
     *
     * # Return value
     *
     * This function returns:
     *
     * - `Poll.Pending` if the next frame is not ready yet.
     * - `Poll.Ready(Some(Ok(frame)))` when the next frame is available.
     * - `Poll.Ready(Some(Err(error)))` when an error has been reached.
     * - `Poll.Ready(None)` means that all of the frames in this stream have been returned, and
     *   that the end of the stream has been reached.
     *
     * If `Poll.Ready(Some(Err(error)))` is returned, this body should be discarded.
     *
     * Once the end of the stream is reached, implementations should continue to return
     * `Poll.Ready(None)`.
     */
    public fun pollFrame(cx: Context): Poll<Result<Frame<Data>, Error>?>

    /**
     * A hint that may return `true` when the end of stream has been reached.
     *
     * An end of stream means that `pollFrame` will return `None`.
     *
     * A return value of `false` **does not** guarantee that a value will be
     * returned from `pollFrame`. Combinators or other implementations may
     * not be able to know the end of stream has been reached for this hint.
     *
     * Returning `true` allows consumers of this body to optimize, such as not
     * calling `pollFrame` again.
     */
    public fun isEndStream(): Boolean = false

    /**
     * A hint that returns the bounds on the remaining length of the stream.
     *
     * When the **exact** remaining length of the stream is known, the upper bound will be set and
     * will equal the lower bound.
     */
    public fun sizeHint(): SizeHint = SizeHint.default()
}

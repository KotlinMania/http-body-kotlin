// port-lint: source frame.rs
package io.github.kotlinmania.httpbody.frame

import io.github.kotlinmania.http.header.map.HeaderMap
import io.github.kotlinmania.rustlang.core.result.Result

/**
 * A frame of any kind related to an HTTP stream (body).
 */
public open class Frame<T>(
    public var kind: Kind<T>,
) {
    override fun toString(): String = "Frame(kind=$kind)"

    /**
     * Maps this frame's data to a different type.
     */
    public open fun <D> mapData(f: (T) -> D): Frame<D> =
        when (val matchVal = this.kind) {
            is Kind.Data -> {
                val (data) = matchVal
                Frame(kind = Kind.Data(f(data)))
            }
            is Kind.Trailers -> {
                val (trailers) = matchVal
                Frame(kind = Kind.Trailers(trailers))
            }
        }

    /**
     * Returns whether this is a DATA frame.
     */
    public open fun isData(): Boolean =
        when (this.kind) {
            is Kind.Data -> true
            else -> false
        }

    /**
     * Consumes self into the buf of the DATA frame.
     *
     * Returns an [Err] containing the original [Frame] when frame is not a DATA frame.
     * `Frame.isData` can also be used to determine if the frame is a DATA frame.
     */
    public open fun intoData(): Result<T, Frame<T>> =
        when (val matchVal = this.kind) {
            is Kind.Data -> {
                val (data) = matchVal
                Result.Ok<T, Frame<T>>(data)
            }
            else -> Result.Err<T, Frame<T>>(this)
        }

    /**
     * If this is a DATA frame, returns a reference to it.
     *
     * Returns `None` if not a DATA frame.
     */
    public open fun dataRef(): T? =
        when (val matchVal = this.kind) {
            is Kind.Data -> {
                val (data) = matchVal
                data
            }
            else -> null
        }

    /**
     * If this is a DATA frame, returns a mutable reference to it.
     *
     * Returns `None` if not a DATA frame.
     */
    public open fun dataMut(): T? =
        when (val matchVal = this.kind) {
            is Kind.Data -> {
                val (data) = matchVal
                data
            }
            else -> null
        }

    /**
     * Returns whether this is a trailers frame.
     */
    public open fun isTrailers(): Boolean =
        when (this.kind) {
            is Kind.Trailers -> true
            else -> false
        }

    /**
     * Consumes self into the buf of the trailers frame.
     *
     * Returns an [Err] containing the original [Frame] when frame is not a trailers frame.
     * `Frame.isTrailers` can also be used to determine if the frame is a trailers frame.
     */
    public open fun intoTrailers(): Result<HeaderMap, Frame<T>> =
        when (val matchVal = this.kind) {
            is Kind.Trailers -> {
                val (trailers) = matchVal
                Result.Ok<HeaderMap, Frame<T>>(trailers)
            }
            else -> Result.Err<HeaderMap, Frame<T>>(this)
        }

    /**
     * If this is a trailers frame, returns a reference to it.
     *
     * Returns `None` if not a trailers frame.
     */
    public open fun trailersRef(): HeaderMap? =
        when (val matchVal = this.kind) {
            is Kind.Trailers -> {
                val (trailers) = matchVal
                trailers
            }
            else -> null
        }

    /**
     * If this is a trailers frame, returns a mutable reference to it.
     *
     * Returns `None` if not a trailers frame.
     */
    public open fun trailersMut(): HeaderMap? =
        when (val matchVal = this.kind) {
            is Kind.Trailers -> {
                val (trailers) = matchVal
                trailers
            }
            else -> null
        }

    public companion object {
        /**
         * Create a DATA frame with the provided `Buf`.
         */
        public fun <T> data(buf: T): Frame<T> = Frame(kind = Kind.Data(buf))

        /**
         * Create a trailers frame.
         */
        public fun <T> trailers(map: HeaderMap): Frame<T> = Frame(kind = Kind.Trailers(map))
    }
}

public sealed class Kind<T> {
    // The first two variants are "inlined" since they are undoubtedly
    // the most common. This saves us from having to allocate a
    // boxed trait object for them.
    public data class Data<T>(
        public var value: T,
    ) : Kind<T>()
    public data class Trailers<T>(
        public var value: HeaderMap,
    ) : Kind<T>()
}

// port-lint: source size_hint.rs
package io.github.kotlinmania.httpbody.sizehint

import io.github.kotlinmania.rustlang.core.ops.arith.Add

public typealias Output = SizeHint

/**
 * A `Body` size hint
 *
 * The default implementation returns:
 *
 * * 0 for `lower`
 * * `None` for `upper`.
 */
public open class SizeHint(
    internal var lower: ULong,
    internal var upper: ULong?,
) : Add<SizeHint, SizeHint> {
    public open fun clone(): SizeHint = SizeHint(lower, upper)

    override fun toString(): String = "SizeHint(lower=$lower, upper=$upper)"

    /**
     * Returns the lower bound of data that the `Body` will yield before
     * completing.
     */
    public open fun lower(): ULong = this.lower

    /**
     * Set the value of the `lower` hint.
     *
     * # Panics
     *
     * The function panics if `value` is greater than `upper`.
     */
    public open fun setLower(value: ULong) {
        check(value <= (this.upper ?: ULong.MAX_VALUE))
        this.lower = value
    }

    /**
     * Returns the upper bound of data the `Body` will yield before
     * completing, or `None` if the value is unknown.
     */
    public open fun upper(): ULong? = this.upper

    /**
     * Set the value of the `upper` hint value.
     *
     * # Panics
     *
     * This function panics if `value` is less than `lower`.
     */
    public open fun setUpper(value: ULong) {
        check(value >= this.lower) { "`value` is less than than `lower`" }
        this.upper = value
    }

    /**
     * Returns the exact size of data that will be yielded **if** the
     * `lower` and `upper` bounds are equal.
     */
    public open fun exact(): ULong? =
        if (this.lower == this.upper) {
            this.upper
        } else {
            null
        }

    /**
     * Set the value of the `lower` and `upper` bounds to exactly the same.
     */
    public open fun setExact(value: ULong) {
        this.lower = value
        this.upper = value
    }

    /**
     * Perfectly adds two `SizeHint'`s
     */
    public override fun add(rhs: SizeHint): SizeHint = SizeHint(lower = this.lower() + rhs.lower(), upper = this.upper()?.let({ thisRef -> rhs.upper()?.let({ rhs1 -> thisRef + rhs1 }) }))

    public override operator fun plus(rhs: SizeHint): SizeHint = this.add(rhs)

    public companion object {
        public fun default(): SizeHint = SizeHint(0uL, null)

        /**
         * Returns a new `SizeHint` with default values
         */
        public fun new(): SizeHint = SizeHint.default()

        /**
         * Returns a new `SizeHint` with both upper and lower bounds set to the
         * given value.
         */
        public fun withExact(value: ULong): SizeHint = SizeHint(lower = value, upper = value)
    }
}

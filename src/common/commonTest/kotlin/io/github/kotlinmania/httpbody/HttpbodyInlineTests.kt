package io.github.kotlinmania.httpbody

import io.github.kotlinmania.rustlang.alloc.alloc.Global
import io.github.kotlinmania.rustlang.alloc.vec.Vec
import io.github.kotlinmania.rustlang.core.io.cursor.Cursor
import io.github.kotlinmania.rustlang.core.io.error.Error

// Asynchronous HTTP request or response body.
//
// See [Body] for more details.
//
// [Body]: trait.Body.html

internal fun assertBounds() {
    fun canBeTraitObject(arg0: Body<Cursor<Vec<UByte, Global>>, Error>) {}
}

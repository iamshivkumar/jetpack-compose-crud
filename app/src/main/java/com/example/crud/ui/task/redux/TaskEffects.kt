package com.example.crud.ui.task.redux


typealias Effect<A> = suspend (dispatch: (A) -> Unit) -> Unit

data class ReduceResult<S, A>(
    val state: S,
    val effect: Effect<A>? = null
)

fun <S, A> RR(
    state: S,
    effect: Effect<A>? = null
) = ReduceResult(state, effect)

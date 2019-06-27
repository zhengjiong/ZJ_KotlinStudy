package com.zj.example.kotlin.singleton

/**
 *
 * CreateTime: 2019/6/27  14:16
 * @author 郑炯
 */

fun main(vararg args: String) {
    /**
     * a init 1
     * b init 1
     * b init 2
     * b constructor
     * a init 2
     */
    A()
}

private class A {
    init {
        println("a init 1")
    }

    val b1 = B()

    init {
        println("a init 2")
    }

    class B {
        init {
            println("b init 1")
        }

        constructor() {
            println("b constructor")
        }

        init {
            println("b init 2")
        }
    }


}



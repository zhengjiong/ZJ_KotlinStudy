package com.zj.example.kotlin.advancefunction

/**
 * map(转换)
 * CreateTime: 17/9/28  10:37
 * @author 郑炯
 */
fun anonymousWrapper(lambda: (Int) -> Int) {
    lambda.invoke(1)
}

fun anonymousTest() {
    val a:Unit = anonymousWrapper(fun (i: Int): Int {
        return  i + 1
    })
    anonymousWrapper{
        1
    }
}

fun main(vararg args: String) {
    var e = MapFunctionExample()

    e.test1()
}

class MapFunctionExample {

    fun test1() {
        var intArr = arrayListOf(1, 2, 3, 4)

        intArr.map {
            it + 1
        }.forEach(::println)

        println("------------------------")

        /**
         * Int::toString默认传递了一个自身的实例it
         */
        intArr.map(Int::toString).forEach(::println)
    }
}



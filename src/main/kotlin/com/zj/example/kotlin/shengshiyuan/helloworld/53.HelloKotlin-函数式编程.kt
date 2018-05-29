package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * 函数式编程
 *
 * CreateTime: 18/5/29  08:41
 * @author 郑炯
 */

fun main(vararg args: String) {
    val e = HelloKotlin53()

    val addValue1 = e.myCalculate(1, 2, { a, b ->
        return@myCalculate a + b
    })

    val addValue2 = e.myCalculate(1, 2, { a, b -> a + b })


    val addValue3 = e.myCalculate(1, 2) { a, b -> a + b }


    println("add->$addValue1")
    println("add->$addValue2")
    println("add->$addValue3")
}

class HelloKotlin53 {

    fun myCalculate(a: Int, b: Int, calculate: (Int, Int) -> Int): Int {
        return calculate(a, b)
    }
}
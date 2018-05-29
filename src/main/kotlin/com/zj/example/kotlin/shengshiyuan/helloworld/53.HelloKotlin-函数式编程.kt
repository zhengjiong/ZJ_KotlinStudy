package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * 函数式编程
 *
 * CreateTime: 18/5/29  08:41
 * @author 郑炯
 */

fun main(vararg args: String) {
    val e = HelloKotlin53()

    /**
     * 在默认情况下,lambda表达式中最后一个表达式的值,会隐式作为该lambda表达式的返回值,
     * 但是我们也可以通过全限定的return语法来显示从lambda表达式来返回值.
     */
    val addValue1 = e.myCalculate(1, 2, { a, b ->
        return@myCalculate a + b
    })

    /**
     * 在默认情况下,lambda表达式中最后一个表达式的值,会隐式作为该lambda表达式的返回值,
     * 但是我们也可以通过全限定的return语法来显示从lambda表达式来返回值.
     */
    val addValue2 = e.myCalculate(1, 2, { a, b ->
        a + b   //最后一个表达式的值
    })

    val addValue3 = e.myCalculate(1, 2, { a, b -> a + b })


    val addValue4 = e.myCalculate(1, 2) { a, b -> a + b }


    println("add->$addValue1")
    println("add->$addValue2")
    println("add->$addValue3")
    println("add->$addValue4")
}

class HelloKotlin53 {

    fun myCalculate(a: Int, b: Int, calculate: (Int, Int) -> Int): Int {
        return calculate(a, b)
    }
}
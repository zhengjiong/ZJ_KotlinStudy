package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 18/5/28  16:48
 * @author 郑炯
 */


/*
    高阶函数(high-order function)与lambda

    Lambda表达式格式要求:
    1.一个lambda表达式总是被一对花括号所包围
    2.其参数(如果有的话)位于 -> 之前 (参数类型是可以省略掉的)
    3.执行体位于 -> 之后

    在kotlin中, 如果一个函数的最后一个参数是个函数, 那么可以将lambda表达式作为
    实参传递进去,并且可以在调用时方法圆括号外去使用.
 */

class HelloKotlin52 {
    val multiply: (Int, Int) -> Int = { a, b -> a * b }

    val subtract = { a: Int, b: Int -> a - b }

    val myAction1 = { println("hello world") }
    val myAction2: () -> Unit = { println("hello world") }

    val mayReturnNull: (Int, Int) -> Int? = { _, _ -> null }

    val functionMaybeNull: ((Int, Int) -> Int)? = null
}
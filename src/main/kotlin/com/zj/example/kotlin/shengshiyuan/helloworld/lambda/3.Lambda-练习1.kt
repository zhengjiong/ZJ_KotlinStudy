package com.zj.example.kotlin.shengshiyuan.helloworld.lambda

/**
 *
 * 带接收者的函数字面值
 *
 * Kotlin提供了这样一种功能: 可以通过指定的接收者对象来调用一个函数字面值,
 * 在函数字面值内部,你可以调用接收者对象的方法而无需使用任何额外的修饰符,
 * 这一点非常类似于扩展函数
 *
 * Created by zhengjiong
 * date: 2018/8/19 22:59
 */


/**
 *
 */
fun main(vararg args: String) {

    test(10, { a: Int, b: Int ->
        1
    })

    val arr = arrayOf(1, 2, 3)
    arr.filter { true }.component1()
}

fun test(a: Int, b: (num1: Int, num2: Int) -> Int): Int {
    //return a + b.invoke(3,5)
    return a + b(3, 5)
}


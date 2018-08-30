package com.zj.example.kotlin.shengshiyuan.helloworld.lambda

/**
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


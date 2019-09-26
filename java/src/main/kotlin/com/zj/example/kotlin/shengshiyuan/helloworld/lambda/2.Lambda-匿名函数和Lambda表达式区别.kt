package com.zj.example.kotlin.shengshiyuan.helloworld.lambda

/**
 * Created by zhengjiong
 * date: 2018/8/29 21:29
 */

fun main(args: Array<String>) {
    test1()
}

private fun test1() {
    /**
     * 把参数增加1, 匿名函数写法
     */
    val add1 = fun(x: Int): Int {
        return x + 1
    }

    /**
     * 把参数增加1, lambda表达式写法(完整)
     */
    val add2: (Int) -> Int = {
        it + 1
    }

    /**
     * 把参数增加1, lambda表达式写法(简写)
     */
    val add3 = { it: Int ->
        it + 1
    }
}
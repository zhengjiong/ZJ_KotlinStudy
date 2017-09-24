package com.zj.example.kotlin.advancefunction

/**
 * 闭包:
 * 1.函数的运行环境
 * 2.持有函数的运行状态
 * 3.函数内部可以定义函数
 * 4.函数内部也可以定义类
 *
 * Created by zhengjiong
 * date: 2017/9/24 14:14
 */

fun main(vararg args: String) {
    var result = BiBaoSimple().add(1)
    println(result(2))//3


    println(BiBaoSimple().add(1)(2))//3
}

class BiBaoSimple{
    /**
     * 1.闭包函数完整写法
     */
    fun add(x: Int): (Int) -> Int {
        return fun(y: Int): Int {
            return x + y
        }
    }

    /**
     * 2.完整写法进一步简写,add2的返回值相当于是后面的函数
     */
    fun add2(x: Int) = fun(y: Int): Int {
        return x + y
    }

    /**
     * 3.完再进一步简写
     */
    fun add3(x: Int) = fun(y: Int) = x + y

    /**
     * 4.最终简写,add4的返回值相当于是后面的表达式
     */
    fun add4(x: Int) = { y: Int -> x + y }


    /**
     * 1.匿名闭包函数完整写法
     */
    var anonyAdd1 = fun(x: Int): (Int) -> Int {
        var innerAnonyAdd1 = fun(y: Int): Int {
            return x + y
        }
        return innerAnonyAdd1
    }

    /**
     * 2.匿名闭包函数进一步简写
     */
    var anonyAdd2 = fun(x: Int): (Int) -> Int {
        return fun(y: Int): Int {
            return x + y
        }
    }

    /**
     * 3.匿名闭包函数进一步简写
     */
    var anonyAdd3 = fun(x: Int): (Int) -> Int = fun(y: Int): Int = x + y

    /**
     * 4.匿名闭包函数进一步简写
     */
    var anonyAdd4 = { x: Int -> fun(y: Int): Int = x + y }

    /**
     * 5.匿名闭包函数最终简写
     */
    var anonyAdd5 = { x: Int -> { y: Int -> x + y } }
}

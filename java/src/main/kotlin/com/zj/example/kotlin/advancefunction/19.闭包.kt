package com.zj.example.kotlin.advancefunction

/**
 *
 * Kotlin闭包概念与特性.jpeg
 * 闭包:
 * 1.函数的运行环境
 * 2.持有函数的运行状态
 * 3.黑叔内部可以定义函数
 * 4.函数内部也可以定义类
 *
 * Created by zhengjiong
 * date: 2017/9/24 10:43
 */

fun main(vararg args: String) {
    val f = makeFun()
    f()//1
    f()//2
    f()//3

    println("-------------------")

    var list = test1()
    for (it in list) {
        println(it)
    }

    println("-------------------")

    var x = add(1)
    println(x(2))//3
    println(add(1)(2))//3
}

fun makeFun(): () -> Unit {
    /**
     * 执行fun()的时候, makeFun函数的作用域并没有被释放掉, count还是继续存在
     */
    var count = 0
    return fun() {
        println(++count)
    }
    /*return {
        println(++count)
    }*/
}

fun test1(): Iterable<Long> {
    /**
     * Iterable构造函数接收的是一个lambda表达式:() -> Iterator<T>,
     * 返回一个Iterator接口, 所以可以直接返回实现了该接口的一个匿名内部类
     */
    return Iterable { ->
        object : LongIterator() {
            var next: Long = 0

            override fun hasNext(): Boolean {
                if (next < 10) {
                    next++
                    return true
                } else {
                    return false
                }
            }

            override fun nextLong(): Long {
                return next
            }
        }
    }
}

/**
 * 闭包函数完整写法
 * 简写看20.闭包简写.kt
 */
fun add(x: Int): (Int) -> Int {
    return fun(y: Int): Int {
        return x + y
    }
}


/**
 * 1.匿名闭包函数完整写法
 */
var anonyAdd1 = fun(x: Int): (Int) -> Int {
    var innerAnonyAdd1 = fun(y: Int): Int {
        return x + y
    }
    return innerAnonyAdd1
}


package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * 匿名函数
 *
 * 使用匿名函数的形式来完成55.HelloKotlin-函数式编程3中的列子
 * CreateTime: 18/5/29  14:35
 * @author 郑炯
 */


class HelloKotlin56 {
    //直接这样写会报错, 必须用一个变量来接收
    //fun (x: Int, y: Int) = x + y
    val add = fun(x: Int, y: Int) = x + y
}

fun main(args: Array<String>) {
    //匿名函数写到方法里面,不会报错
    fun(x: Int, y: Int) = x + y

    fun(x: Int, y: Int): Int {
        return x + y
    }

    val arr1 = arrayOf("hello", "world", "helloworld", "welcome")

    //输出所有包含"h"的字符串
    //1.lambda表达式写法
    arr1.filter { it.contains("h") }.forEach { println(it) }

    //2.匿名函数完整写法
    arr1.filter(fun(s: String): Boolean { return s.contains("h") }).forEach(fun(s: String): Unit { println(s) })

    //3.匿名函数简写
    arr1.filter(fun(s) = s.contains("h")).forEach(fun(s) = println(s))

    println("===============================================")

    //输出长度大于5的字符串
    //1.lambda表达式写法
    arr1.filter { it.length > 5 }.forEach { println(it) }

    //2.匿名函数完整写法
    arr1.filter(fun(s: String): Boolean { return s.length > 5 }).forEach(fun(s): Unit { println(s) })

    //3.匿名函数简写
    arr1.filter(fun(s) = s.length > 5).forEach(fun(s) { println(s) })

    println("===============================================")


    //将以字母d结尾的字符串,转换成大写的并输出

    //1.lambda表达式写法
    arr1.filter { it.endsWith("d", ignoreCase = true) }.map { it.toUpperCase() }.forEach { println(it) }

    //2.匿名函数完整写法
    arr1.filter(fun(s: String): Boolean { return s.endsWith("d", ignoreCase = true) }).map(fun(s: String): String { return s.toUpperCase() }).forEach(fun(s: String): Unit { println(s) })

    //3.匿名函数简写
    arr1.filter(fun(s) = s.endsWith("d", ignoreCase = true)).map(fun(s) = s.toUpperCase()).forEach(fun(s) = println(s))
}
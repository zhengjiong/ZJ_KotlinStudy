package com.zj.example.kotlin.helloworld

/**
 *
 * CreateTime: 17/9/6  13:40
 * @author 郑炯
 */

fun main(args: Array<String>) {

    var aLong: Long = 11

    testWhen(1)
    testWhen("hello")
    testWhen(aLong)
    testWhen(11L)
    testWhen(2)
    testWhen(3)
}

/**
 *  when表达式
 *  类似于 Java 中的 switch，但是 Kotlin 更加智能，
 *  可以自动判断参数的类型并转换为响应的匹配值。
 */
fun testWhen(args: Any) {
    when (args) {
        1 -> println("第一项")
        "hello" -> println("这个是字符串hello")
        is Long -> println("这是一个Long类型的数据")
        !is String -> println("这不是String类型的数据")
        else -> println("else类似于Java中的default")
    }
}
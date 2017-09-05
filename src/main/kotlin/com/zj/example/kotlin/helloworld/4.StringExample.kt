package com.zj.example.kotlin.helloworld

val aStr: String = "zhengjiong"
val aFromChars: String = String(charArrayOf('z', 'h', 'e', 'n', 'g', 'j', 'i', 'o', 'n', 'g'))

fun main(args: Array<String>) {

    /**
     * ==比较字符串
     * ===是比较内存地址
     */

    println(aStr == aFromChars)
    println(aStr === aFromChars)

    var arg1: Int = 1
    var arg2: Int = 2

    //java的拼接方式
    println("" + arg1 + " + " + arg2 + " = " + (arg1 + arg2))

    //使用kotlin的字符模板功能, 输出和上面的一样
    println("$arg1 + $arg2 = ${arg1 + arg2}")
}
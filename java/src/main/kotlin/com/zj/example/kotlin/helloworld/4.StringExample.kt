package com.zj.example.kotlin.helloworld

/**
 *
 * CreateTime: 17/9/6  10:40
 * @author 郑炯
 */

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


    //Hello "Trump"
    val sayHello: String = "Hello \"Trump\""
    println(sayHello)


    /**
     * 输出:
     * $1000
     */
    val money: Int = 1000
    println("$" + "$money")
    println("$$money")
    println("\$1000")

    /**
     * 三个引号, 按原本的样式输出
     */
    val rawString: String = """
        zheng jiong  \t
        jiong zheng  \n
        $$money
        """
    println(rawString)
    println(rawString.length)
}
package com.zj.example.kotlin.helloworld

/**
 * 函数的声明
 * CreateTime: 17/9/6  15:10
 * @author 郑炯
 */


fun main(args: Array<String>) {

    //会输出9
    println(getDefaultValue())

    //会输出say zhengjiong
    println(say3())
}


/**
 * 函数使用关键字fun声明，如下代码创建了一个名为say()的函数，
 * 它接受一个String类型的参数，并返回一个String类型的值
 */
fun say1(args: String): String {
    return args
}

/**
 * 同时，在 Kotlin 中，如果像这种简单的函数，可以简写.
 * say1可以这样简写:say2
 */
fun say2(args: String): String = args


/**
 * 如果返回值是int类型, 那么你甚至连返回类型都可以不写,如下:
 */
fun getIntValue(args: Int) = args

/**
 * 函数的默认参数
 */
fun getDefaultValue(args: Int = 9) = args

/**
 * 函数的默认参数
 * 这时候你可以调用say()，来得到默认的字符串 "say zhengjiong"，也可以自己传入参数say("world")来得到传入参数值。
 */
fun say3(args: String = "say zhengjiong"): String = args

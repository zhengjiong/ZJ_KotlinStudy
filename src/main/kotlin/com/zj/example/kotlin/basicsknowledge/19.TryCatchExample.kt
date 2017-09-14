package com.zj.example.kotlin.basicsknowledge

/**
 *
 * CreateTime: 17/9/14  08:47
 * @author 郑炯
 */


fun main(vararg args: String) {
    try {
        var a = args[0].toInt()
        var b = args[1].toInt()
        a / b
    } catch (e: ArrayIndexOutOfBoundsException) {
        println("请输入一个两个整数")
    } finally {
        println("finaly")
    }

    /**
     * 把try catch当成表达式来使用
     */
    var result = try {
        0 / 0
    } catch (e: ArithmeticException) {
        0//返回值0
    } finally {
        //注意finally是不会返回值的
        1
    }
    println("result=$result")//输出result=0
}
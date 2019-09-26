package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 18/5/23  14:27
 * @author 郑炯
 */

/*
    内联函数 (inline function)
    javap -c _49_HelloKotlin_Inline_内联_Kt


 */

fun main(vararg args: String) {
    println(myCalculate(1, 2))
}

fun myCalculate(a: Int, b: Int) = a + b
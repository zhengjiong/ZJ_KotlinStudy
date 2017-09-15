package com.zj.example.kotlin.basicsknowledge

/**
 * 小练习: 计算器
 * Created by zhengjiong
 * date: 2017/9/15 9:19
 */


fun main(vararg args: String) {

    //输入1 + 2
    var input = readLine()

    input ?: return//input如果为null, 直接return

    var list = input!!.split(" ")

    var x = list[0].toDouble()
    var y = list[2].toDouble()
    var op = list[1]

    println("$x $op $y = ${Operator(op).apply(x, y)}")
}

private class Operator(op: String) {
    //如果有初始化代码块, 这里就不需要给opFun初始化值
    var opFun: (x: Double, y: Double) -> Double

    init {
        when (op) {
            "+" -> opFun = { x: Double, y: Double -> x + y }
            "-" -> opFun = { x: Double, y: Double -> x - y }
            "*" -> opFun = { x: Double, y: Double -> x * y }
            "/" -> opFun = { x: Double, y: Double -> x / y }
            else -> {
                throw UnsupportedOperationException("不支持该运算符")
            }
        }
    }

    fun apply(x: Double, y: Double): Double {
        return opFun.invoke(x, y)
    }
}
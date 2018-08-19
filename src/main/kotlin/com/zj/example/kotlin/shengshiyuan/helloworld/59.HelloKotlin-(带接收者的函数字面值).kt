package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * 带接收者的函数字面值
 *
 * Kotlin提供了这样一种功能: 可以通过指定的接收者对象来调用一个函数字面值,
 * 在函数字面值内部,你可以调用接收者对象的方法而无需使用任何额外的修饰符,
 * 这一点非常类似于扩展函数
 *
 * Created by zhengjiong
 * date: 2018/8/19 22:59
 */




//lambda表达式写法
val subtract1: Int.(other: Int) -> Int = {
    this - it
}

//完整写法
val subtract2: Int.(other: Int) -> Int = fun Int.(x: Int): Int {
    return this - x
}

fun main(vararg args: String) {

    println(2.subtract1(1))

    println(2.subtract2(1))
}
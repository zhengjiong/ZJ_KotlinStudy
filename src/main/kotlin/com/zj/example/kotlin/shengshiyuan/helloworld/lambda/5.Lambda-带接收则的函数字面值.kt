package com.zj.example.kotlin.shengshiyuan.helloworld.lambda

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


/**
 * subtract1和subtract2定义在main方法内部, 就只能在main方法中使用, 其他类不能使用.
 * 如果定义在main方法外部就相当于是扩展属性.
 */
fun main(vararg args: String) {


    //lambda表达式写法
    val subtract1: Int.(other: Int) -> Int = {
        this - it
    }

    //完整写法
    val subtract2: Int.(other: Int) -> Int = fun Int.(x: Int): Int {
        return this - x
    }
    println(2.subtract1(1))

    println(2.subtract2(1))

    val subtract3 =fun (other: Int) : Int = 0
    val sum = fun Int.(other: Int): Int = this + other


    test(10, {a:Int, b:Int ->
        1
    })

    val arr = arrayOf(1,2,3)
    arr.filter { true }.component1()
}

fun test(a : Int , b : (num1 : Int , num2 : Int) -> Int) : Int{
    //return a + b.invoke(3,5)
    return a + b(3, 5)
}


package com.zj.example.kotlin.helloworld


val aInt: Int = 1
val bInt: Int = 0xFF
val cInt: Int = 0b00000011


val aLong: Long = 1;
val bLong: Long = Long.MAX_VALUE

val aFloat: Float = 1F
val nanFloat: Float = Float.NaN

val aDouble: Double = 1.0
val bDouble: Double = Double.NaN

fun main(args: Array<String>) {
    println(aInt)
    println(bInt)
    println(cInt)

    println(aLong)
    println(bLong)

    println(aFloat)
    println(nanFloat)

    println(aDouble)
    println(bDouble)

    println(0f / 0f)//输入NaN
}
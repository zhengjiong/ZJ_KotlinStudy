package com.zj.example.kotlin.basicsknowledge

/**
 * Created by zhengjiong
 * date: 2017/9/15 16:05
 */

fun main(vararg args: String) {
    var d1 = Doctor(18)
    //var p1 = Person1(18)

    println(d1.age)
   // println(p1.age)
}

private abstract class Person1(open var age: Int) {

}

private class Doctor(age: Int) : Person1(age) {
    override var age: Int = 0
}
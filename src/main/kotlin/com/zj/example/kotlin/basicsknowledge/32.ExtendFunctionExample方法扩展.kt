package com.zj.example.kotlin.basicsknowledge

/**
 * 方法的扩展
 * Created by zhengjiong
 * date: 2017/9/17 15:18
 */

fun main(args: Array<String>) {

    "abc".pl()
    //println("abc".multiply())

    println("zj".multiply(2))


    println("zj" * 2)
}

fun String.pl() {
    /**
     * this代表当前调用此方法的对象,比如现在是abc字符串
     */
    println(this)
}

fun String.multiply(num: Int): String {
    var sb = StringBuilder()
    for (i in 0 until num) {
        sb.append(this)
    }
    return sb.toString()
}

/**
 * times相当于是*, 给String扩展一个*方法
 */
operator fun String.times(num: Int): String {
    var sb = StringBuilder()
    for (i in 0 until num) {
        sb.append(this)
    }
    return sb.toString()
}


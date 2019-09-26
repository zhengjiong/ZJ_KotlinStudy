package com.zj.example.kotlin.basicsknowledge

/**
 * Created by zhengjiong
 * date: 2017/9/17 11:23
 */

fun main(args: Array<String>) {
    var o = OverloadsExample2()

    println(o.test())
    println(o.test(0))
}

class OverloadsExample2 {

    //什么参数都不传就返回1
    /*fun test(): Int {
        return 1
    }

    fun test(x: Int): Int {
        return x + 1
    }*/

    /**
     * 上面两个重载方法可以用默认参数来实现,
     * 如果java中想要调用该方法, 必须要加@JvmOverloads
     * 因为有默认参数, java无法识别出来
     */
    @JvmOverloads
    fun test(x: Int = 0): Int {
        return x + 1
    }

}
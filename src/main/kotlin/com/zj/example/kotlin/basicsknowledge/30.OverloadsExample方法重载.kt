package com.zj.example.kotlin.basicsknowledge

/**
 * 方法重载(名称相同参数不同的方法)
 * Created by zhengjiong
 * date: 2017/9/17 11:02
 */

fun main(vararg args: String) {
    var o = OverloadsExample()

    o.test(1)
    o.test(1, 2)
}

class OverloadsExample {

    fun test(){

    }

    fun test(x: Int) {

    }

    fun test(x: Int, y: Int) {

    }
}
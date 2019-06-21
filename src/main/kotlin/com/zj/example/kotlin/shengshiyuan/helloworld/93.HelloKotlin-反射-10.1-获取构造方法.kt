package com.zj.example.kotlin.shengshiyuan.helloworld

import java.io.Serializable

/**
 * Created by zhengjiong
 * date: 2019/6/20 22:23
 */

fun main(args: Array<String>) {
    val kClass = HelloKotlin93_1::class
    /**
     * 会获取到3个构造方法
     */
    println(kClass.constructors)
}

class HelloKotlin93_1(value: Int) {

    constructor(amount: Int, color: String) : this(amount)
    constructor(amount: Int, full: Boolean) : this(amount)
}
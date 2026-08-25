package com.zj.example.kotlin.shengshiyuan.helloworld

import java.io.Serializable
import kotlin.reflect.KFunction0

/**
 * 获取构造方法
 * Created by zhengjiong
 * date: 2019/6/20 22:23
 */

fun main(args: Array<String>) {
    val kClass = HelloKotlin93_1::class
    /**
     * 会获取到3个构造方法
     * 输出:
     * [fun <init>(kotlin.Int, kotlin.String): com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin93_1,
     * fun <init>(kotlin.Int, kotlin.Boolean): com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin93_1,
     * fun <init>(kotlin.Int): com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin93_1]
     */
    println(kClass.constructors)

    //这种方式只有类仅仅只拥有一个构造方法的时候才可以使用
    //println(::HelloKotlin93_1)
    val cons1 = ::HelloKotlin93_2
    val cons2 :() -> HelloKotlin93_2 = ::HelloKotlin93_2
    val cons3 :KFunction0<HelloKotlin93_2> = ::HelloKotlin93_2
}

class HelloKotlin93_1(value: Int) {

    constructor(amount: Int, color: String) : this(amount)
    constructor(amount: Int, full: Boolean) : this(amount)
}

class HelloKotlin93_2() {
}
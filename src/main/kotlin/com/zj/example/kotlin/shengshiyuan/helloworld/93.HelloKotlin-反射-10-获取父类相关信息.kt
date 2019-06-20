package com.zj.example.kotlin.shengshiyuan.helloworld

import java.io.Serializable
import kotlin.reflect.full.superclasses

/**
 * Created by zhengjiong
 * date: 2019/6/20 22:23
 */

fun main(args: Array<String>) {
    val kClass = HelloKotlin93::class

    //[class java.io.Serializable, class kotlin.Any]
    println(kClass.superclasses)
}

class HelloKotlin93 :Serializable {
}
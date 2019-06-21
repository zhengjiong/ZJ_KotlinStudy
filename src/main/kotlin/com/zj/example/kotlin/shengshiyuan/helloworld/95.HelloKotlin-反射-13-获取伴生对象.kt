package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.reflect.full.companionObject

/**
 * Created by zhengjiong
 * date: 2019/6/20 22:23
 */

fun main(args: Array<String>) {
    val demo = HelloKotlin96()

    val kClass = HelloKotlin96::class
    val companionObj = kClass.companionObject
    //class com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin96$Companion
    println(companionObj)

    HelloKotlin96.test1()
}

class HelloKotlin96 {
    companion object {
        fun test1() {
            println("test1")
        }
    }

}
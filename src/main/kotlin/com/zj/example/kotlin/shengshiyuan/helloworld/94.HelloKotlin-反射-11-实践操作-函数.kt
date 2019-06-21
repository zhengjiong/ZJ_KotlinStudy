package com.zj.example.kotlin.shengshiyuan.helloworld

import java.io.Serializable
import kotlin.reflect.full.functions
import kotlin.reflect.full.memberFunctions

/**
 * Created by zhengjiong
 * date: 2019/6/20 22:23
 */

fun main(args: Array<String>) {
    val demo = HelloKotlin94()
    val kClass = HelloKotlin94::class
    //获取test1的function
    val test1Function = kClass.functions.find { it.name == "test1" }
    //执行test1方法
    //输出: test1
    test1Function?.call(demo)


    val test2Function = kClass.functions.find { it.name == "test2" }
    //输出: name=zhengjiong
    test2Function?.call(demo, "zhengjiong")
}

class HelloKotlin94 {

    fun test1() {
        println("test1")
    }

    fun test2(name: String) {
        println("name=$name")
    }
}
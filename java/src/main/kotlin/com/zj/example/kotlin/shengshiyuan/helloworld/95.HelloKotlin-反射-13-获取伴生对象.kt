package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.reflect.KClass
import kotlin.reflect.KFunction
import kotlin.reflect.full.companionObject
import kotlin.reflect.full.functions
import kotlin.reflect.KFunction0

/**
 * 获取伴生对象KClass, 并使用反射的方法调用伴生对象的test1方法
 * Created by zhengjiong
 * date: 2019/6/20 22:23
 */

fun main(args: Array<String>) {
    val demo = HelloKotlin96()

    val kClass = HelloKotlin96::class

    //获取companion object的KClass
    val companionObj: KClass<*>? = kClass.companionObject
    //class com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin96$Companion
    val test1Function = companionObj?.functions?.find { it.name == "test1" }
    test1Function?.call(HelloKotlin96.Companion)

    //上面是通过反射的方式调用伴生对象的test1方法
    println("-----------------------------")
    //下面是通过方法引用的方式调用伴生对象的test1方法
    //因为HelloKotlin96.Companion是一个对象,所以这里的test1KFunction是KFunction0(不带接收者的)
    val test1KFunction: KFunction0<Unit> = HelloKotlin96.Companion::test1
    test1KFunction.call()
}

class HelloKotlin96 {
    companion object {
        fun test1() {
            println("test1")
        }
    }

}
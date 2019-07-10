package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.reflect.*

/**
 * 一个类不论有多少实例, 他们的KClass实例都是同一个对象!, 这里java也是一样一个类不论有多少实例他们的java Class也是同一个对象
 * kotlin:KClass,  KFunction,  KProperty
 * java:  Class ,  Method,     Field
 * Created by zhengjiong
 * date: 2019/6/20 21:48
 */

fun main(args: Array<String>) {
    val demo91 = HelloKotlin91()

    /**
     * KClass对应java中的Class:
     * 两种方式都可以获取到KClass, 而且一个类不论有多少实例,他们的KClass实例都是同一个对象!
     */
    val demo91KClass: KClass<HelloKotlin91> = HelloKotlin91::class
    val demo91KClass2: KClass<out HelloKotlin91> = demo91::class
    //true
    println("a"::class == "b"::class)

    println("-------------------------")

    //获取KFunction
    val method1: KFunction1<HelloKotlin91, Unit> = HelloKotlin91::method1
    val method2: KFunction0<Unit> = demo91::method1

    //false, 这里和KClass不一样
    println(method1 == method2)

    println("-------------------------")
    //获取Kproperty
    val kProperty1: KMutableProperty1<HelloKotlin91, Int> = HelloKotlin91::x
    val kProperty2: KMutableProperty0<Int> = demo91::x

    //false, 这里和KClass不一样
    println(kProperty1 == kProperty2)

    println("-------------------------")
    val kClass3 = Class.forName("java.util.Date").kotlin
    //class java.util.Date, 虽然这里打印出来的是java.util.Date, 但是和java的class是不一样的
    //是经过toString转换后的结果, 下面的kClass3 == Class.forName("java.util.Date")可以证明这点
    println(kClass3)
    //false
    println(kClass3 == Class.forName("java.util.Date"))
    //true
    println(kClass3 == Class.forName("java.util.Date").kotlin)
}

class HelloKotlin91 {
    var x: Int = 0
    fun method1() {

    }

}
package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.reflect.KFunction
import kotlin.reflect.KProperty0
import kotlin.reflect.KProperty1

/**
 * 我们可以引用特定对象的一个实例方法也可以引用特定对象的属性
 * CreateTime: 2019/6/19  14:42
 * @author 郑炯
 */

fun main(args: Array<String>) {
    val demo = HelloKotlin90()
    demo.test1()
}

class HelloKotlin90 {

    fun test1() {
        val str = "abc"

        /**
         * 获取str的get方法引用(特定对象的方法引用)
         */
        val getReference = str::get
        println(getReference::class.java.kotlin)
        /**
         * 输出:
         * b
         */
        println(getReference(1))


        /**
         * "test"对象的length属性引用
         * 输出:
         * 4
         */
        val myProp: KProperty0<Int> = "test"::length
        println(myProp.get())

        /**
         * KProperty1是有一个接收者的属性
         *
         * String类的属性引用
         * KProperty1是带接收者的
         * 输出:
         * 4
         */
        val myProp2: KProperty1<String, Int> = String::length
        println(myProp2.get("test"))

        //2025年4月28日补充:
        val a:(String)->Int = String::length
        //没有任何接收者的属性,包级属性或者拥有一个属性绑定在他上面了
        val b: () -> Int = ""::length
    }
}
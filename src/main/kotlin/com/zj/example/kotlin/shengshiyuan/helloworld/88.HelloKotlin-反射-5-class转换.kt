package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.reflect.jvm.javaField
import kotlin.reflect.jvm.javaGetter

/**
 *
 * CreateTime: 2019/6/19  09:32
 * @author 郑炯
 */

fun main(vararg args: String) {
    val demo = HelloKotlin88(1)
    demo.test1()
}

class HelloKotlin88(val x: Int) {
    fun test1() {
        val demo87 = HelloKotlin87()
        /**
         * HelloKotlin87的KClass
         * class com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin87
         */
        println(HelloKotlin87::class)

        /**
         * 获取x属性的java的get方法
         * public final int com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin88.getX()
         */
        println(HelloKotlin88::x.javaGetter)

        /**
         * 获取x属性的java的x属性信息
         * private final int com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin88.x
         */
        println(HelloKotlin88::x.javaField)

        println("----------------------")

        /**
         * 获取demo87的javaClass
         * class com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin87
         */
        println(demo87.javaClass)

        /**
         * 获取java类所对应的kotlin的类,因为是自己写的类所以, java和kotlin是一样的
         * class com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin87
         */
        println(demo87.javaClass.kotlin)

        /**
         * StringCompanionObject其实是一个没有什么意义的空对象
         * 输出: class kotlin.jvm.internal.StringCompanionObject
         */
        println(String.javaClass)

        /**
         * String$Companion 其实是一个没有什么意义的空对象
         * String$Companion是String内部的Componion对象
         * class kotlin.String$Companion
         */
        println(String.javaClass.kotlin)

        /**
         * class java.lang.String
         */
        println("zj".javaClass)

        /**
         * javaClass所对应的kotlin的class
         * class kotlin.String
         */
        println("zj".javaClass.kotlin)

        println("----------------------")

        /**
         * class kotlin.String
         */
        println(String::class)

    }
}
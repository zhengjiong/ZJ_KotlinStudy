package com.zj.example.kotlin.shengshiyuan.helloworld

import com.zj.example.kotlin.shengshiyuan.helloworld.java.exception.MyException
import kotlin.reflect.KClass


/**
 * Created by zhengjiong
 * date: 2018/10/6 17:24
 */

fun main(vararg args: String) {
    HelloKotlin73().apply {
        test1()
    }
}

class HelloKotlin73 {
    fun test1() {
        //通过::class, 获取到的是Kotlin的class类型:KClass
        //clazz1的类型为:KClass<out MyException>
        val clazz1 = MyException()::class

        //通过::class.java获取到的是Java中的Class对象
        val javaClazz1 = MyException()::class.java

        //通过.javaClass获取到的是Java中的Class对象(Kotlin1.0之后加入该方法!)
        val javaClazz2 = MyException().javaClass

        /**
         * 输出:
         * class MyException (Kotlin reflection is not available)
         */
        println(clazz1)

        /**
         * 输出:
         * class MyException
         */
        println(javaClazz1)

        /**
         * 输出:
         * class MyException
         */
        println(javaClazz2)
    }
}
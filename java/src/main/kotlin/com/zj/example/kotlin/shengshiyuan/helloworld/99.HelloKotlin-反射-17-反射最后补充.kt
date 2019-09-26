package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.reflect.KMutableProperty1
import kotlin.reflect.jvm.javaField
import kotlin.reflect.jvm.javaGetter
import kotlin.reflect.jvm.javaSetter

/**
 *
 * CreateTime: 2019/7/11  10:33
 * @author 郑炯
 */

fun main(args: Array<String>) {
    test1()
}

private fun test1() {
    val topProp = ::myTest
    /**
     * 输出myTest对应的java字段
     * private static java.lang.String com.zj.example.kotlin.shengshiyuan.helloworld._99_HelloKotlin_反射_17_反射最后补充Kt.myTest
     */
    println(topProp.javaField)

    /**
     * 输出companion中name对应的java字段
     * private static final java.lang.String com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin99.name
     */
    println(HelloKotlin99.Companion::name.javaField)


    /**
     * 这个setter是name的setter方法的属性引用
     * 输出:
     * kotlin.reflect.jvm.internal.KMutableProperty1Impl$Setter@5b0abc94
     */
    println(HelloKotlin99::name.setter)


    /**
     * 输出:
     * public final void com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin99.setName(java.lang.String)
     */
    println(HelloKotlin99::name.javaSetter)

    /**
     * 输出:
     * public final java.lang.String com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin99.getName()
     */
    println(HelloKotlin99::name.javaGetter)
}


private var myTest = "myTest"

class HelloKotlin99 {
    var name: String = "Flutter"
    val price: Double = 34.5

    companion object {
        val name = "companion name"
    }
}
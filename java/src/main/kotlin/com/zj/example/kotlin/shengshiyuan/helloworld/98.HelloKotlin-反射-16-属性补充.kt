package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.reflect.KMutableProperty1
import kotlin.reflect.full.createInstance
import kotlin.reflect.full.declaredMemberProperties

/**
 *
 * CreateTime: 2019/7/10  17:39
 * @author 郑炯
 */

fun main(args: Array<String>) {
    //test1()
    test2()
}

/**
 * 使用反射设置一个对象的成员变量并打印出来
 */
private fun test1() {
    val clazz = HelloKotlin98::class
    val instance = clazz.createInstance()
    val props = clazz.declaredMemberProperties

    props.forEach {
        when (it.name) {
            "name" -> {
                val kmp = it as KMutableProperty1<HelloKotlin98, Any>
                kmp.set(instance, "Hadoop")
                println(kmp.get(instance))
            }
            "price" -> {
                println(it.get(instance))
            }
        }
    }
}

/**
 * 使用属性引用设置一个对象的成员变量并打印出来
 */
private fun test2() {
    val instance = HelloKotlin98()
    val nameProperty = HelloKotlin98::name
    val priceProperty = HelloKotlin98::price

    nameProperty.set(instance, "Hadoop")
    println(nameProperty.get(instance))
    println(priceProperty.get(instance))

}

class HelloKotlin98 {
    var name: String = "Flutter"
    val price: Double = 34.5
}
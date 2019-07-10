package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.reflect.KMutableProperty
import kotlin.reflect.KMutableProperty1
import kotlin.reflect.full.memberProperties
import kotlin.reflect.jvm.isAccessible

/**
 * Created by zhengjiong
 * date: 2019/6/20 22:23
 */

fun main(args: Array<String>) {
    val demo = HelloKotlin95()
    val kClass = HelloKotlin95::class

    val nameProperty = kClass.memberProperties.find { it.name == "name" }

    //获取属性值

    //输出:zhengjiong
    //使用属性的get方法
    println(nameProperty?.get(demo))

    //输出:zhengjiong
    //反射的形式调用
    println(nameProperty?.call(demo))

    println("------------------------")

    //修改属性值
    if (nameProperty is KMutableProperty1<HelloKotlin95, *>) {
        //获取setter后顶用set方法
        nameProperty.setter.call(demo, "黑娃")
        //输出: 黑娃
        println(demo.name)

        //nameProperty.set(demo, "小猫")
    }

    //上面是使用反射的方式调用属性name
    println("-------------------------------")
    //下面是通过属性引用的方式调用属性
    val nameKProperty1 = HelloKotlin95::name
    println(nameKProperty1.get(demo))
    nameKProperty1.set(demo, "zhengjiong")
    println(nameKProperty1.get(demo))
}

class HelloKotlin95 {

    var name: String = "zhengjiong"
}
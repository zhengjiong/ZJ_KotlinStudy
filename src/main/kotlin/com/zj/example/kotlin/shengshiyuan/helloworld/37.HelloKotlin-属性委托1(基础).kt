package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

/**
 *
 * CreateTime: 18/3/19  10:01
 * @author 郑炯
 */

//委托属性 (delegated property)

class MyDelegate1 {

    /**
     * 必须使用operator关键字(运算符), 名字也必须是getValue
     *
     * thisRef代表当前这个对象
     * property代表当前这个属性
     */
    operator fun getValue(thisRef: Any?, property: KProperty<*>): String {
        //${property.name}的值为str, 就是属性的名字
        return "$thisRef, your delegated property name is ${property.name}"
    }

    /**
     * 必须使用operator关键字(运算符), 名字也必须是setValue
     *
     * 最后这个value代表当前要赋值的值
     */
    operator fun setValue(thisRef: Any?, property: KProperty<*>, value: String) {
        println("$thisRef, new value is $value")
    }
}

//这里可以继承系统提供的ReadWriteProperty来实现
class MyDelegate2 : ReadWriteProperty<Any?, String> {
    override fun getValue(thisRef: Any?, property: KProperty<*>): String {
        return "$thisRef, your delegated property name is ${property.name}"
    }

    override fun setValue(thisRef: Any?, property: KProperty<*>, value: String) {
        println("$thisRef, new value is $value")
    }
}

class MyPropertyClass {
    //属性委托
    var str: String by MyDelegate1()
    var str2: String by MyDelegate2()
}

fun main(vararg args: String) {
    val myPropertyClass1 = MyPropertyClass()

    /**
     * 输出:
     * MyPropertyClass@87aac27, new value is hello world
     * MyPropertyClass@87aac27, your delegated property name is str
     */
    myPropertyClass1.str = "hello world"//这里会调用setValue方法
    println(myPropertyClass1.str)   //这里会调用getValue方法
}
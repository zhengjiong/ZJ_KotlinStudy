package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.properties.Delegates
import kotlin.properties.ObservableProperty
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

/**
 *
 * CreateTime: 18/3/19  17:29
 * @author 郑炯
 */

//属性委托
//3.可观测属性 (observable)

class HelloKotlin40 {
    /**
     * 第一个参数为, 初始值
     * 第二个参数是一个lambda表达式, 在属性值在赋值之后会被调用.
     */
    var age: Int by Delegates.observable(9) { property: KProperty<*>, oldValue: Int, newValue: Int ->
        println("propertyName=${property.name}, oldValue=$oldValue, newValue=$newValue")
    }

    /**
     * 第一个参数为, 初始值
     * 第二个参数是一个lambda表达式, 在属性值在赋值之前会被调用.
     * 如果返回false代表不修改值, 返回true将修改值.
     * 可以在修改值之前判断是否需要修改,不修改就返回false
     */
    var age2: Int by Delegates.vetoable(9) { property: KProperty<*>, oldValue: Int, newValue: Int ->
        oldValue != 10
    }
}

fun main(args: Array<String>) {
    val obj1 = HelloKotlin40()

    /**
     * 输出:
     * propertyName=age, oldValue=9, newValue=10
     * propertyName=age, oldValue=10, newValue=11
     */
    obj1.age = 10
    obj1.age = 11


}
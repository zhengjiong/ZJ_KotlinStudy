package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.properties.Delegates
import kotlin.reflect.KProperty

/**
 *
 * CreateTime: 18/3/19  17:29
 * @author 郑炯
 */

//属性委托
//3.可观测属性 (observable)

class HelloKotlin40 {
    var age: Int by Delegates.observable(9) { property: KProperty<*>, oldValue: Int, newValue: Int ->
        println("propertyName=${property.name}, oldValue=$oldValue, newValue=$newValue")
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
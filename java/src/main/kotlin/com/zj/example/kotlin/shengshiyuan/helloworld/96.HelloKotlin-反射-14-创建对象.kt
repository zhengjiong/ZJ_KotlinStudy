package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.reflect.full.createInstance

/**
 *
 * CreateTime: 2019/7/10  15:11
 * @author 郑炯
 */
fun main(vararg args: String) {
    val helloKotlin = HelloKotlin961::class

    //补充:这种方式只会调用无参构造方法
    //会调用HelloKotlin961的无参构造方法
    val instance1 = helloKotlin.createInstance()

    //未知商品 | 0.0
    println(instance1.name + " | " + instance1.price)

    println("-------------------------------------------")

    //找到参数为两个的构造方法
    val function = helloKotlin.constructors.find {
        it.parameters.size == 2
    }

    //创建对象
    val instance2 = function?.call("商品1", 22.2)
    //商品1 | 22.2
    println(instance2?.name + " | " + instance2?.price)
}

class HelloKotlin961(var name: String) {
    var price = 0.0

    constructor() : this("未知商品") {
        this.price = 0.0
    }

    constructor(name: String, price: Double) : this(name) {
        this.price = price
    }
}
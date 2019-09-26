package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 18/3/6  15:49
 * @author 郑炯
 */

/*
    类似于Java的匿名内部类, Kotlin对象表达式中的代码是可以访问到外层的变量。
    于Java不同的是, 外层变量无需声明为final。
 */

class OuterClass {

    private var i = 0

    private var myObject1 = object {
        fun method1() {
            /**
             * 和Java不同的是匿名内部类中也可以修改外层类属性的值
             */
            i++
        }
    }
}

fun main(args: Array<String>) {

    var i = 100
    var myObject2 = object {
        fun myMethod() {
            /**
             * 和Java不同的是匿名内部类中也可以修改外层类属性的值
             */
            i++
        }
    }

    //输出100
    println(i)

    myObject2.myMethod()

    //输出101
    println(i)
}
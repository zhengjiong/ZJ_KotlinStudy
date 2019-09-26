package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.reflect.full.declaredFunctions
import kotlin.reflect.full.functions
import kotlin.reflect.full.memberFunctions

/**
 * 对94.HelloKotlin-反射-11-实践操作-函数的补充
 *
 * CreateTime: 2019/7/10  17:39
 * @author 郑炯
 */

fun main(args: Array<String>) {
    val kClass = HelloKotlin97::class
    //functions和memberFunctions都会包含父类的方法
    println(kClass.functions)
    println(kClass.memberFunctions)

    //declaredFunctions只包含自己的方法
    println(kClass.declaredFunctions)

    println("------------------------------------------")
    kClass.declaredFunctions.forEach {
        /**
         * 输出:
         * 2
         * 3
         *
         *
         * method1的参数个数为2
         * method2的参数个数为3
         * 因为方法会增加一个包含接收者的参数 (构造方法不会)
         */
        println(it.parameters.size)

    }


}

class HelloKotlin97 {
    fun method1(message: String) {
        println("method2")
    }

    fun method2(message: String, price: Double) {
        println("method2")
    }
}
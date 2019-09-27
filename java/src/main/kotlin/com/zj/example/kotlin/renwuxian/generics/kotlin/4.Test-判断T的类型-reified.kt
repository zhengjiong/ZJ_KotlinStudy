package com.zj.example.kotlin.renwuxian.generics.kotlin

/**
 *
 * CreateTime:2019-09-27  17:22
 * @author 郑炯
 * @version 1.0
 */

fun main() {
   val test = Test4()
    test.printTypeMatch2<String>("1")
}

/**
 * 在类型擦除过程中，Java 编译器擦除所有类型参数，如果类型参数有界，
 * 则用它的第一个边界替换每个参数，如果没有边界则用 Any 替换
 */
class Test4 {

    /*fun <T>  printTypeMatch1(item: Any) {
        if (item is T) {
            println(item.javaClass)
        }
    }*/

    /**
     * 加reified后可以解除泛型擦除的限制
     */
    inline fun <reified T> printTypeMatch2(item: Any) {
        if (item is T) {
            println(item.javaClass)
        } else {
            println("else")
        }
    }
}
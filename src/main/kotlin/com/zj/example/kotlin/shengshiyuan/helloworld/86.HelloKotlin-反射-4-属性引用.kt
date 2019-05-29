package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.reflect.KProperty0
import kotlin.reflect.KProperty1

/**
 * 属性引用 (Property Reference)
 *
 * 属性引用的用法与函数(方法)引用的用法完全一致, 都是通过 ::的形式来引用
 *
 * 表达式::a表示类型KProperty<Int>的属性对象,我们可以通过get()来获取其值,也可以通过name属性来获取名字.
 *
 * 对于可变属性来说, 比如 var b = 3, ::b返回的是类型KMutableProperty<Int>的值,它拥有一个set()方法.
 *
 * KProperty代表的是一个属性, 这个类的实例是通过:: 这个运算符来获取的
 *
 * CreateTime: 2019/5/24  16:27
 * @author 郑炯
 */

fun main(args: Array<String>) {
    val demo = HelloKotlin87()
    //demo.test1()
    //demo.test2()
    //demo.test3()
}

val a = 3

class HelloKotlin87 {
    val b = 3
    fun test1() {

        //变量的类型
        val referenceA: KProperty0<Int> = ::a
        /**
         * 输出:
         * val a: kotlin.Int
         */
        println(::a)


        //注意referenceB1和referenceB2的区别
        val referenceB1: KProperty1<HelloKotlin87, Int> = HelloKotlin87::b

        /**
         * KProperty0是没有任何接收者的属性:
         * 包级属性或者拥有一个属性绑定在他上面了
         * Represents a property without any kind of receiver.
         * Such property is either originally declared in a receiverless context such as a package,
         * or has the receiver bound to it.
         */
        val referenceB2: KProperty0<Int> = this::b

        /**
         * KProperty1是有一个接收者的属性
         */
        val referenceB3: KProperty1<HelloKotlin87, Int> = HelloKotlin87::b

        /**
         * 变量的类型
         * 输出:
         * val com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin87.b: kotlin.Int
         */
        println(this::b)

        /**
         * 输出:
         * 3
         */
        println(::a.get())

        /**
         * 输出:
         * a
         */
        println(::a.name)
    }

    /**
     * KProperty0实现了() -> R接口
     * KProperty1<String, Int>实现了(T) -> R接口
     */
    fun test2() {
        val referenceA1: KProperty0<Int> = this::b
        val referenceA2: () -> Int = this::b


        val referenceB1: KProperty0<Int> = ::a
        val referenceB2: () -> Int = ::a

        val referenceC1: KProperty1<String, Int> = String::length
        val referenceC2: (String) -> Int = String::length
    }

    /**
     * 因为KProperty1<String, Int>实现了(String) -> Int接口,
     * 所以可以将其传入map()中
     */
    fun test3() {
        val reference: KProperty1<String, Int> = String::length
        val list1 = listOf("a", "ab", "abc", "abcd")
        val list2 = list1.map(reference)
        val list3 = list1.map(String::length)

        /**
         * 输出:
         * [1, 2, 3, 4]
         */
        println(list2)
    }
}
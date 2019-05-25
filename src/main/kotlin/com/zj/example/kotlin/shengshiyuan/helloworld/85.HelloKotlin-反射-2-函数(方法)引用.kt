package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.reflect.KFunction

/**
 * 函数 (方法) 引用
 * 支持重载
 *
 * ::multiplyBy3表示的函数类型: (Int) -> Int 的值
 *
 * 下面那个::multiplyBy3表示的函数类型: (String) -> Int 的值
 *
 * CreateTime: 2019/5/18  09:28
 * @author 郑炯
 */

fun main(args: Array<String>) {
    val demo = HelloKotlin85()
    demo.test4()
}

private fun multiplyBy3(x: Int): Int {
    return x * 3
}

private fun multiplyBy3(x: String): Int {
    return x.toIntOrNull() ?: 0 * 3
}

class HelloKotlin85 {


    /**
     * 重要
     */
    val myReference: (Int) -> Int = ::multiplyBy3
    val myReference2: (String) -> Int = ::multiplyBy3


    fun test1() {
        val list1 = listOf<Int>(1, 2, 3)
        //普通函数调用
        val list2 = list1.map { multiplyBy3(it) }

        //方法引用的方式
        val list3 = list1.map(::multiplyBy3)
    }

    /**
     * 函数引用支持方法重载
     */
    fun test2() {
        val list1 = listOf<String>("1", "2", "3")
        list1.map(::multiplyBy3)
    }


    fun test3() {
        val list1 = listOf<String>("1", "2", "3")
        list1.map(myReference2)
    }

    fun test4() {

        val reference1: (Int) -> Int = ::multiplyBy3
        val reference2: (String) -> Int = ::multiplyBy3

        //该方法如果位于一个类中需要加类名., 如果是包级函数就不需要加类名
        val reference3: HelloKotlin85.() -> Unit = HelloKotlin85::test4
        val reference4: String.(Int) -> Char = String::get
        //println(reference1)

    }
}
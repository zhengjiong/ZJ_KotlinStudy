package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.reflect.KFunction
import kotlin.reflect.KFunction0
import kotlin.reflect.KFunction1
import kotlin.reflect.KFunction2

/**
 * 函数 (方法) 引用
 * 支持重载
 *
 * ::multiplyBy3表示函数类型(Int) -> Int 具体的值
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

fun empty() {

}

private fun multiplyBy3(x: Int): Int {
    return x * 3
}

private fun multiplyBy3(x: String): Int {
    return x.toIntOrNull() ?: 0 * 3
}

private fun String.multiplyBy4(): Int {
    return this.toIntOrNull() ?: 0 * 3
}

fun test52() {
    val reference32 = HelloKotlin85::test5
}

class HelloKotlin85 {
    companion object {
        @JvmStatic
        fun test51() {
            val reference30: HelloKotlin85.() -> Unit = HelloKotlin85::test5
            val reference31: (HelloKotlin85) -> Unit = HelloKotlin85::test5
            val reference32 = HelloKotlin85::test5
            val reference33: KFunction1<HelloKotlin85, Unit> = HelloKotlin85::test5
            val reference5: () -> Unit = ::empty
        }
    }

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
        val list1 = listOf<String>("1", "2", "3")
        val list2 = listOf<String>("1", "2", "3")
        val list3 = listOf<String>("1", "2", "3")

        //这三种都是一样的
        val functionReference1: (String) -> Int = String::multiplyBy4
        val functionReference2: String.() -> Int = String::multiplyBy4
        val functionReference3: KFunction1<String, Int> = String::multiplyBy4
        list1.map(functionReference1)
        list2.map(functionReference2)
        list3.map(functionReference3)
    }

    fun test5() {

        val reference1: (Int) -> Int = ::multiplyBy3
        val reference2: (String) -> Int = ::multiplyBy3

        //该方法如果位于一个类中需要加类名, 如果是包级函数就不需要加类名
        val reference30: HelloKotlin85.() -> Unit = HelloKotlin85::test5
        val reference31: (HelloKotlin85) -> Unit = HelloKotlin85::test5
        val reference32 = HelloKotlin85::test5
        val reference35: KFunction1<HelloKotlin85, Unit> = HelloKotlin85::test5

        val reference33 = ::test5
        val reference34: KFunction0<Unit> = ::test5
        val reference36: () -> Unit = ::test5

        val reference5: () -> Unit = ::empty

        val reference4: String.(Int) -> Char = String::get
        val reference41:(String, Int)->Char = String::get
        //println(reference1)

    }

    fun test6() {
        val reference = String::compareTo
        val reference5: KFunction2<String, String, Int> = String::compareTo
        val reference3: (String, String) -> Int = String::compareTo
        val reference4: String.(String) -> Int = String::compareTo

        reference3.invoke("aa", "bb")
    }
}
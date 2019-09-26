package com.zj.example.kotlin.shengshiyuan.helloworld

import java.lang.System.currentTimeMillis

/**
 *
 * CreateTime: 2018/9/30  11:40
 * @author 郑炯
 */

/**
 * Nothing,代表什么都不返回, 用于标记永远不会触达的一个代码位置,在自己的代码中,可以使用Nothing来标记永远不会返回的函数!
 * Nothing?,代表什么都不返回或者返回null
 */


fun main(args: Array<String>) {
    HelloKotlin65().apply {
        test1()
        test2()
    }
}

class HelloKotlin65 {
    fun test1() {
        //throw表达式的类型是一种特殊的类型: Nothing
        val x = throw ArrayIndexOutOfBoundsException()

        //true, x是Nothing类型的
        println(x is Nothing)
    }

    fun test2() {
        //x是Nothing?类型的
        val x = null

        //true, x是Noting?类型的
        println(x is Nothing?)
    }

    /**
     * throw可以作为一个表达式, 返回类型为Noting
     */
    fun test3(): Nothing {
        return throw ArrayIndexOutOfBoundsException()
    }

    fun test4(): Nothing = throw ArrayIndexOutOfBoundsException()

    //null是Noting?类型的
    fun test5(): Nothing? {
        return null
    }


    fun test6(): Nothing? = null


    fun test7(): Nothing? {
        if (currentTimeMillis().toInt() % 2 == 0) {
            return throw ArrayIndexOutOfBoundsException()
        } else {
            return null
        }
    }

    //把if作为表达式来使用, 就可以返回值,最后一行代码就是返回值!
    fun test8(): Nothing? = if (currentTimeMillis().toInt() % 2 == 0) {
        throw ArrayIndexOutOfBoundsException()
    } else {
        null
    }

    fun test9() {
        val list1 = listOf(null)
        //true
        println(list1 is List<Nothing?>)
    }
}
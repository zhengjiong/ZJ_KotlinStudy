package com.zj.example.kotlin.shengshiyuan.helloworld

import java.lang.System.currentTimeMillis

/**
 *
 * Kotlin中Nothing类型解析.jpeg
 * nothing2.png
 *
 * Nothing是所有类型的子类
 *
 * CreateTime: 2018/9/30  11:40
 * @author 郑炯
 */

/**
 *
 *
 * Nothing 的特性:
 * 无实例：Nothing 没有实例，任何返回 Nothing 的函数实际上不会正常返回（而是抛出异常或无限循环）。
 * 所有类型的子类：Nothing 是 Kotlin 类型系统中的底层类型（Uninhabited Type），可以赋值给任何其他类型（如 String、Int 等），但反之不行。
 *
 *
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
    fun next(): Nothing = throw NoSuchElementException()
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

class NothingDemo{
    fun fail(): Nothing {
        throw RuntimeException("Something went wrong")
    }

    fun fail2() {
        throw RuntimeException("Something went wrong")
    }

    fun getStringExtra():String?{
        return null
    }

    /**
     * 如果 fail() 函数返回 Nothing，我们就不需要检查 data 是不
     * 是 null, 要么data 不为 null，要么就抛出异常；
     *
     * 如果 fail() 函数返回 Unit，就会出现编译错误（类型不匹配：将 Unit 对象
     * 赋给 String 对象），要的是 String，传入的却是 Unit，自然会出错。
     */
    fun test1(){
        val data: String = getStringExtra() ?: fail()
        println(data)
    }

    fun test2(){
        //val data:String = getStringExtra() ?: fail2()
        //println(data)
    }

}



package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 2018/9/30  11:39
 * @author 郑炯
 */

// Kotlin中是没有受检查异常(或者叫非运行时异常)checked exception的, 全都是运行时异常runtime exception(或者叫非检查异常unchecked exception)

fun main(args: Array<String>) {
    HelloKotlin63().apply {
        test1()
        test2()
    }
}

class HelloKotlin63 {
    // 异常, kotlin中的try是一个表达式
    fun test1() {
        val s = "1"

        //try表达式的返回值, 是语句的最后一行,但是不是finally
        val result: Int? = try {
            Integer.parseInt(s)
        } catch (ex: NumberFormatException) {
            null
        } finally {
            println("finally invoked")
        }
        println(result)
    }

    // throw在kotlin中是一个表达式,这样我们可以将throw作为Elvis表达式的一部分
    // throw表达式的类型是一种特殊的类型: Nothing,用于标记永远不会触达的一个代码位置
    // 看demo64,65
    fun test2() {
        val str1: String? = null
        val str2 = str1 ?: throw IllegalArgumentException("值不能为空")
        //代码不会继续往下执行,在str2那一行会直接抛出异常而终止!
        //println(str2)
    }
}
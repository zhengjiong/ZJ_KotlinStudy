package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * kotlin闭包
 * CreateTime: 18/5/29  16:15
 * @author 郑炯
 */

fun main(vararg args: String) {
    var sum = ""

    val str1 = arrayOf("hello", "world", "kotlin")

    str1.filter { it.length < 3 }.forEach {
        println(it)

        //修改外层作用域变量的值
        sum += it
    }

}

class HelloKotlin57 {

}
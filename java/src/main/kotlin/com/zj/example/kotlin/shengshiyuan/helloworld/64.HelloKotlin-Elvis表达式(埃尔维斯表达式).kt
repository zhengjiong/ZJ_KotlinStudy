package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 2018/9/30  11:40
 * @author 郑炯
 */

//?:, Elvis表达式
fun main(vararg args: String) {
    var x: Int? = null
    var y: Int? = null

    //val a = x ?: (y ?: 0)和下面等价
    var a = x ?: y ?: 0
    //输出0
    println(a)

    y = 1
    a = x ?: y ?: 0
    //输出1
    println(a)

    x = 2
    y = null
    a = x ?: y ?: 0
    //输出2
    println(a)
}

class HelloKotlin64 {

}
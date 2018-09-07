package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 2018/9/7  10:15
 * @author 郑炯
 */


fun main(args: Array<String>) {
    HelloKotlin59().apply {
        val (result, status) = myMethod1()
        println("result=$result | status=$status")
    }
}

class HelloKotlin59 {
    data class MyResult(val result: String, val status: Int)

    fun myMethod1(): MyResult {
        return MyResult("success", 1)
    }
}
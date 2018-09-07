package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * 解构声明
 * CreateTime: 2018/9/7  10:15
 * @author 郑炯
 */


fun main(args: Array<String>) {
    HelloKotlin59().apply {
        val (result, status) = myMethod1()
        println("result=$result | status=$status")

        val (result2, status2) = myMethod2()
        println("result=$result2 | status2$status2")
    }
}

class HelloKotlin59 {
    /**
     * 结构声明只能用于data class
     */
    data class MyResult(val result: String, val status: Int)

    fun myMethod1(): MyResult {
        return MyResult("success", 1)
    }

    fun myMethod2(): Pair<String, Int> {
        return Pair("success", 1)
    }
}
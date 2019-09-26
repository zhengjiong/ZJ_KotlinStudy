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


        testMap()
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

    /**
     * map解构
     */
    fun testMap() {
        val map1 = mapOf("A" to 1, "B" to 2)

        for (entry in map1) {
            println("key=${entry.key} ,value=${entry.value}")
        }

        for ((key, value) in map1) {
            println("key=$key ,value=$value")
        }

        println("--------------------------------------")

        map1.mapValues { entry -> "v-" + entry.value }.forEach { println(it) }

        println("--------------------------------------")

        map1.mapValues { (key, value) -> "v-" + value }.forEach { println(it) }

        println("--------------------------------------")

        map1.mapValues { (_, value) -> "v-" + value }.forEach { println(it) }

        println("--------------------------------------")

        /**
         * 下面两种是解构的完整写法
         */
        map1.mapValues { (key, value): Map.Entry<String, Int> -> "v-" + value }.forEach { println(it) }

        println("--------------------------------------")

        map1.mapValues { (key: String, value: Int): Map.Entry<String, Int> -> "v-" + value }.forEach { println(it) }
    }
}
package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2017/10/28 15:27
 */

fun main(vararg args: String) {
    HelloKotlin_When().test1()
    HelloKotlin_When().test2()
    HelloKotlin_When().test3()
}

class HelloKotlin_When {
    fun test1() {
        println(myPrint("hello"))
        println(myPrint("world"))
        println(myPrint("test"))
    }

    private fun myPrint(str: String) =
            when (str) {
                "hello" -> "HELLO"
                "world" -> "WORLD"
                else -> "other"
            }


    fun test2() {
        val a = 9
        val result = when (a) {
            1 -> {
                println("a = 1")
                10
            }
            2 -> {
                println("a = 2")
                20
            }
            3, 4, 5 -> {
                println("a = 3 or 4 or 5")
                30
            }
            in 6..10 -> {
                println("a in 6-10")
                9
            }
            else -> {
                println("other")
                100
            }
        }
        println("result = $result")
    }

    fun test3() {
        val a = 9
        val b = 10
        val result = when {
            a == 1 -> {
                println("a = 1")
                10
            }
            a == 2 -> {
                println("a = 2")
                20
            }
            a in 3..5 -> {
                println("a = 3 or 4 or 5")
                30
            }
            b in 6..10 -> {
                println("a in 6-10")
                9
            }
            else -> {
                println("other")
                100
            }
        }

        println("result = $result")
    }
}
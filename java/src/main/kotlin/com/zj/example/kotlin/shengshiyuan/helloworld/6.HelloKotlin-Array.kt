package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2017/10/28 13:38
 */

fun main(args: Array<String>) {
    HelloKotlin6_Array().test1()
}

class HelloKotlin6_Array {

    fun test1() {
        var array = intArrayOf(1, 2, 3)

        for (item: Int in array) {
            println(item)
        }

        println("------------------------")


        /**
        array[0] = 1
        array[1] = 2
        array[2] = 3
         */
        for (i: Int in array.indices) {
            println("array[$i] = ${array[i]}")
        }

        println("-----------------------")

        /**
        array[0] = 1
        array[1] = 2
        array[2] = 3
         */
        for ((index, value) in array.withIndex()) {
            println("array[$index] = $value")
        }
    }
}
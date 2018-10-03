package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2018/10/3 11:09
 */

fun main(vararg args: String) {
    val items = listOf(1, 2, 3)

    println(items.first())
    println(items.last())

    items.filter { it % 2 == 0 }.forEach { println(it) }

    println("------------------------")

    val myList = mutableListOf(1, 2, 3)

    //如果是空的话会抛出异常
    println(myList.requireNoNulls())

    if (myList.none { it > 10 }) {
        println("没有>10的元素")
    }

    //如果第一个元素是空就返回null,而不会抛出异常
    println(myList.firstOrNull())
    println(myList.lastOrNull())

    println("------------------------")
    val myMap = hashMapOf("A" to 1, "B" to 2)

    println(myMap["A"])

    val myMap2: Map<String, Int> = HashMap(myMap)
    println(myMap2)
}
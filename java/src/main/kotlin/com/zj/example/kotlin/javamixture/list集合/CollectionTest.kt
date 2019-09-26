package com.zj.example.kotlin.javamixture.list集合

/**
 * Created by zhengjiong
 * date: 2017/10/3 11:53
 */

fun main(args: Array<String>) {
    CollectionTest1().test1()
    CollectionTest1().test2()
    CollectionTest1().test3()
}

class CollectionTest1 {
    fun test1() {
        var list1 = ArrayList<String>()
        list1.add("hello")
        list1.add("world")

        list1.remove("world")
        list1.removeAt(0)

        list1.forEach(::println)
    }

    fun test2() {
        //这个list是一个不可变的list, 不能增加删除元素
        var list1 = listOf(1, 2, 3, 4)

        //这个map也是一个不可变的map, 不能增加删除元素
        val map = mapOf("key1" to "value1", "key2" to "value2")
    }

    /**
     * 要创建可变的集合需要使用MutableList, MutableMap
     */
    fun test3(){
        var list = mutableListOf(1, 2, 3, 4)
        list.add(7)

    }
}

object CollectionObject {
    //看CollectionJavaTest.Test1()的测试结果
    val list = listOf(1, 2, 3)
}
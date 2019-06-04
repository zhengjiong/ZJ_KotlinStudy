package com.zj.example.kotlin.singleton

/**
 * Created by zhengjiong
 * date: 2019/6/4 21:34
 */


class TestA {
    val a1 = SingletonA.Instance.instance
    //val a2:SingletonA? = SingletonA.Instance.instance2
    val b = "b"

    constructor() {
        println("-----------------TestA constructor")
        println(this.a1)//null
        //println(this.a2)
        println(this.b)
        println("-----------------TestA constructor")
    }



    fun printA() {
        println("-----------------printA-----------------")
        println(SingletonA.Instance.instance)
        //println(SingletonA.Instance.instance2)
        println(a1)//null
        //println(a2)

        println("-----------------printA-----------------")
    }
}
package com.zj.example.kotlin.singleton

/**
 * Created by zhengjiong
 * date: 2019/6/4 21:19
 */

fun main(args: Array<String>) {
    //println(SingletonA.Instance.instance.testA.b)
    println(SingletonA.Instance.instance.testA.a1)
    SingletonA.Instance.instance.testA.printA()
}

class SingletonA {
    object Instance {
        @JvmStatic
        val instance: SingletonA  = SingletonA()

        /*@JvmStatic
        val instance2: SingletonA by lazy {
            SingletonA()
        }*/
    }

    val testA: TestA = TestA()

    val name: String = "SingletonA"
}
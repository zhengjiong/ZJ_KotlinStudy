package com.zj.example.kotlin.singleton

/**
 * Created by zhengjiong
 * date: 2019/6/4 21:19
 */

/*

object Instance init
SingletonA init
-----------------TestA constructor
null
b
-----------------TestA constructor
null
-----------------printA-----------------
com.zj.example.kotlin.singleton.SingletonA@3764951d
null
-----------------printA-----------------

 */
fun main(args: Array<String>) {
    //println(SingletonA.Instance.instance.testA.b)
    println("p1-" + SingletonB.Instance.instance.testB)
    println("p2-" + SingletonB.Instance.instance.testB.singletonB)
    SingletonB.Instance.instance.testB.printA()
}

open class SingletonB {
    init {
        println("SingletonB init")
    }

    object Instance : SingletonB() {
        init {
            println("object Instance init")
        }

        @JvmStatic
        val instance: SingletonB = SingletonB()

        /*@JvmStatic
        val instance2: SingletonB by lazy {
            SingletonB()
        }*/
    }

    val testB: TestB = TestB()

    val name: String = "SingletonB"
}

class TestB {
    val singletonB = SingletonB.Instance.instance
    //val a2:SingletonB? = SingletonB.Instance.instance2
    val b = "b"

    constructor() {
        println("-----------------TestA constructor")
        println(this.singletonB)//null
        //println(this.a2)
        println(this.b)
        println("-----------------TestA constructor")
    }


    fun printA() {
        println("-----------------printA-----------------")
        println(SingletonB.Instance.instance)
        //println(SingletonB.Instance.instance2)
        println(singletonB)//null
        //println(a2)

        println("-----------------printA-----------------")
    }
}
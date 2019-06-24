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
    println("p1-" + SingletonA.Instance.instance.testA)
    println("p2-" + SingletonA.Instance.instance.testA.singletonA)
    SingletonA.Instance.instance.testA.printA()
}

class SingletonA {


    object Instance {
        init {
            println("object Instance init")
        }

        //@JvmStatic
        val instance: SingletonA = SingletonA()

        /*@JvmStatic
        val instance2: SingletonA by lazy {
            SingletonA()
        }*/
    }

    val testA: TestA = TestA()
    init {
        println("SingletonA init")
    }

    val name: String = "SingletonA"
}

class TestA {
    val singletonA = SingletonA.Instance.instance
    //val a2:SingletonA? = SingletonA.Instance.instance2
    val b = "b"

    constructor() {
        println("-----------------TestA constructor")
        println(this.singletonA)//null
        //println(this.a2)
        println(this.b)
        println("-----------------TestA constructor")
    }


    fun printA() {
        println("-----------------printA-----------------")
        println(SingletonA.Instance.instance)
        //println(SingletonA.Instance.instance2)
        println(singletonA)//null
        //println(a2)

        println("-----------------printA-----------------")
    }
}


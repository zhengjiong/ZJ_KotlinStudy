package com.zj.example.kotlin.singleton

/**
 * Created by zhengjiong
 * date: 2019/6/4 21:19
 */

/*



 */
fun main(args: Array<String>) {
    //println(SingletonB.Instance.instance.testA.b)
    println("p1-" + SingletonB.Instance.instance.testB)
    println("p2-" + SingletonB.Instance.instance.testB.singletonB)
    SingletonB.Instance.instance.testB.print1()
}

class SingletonB {
    init {
        println("SingletonB init 1")
    }

    object Instance {
        init {
            println("object Instance init 1")
        }

        //@JvmStatic
        val instance: SingletonB = SingletonB()

        /*@JvmStatic
        val instance2: SingletonB by lazy {
            SingletonB()
        }*/
        init {
            println("object Instance init 2")
        }
    }

    val testB: TestB = TestB()
    init {
        println("SingletonB init 2")
    }

    val name: String = "SingletonB"
}

class TestB {
    val singletonB = SingletonB.Instance.instance.also {
        println("TestA also $it" )//TestA also null
    }
    //val a2:SingletonB? = SingletonB.Instance.instance2
    val b = "b"

    init {
        println("TestA init1")
    }

    constructor() {
        println("-----------------TestA constructor")
        println(this.singletonB)//null
        //println(this.a2)
        println(this.b)//null
        println("-----------------TestA constructor")
    }

    init {
        println("TestA init2")
    }

    fun print1() {
        println("-----------------printA-----------------")
        println(SingletonB.Instance.instance)//不为null
        //println(SingletonB.Instance.instance2)
        println(singletonB)//null
        //println(a2)

        println("-----------------printA-----------------")
    }
}



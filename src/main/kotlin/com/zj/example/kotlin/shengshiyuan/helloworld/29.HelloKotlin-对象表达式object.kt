package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 18/3/5  13:56
 * @author 郑炯
 */

/**
 * 对象表达式: (object expression)
 * Java当中匿名内部类在很多场景下都得到了大量使用
 * Kotlin的对象表达式就是为了解决匿名内部类的一些缺陷而产生的.
 */

/**
 * 1.匿名内部类是没有名字的类
 * 2.匿名内部类一定是继承了某个父类,或是实现了某个接口(java), kotlin可以不实现接口或继承父类
 * 3.Java运行时会将该匿名内部类当做它所实现的接口或是所继承的父类来看待.
 */


/*
    对象表达式的格式:
    object [:若干个父类型,中间用逗号分隔]{

    }

    中括号中的可以省略, 省略后就是没有继承任何类和任何接口的一个内部类
 */

interface MyInterface {
    fun println(i: Int)
}

abstract class MyAbstractClass {
    abstract val age: Int
    abstract fun printMyAbstractClassInfo()
}

fun main(args: Array<String>) {
    /**
     * 对象表达式最终返回的其实是一个匿名内部类
     */
    var myObject = object : MyInterface {
        override fun println(i: Int) {
            println("i的值是$i")
        }

        //可以定义其他方法
        fun test() {
            println("test")
        }
    }

    myObject.println(100)
    myObject.test()


    println("-------------------")

    /**
     * 没有实现接口的对象表达式, 相当于是一个没有继承任何子类和实现任何接口的匿名内部类
     */
    var myObject2 = object {
        init {
            println("init")
        }

        var myProperty = "p1"

        fun myMethod() = "myMethod()"
    }

    println(myObject2.myProperty)
    println(myObject2.myMethod())


    println("-------------------")


    /**
     * 和java不同的是:
     * java的匿名内部类只能实现一个接口或者继承一个类,
     * kotlin中的对象表达式就可以实现多个接口或者1个父类+多个接口.
     */
    var myObject3 = object : MyInterface, MyAbstractClass() {
        override fun println(i: Int) {
            println("i的值是$i")
        }

        override val age: Int
            get() = 30

        override fun printMyAbstractClassInfo() {
            println("myAbstractClassInfo")
        }
    }

    myObject3.println(99)
    println(myObject3.age)
    myObject3.printMyAbstractClassInfo()
}
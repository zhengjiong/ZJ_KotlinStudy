package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 18/3/6  09:25
 * @author 郑炯
 */


/*
    对象表达式用于匿名内部类的时候只能在局部变量范围内(方法中)或是被private修饰的成员变量范围内才能被识别出真正的类型。
    如果将匿名对象当做一个public方法的返回类型或是public属性的类型,那么该方法或是属性的真正
    类型就是该匿名对象所声明的父类型,如果没有声明任何父类型,那么其类型就是Any; 在这种
    情况下,匿名对象中所声明的任何成员都是无法访问的。
 */

class MyClass {
    interface MyInterface {
        fun onDo()
    }

    /**
     * 这里去掉private后, 该对象将会作为Any类型, 里面的output将不能访问
     */
    private var myObject1 = object {
        fun output() {
            println("output invoke1")
        }
    }

    /**
     * private去掉后该方法返回的类型将变成Any, 里面的output将不能访问
     */
    private fun getMyObject() = object {
        fun output() {
            println("output invoke2")
        }
    }

    /**
     * 这里private方法如果去掉, myObject2将会作为MyInterface, 里面的myFun将不能访问,onDo可以访问.
     */
    private var myObject2 = object : MyInterface {
        override fun onDo() {
            println("onDo")
        }

        //去掉private后, myFun将不能访问
        fun myFun() {
            println("myFun")
        }
    }

    fun test1() {
        //输出: class com.zj.example.kotlin.shengshiyuan.helloworld.MyClass$myObject$1
        println(myObject1.javaClass)
        //输出: class com.zj.example.kotlin.shengshiyuan.helloworld.MyClass$myObject$1
        println(myObject1::class.java)
        //上面两种写法作用一样

        myObject1.output()
    }

    fun test2() {
        getMyObject().output()
    }

    fun test3() {
        myObject2.onDo()
        myObject2.myFun()
    }
}

fun main(args: Array<String>) {
    var myClass = MyClass()
    myClass.test1()
    myClass.test2()
    myClass.test3()
}
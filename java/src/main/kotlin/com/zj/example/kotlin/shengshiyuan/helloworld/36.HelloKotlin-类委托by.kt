package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 18/3/8  09:47
 * @author 郑炯
 */


/*
    委托(delegation):
    1.类委托(接口委托)
    2.属性委托

    类委托的原理:
    by关键字后面的对象实际上会被存储在类的内部,编译器则会将父接口中的所有方法实现出来,(可以反编译查看)
    并且将实现转移给委托对象来进行.
 */


class User
//接口委托主要用于对类的扩展, 可以添加其他功能
class UserList(val users:List<User>) : List<User> by users {
    fun isNothing():Boolean{
        return users.isEmpty()
    }

    fun printSize(){
        println("人数为:${users.size}")
    }
}

class HelloKotlin_委托by {
    interface MyInterface {
        fun myFun()
    }

    class MyInterfaceImpl(val str: String) : MyInterface {
        override fun myFun() {
            println("myFun")
        }

    }

    //类委托
    class MyClass(myInterface: MyInterface) : MyInterface by myInterface {

    }

    //也可以直接实现方法
    class MyClass2(myInterface: MyInterface) : MyInterface by myInterface {
        override fun myFun() {
            println("myClass2 myFun")
        }
    }
}

fun main(args: Array<String>) {
    val myInterfaceImpl = HelloKotlin_委托by.MyInterfaceImpl("abc")
    //输出:myFun
    HelloKotlin_委托by.MyClass(myInterfaceImpl).myFun()

    //输出:myClass2 myFun
    HelloKotlin_委托by.MyClass2(myInterfaceImpl).myFun()
}
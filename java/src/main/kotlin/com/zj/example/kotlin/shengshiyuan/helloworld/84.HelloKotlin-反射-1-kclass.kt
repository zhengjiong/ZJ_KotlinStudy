package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 2019/5/18  09:28
 * @author 郑炯
 */

fun main(args: Array<String>) {
    val demo = HelloKotlin84()
    demo.test1()
    demo.test2()
}

class HelloKotlin84 {
    fun test1() {
        //kotlin中的class对象
        val kClass = String::class

        //获得java的class对象
        val javaClass = String::class.java

        //输出:class kotlin.String
        println(kClass)

        //输出:class java.lang.String
        println(javaClass)

        //输出:class kotlin.String
        println("abc"::class)
    }


    open class Parent
    class Son : Parent()
    class Daughter : Parent()


    fun test2() {
        val son: Parent = Son()
        val daughter: Parent = Daughter()

        //kclass
        //输出:class com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin84$Son
        println(son::class)

        //输出:class com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin84$Son
        println(Son::class)
        //java class
        //输出:class com.zj.example.kotlin.shengshiyuan.helloworld.HelloKotlin84$Son
        println(son::class.java)

    }
}
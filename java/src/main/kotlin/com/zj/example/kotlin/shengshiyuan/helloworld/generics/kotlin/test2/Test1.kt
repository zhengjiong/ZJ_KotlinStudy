package com.zj.example.kotlin.shengshiyuan.helloworld.generics.kotlin.test2

/**
 *
 * CreateTime: 18/1/22  15:04
 * @author 郑炯
 */

fun main(args: Array<String>) {
    val t = Test()
    t.test1()
}

class Test {
    fun test1(){
        var p1 = Plate1<Fruit>(Apple())
        p1.get()
        //p1.set()
    }
}
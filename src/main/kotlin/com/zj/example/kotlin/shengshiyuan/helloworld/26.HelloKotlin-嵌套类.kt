package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 18/3/5  13:02
 * @author 郑炯
 */

//嵌套类(Nested Class), 相当于java中的static class

class OuterClass1 {
    private val str: String = "outerClass1"

    class NestedClass1 {
        fun nestedFun() {
            //嵌套类不能访问外部类的其他成员.
            //println(str)
            println("nestedFun")
        }
    }
}

fun main(args: Array<String>) {
    println(OuterClass1.NestedClass1().nestedFun())
}
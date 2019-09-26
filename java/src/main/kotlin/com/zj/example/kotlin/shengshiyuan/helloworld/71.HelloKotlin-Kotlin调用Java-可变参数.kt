package com.zj.example.kotlin.shengshiyuan.helloworld

import com.zj.example.kotlin.shengshiyuan.helloworld.java.javaclass.MyVarargs

/**
 * Created by zhengjiong
 * date: 2018/10/6 17:05
 */

fun main(vararg args: String) {
    HelloKotlin71().apply {
        test1()
    }
}

class HelloKotlin71 {
    fun test1() {
        val myVarargs = MyVarargs()
        val strArr1: Array<String> = arrayOf("a", "b", "c")

        /**
         * 这里会把Java中的可变参数识别为Kotlin中的vararg args:String!类型(可变参数),
         * 如果要传递数组的话需要加*(spread operator),分散运算符
         */
        myVarargs.test1(*strArr1)
    }
}
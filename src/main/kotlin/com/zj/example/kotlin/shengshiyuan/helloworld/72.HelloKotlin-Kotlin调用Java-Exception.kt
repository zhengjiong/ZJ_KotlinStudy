package com.zj.example.kotlin.shengshiyuan.helloworld

import com.zj.example.kotlin.shengshiyuan.helloworld.java.exception.MyException

/**
 * Created by zhengjiong
 * date: 2018/10/6 17:24
 */

fun main(vararg args: String) {
    HelloKotlin72().apply {
        test1()
    }
}

class HelloKotlin72 {
    fun test1() {
        val ex1 = MyException()
        /**
         * Kotlin可以不用捕获Java的Checked Exception, 这里不需要try-catch.
         */
        ex1.test1()
    }
}
package com.zj.example.kotlin.shengshiyuan.helloworld

import com.zj.example.kotlin.shengshiyuan.helloworld.java.exception.MyException

/**
 * Java分为checked Exception(非运行时异常)和unchecked Exception(运行时异常[runtime exception]),
 * 在kotlin中是不存在非运行时异常(checked exception)的, 只有runtime Exception运行时异常,所以编译器不会强制
 * 要求你捕获任何异常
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
package com.zj.example.kotlin.shengshiyuan.helloworld

import java.io.FileNotFoundException

/**
 * java调用kotlin-异常处理, 具体java调用看 HelloKotlinJava83.java
 *
 * CreateTime: 2019/5/16  16:53
 * @author 郑炯
 */


class HelloKotlin83 {

    fun test1() {
        println("test1")
        throw FileNotFoundException()
    }

    @Throws(FileNotFoundException::class)
    fun test2() {
        println("test2")
        throw FileNotFoundException()
    }
}
package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * JvmOverloads
 * Created by zhengjiong
 * date: 2019/5/15 22:31t
 */

/**
 * 使用@JvmOverloads后, 会生成若干个重载方法, 以方便java调用.
 * 具体调用看HelloKotlinJava82.java
 */
class HelloKotlin82 @JvmOverloads constructor(x: Int, y: String = "y") {
    @JvmOverloads
    fun test1(x: Int, y: Int = 2) {

    }
}
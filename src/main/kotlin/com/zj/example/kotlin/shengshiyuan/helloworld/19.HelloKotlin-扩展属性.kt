package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2017/12/17 21:29
 */

fun main(args: Array<String>) {
    val o = HelloKotlin_19()

    println(o.name)
}

//给HelloKotlin_19扩展了一个name属性
val HelloKotlin_19.name: String
    get() {
        return this::class.java.simpleName
    }

class HelloKotlin_19 {

}
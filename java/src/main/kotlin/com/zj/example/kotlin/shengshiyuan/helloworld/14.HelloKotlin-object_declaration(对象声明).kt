package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2017/11/26 19:55
 */

/**
 * 2018年03月08日13:19:20: object有更多的用法, 看35
 *
 * object有两种用法:
 * 1.object declaration,对象声明,直接声明一个对象
 * 2.对象表达式, 例如object:OnClickListener{}
 */

fun main(args: Array<String>) {
    HelloKotlin14.MyObject.method()
}

class HelloKotlin14 {

    //对象声明
    //声明了一个MyObject对象, 该对象是单例的
    object MyObject {
        fun method() {
            println("method")
        }
    }


}




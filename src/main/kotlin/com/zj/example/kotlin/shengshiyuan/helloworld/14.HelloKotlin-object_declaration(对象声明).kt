package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2017/11/26 19:55
 */

/**
 * object declaration,对象声明,直接声明一个对象
 */

fun main(args: Array<String>) {
    HelloKotlin14.MyObject.method()
}

class HelloKotlin14 {


    //声明了一个MyObject对象
    object MyObject {
        fun method() {
            println("method")
        }
    }


}




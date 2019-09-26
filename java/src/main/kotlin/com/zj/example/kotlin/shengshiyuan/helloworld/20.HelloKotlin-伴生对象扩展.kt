package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2017/12/17 21:41
 */

fun main(args: Array<String>) {
    HelloKotlin_20.MyStatic.test()
}

//给伴生对象扩展一个test方法
fun HelloKotlin_20.MyStatic.test(){
    println("MyStatic test")
}

class HelloKotlin_20 {
    companion object MyStatic{

    }
}
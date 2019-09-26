package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2019/6/20 22:23
 */

fun main(args: Array<String>) {
    val kClass = HelloKotlin92::class
    val type1 = kClass.typeParameters[0]
    val type2 = kClass.typeParameters[1]
    //K
    println(type1)
    //V
    println(type2)
}
class HelloKotlin92<K, V> {
    var k: K? = null
    var v: V? = null
}
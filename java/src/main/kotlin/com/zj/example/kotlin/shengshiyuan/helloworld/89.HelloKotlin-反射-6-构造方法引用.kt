package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.reflect.KFunction1

/**
 * 构造方法引用
 * 要求有两点
 * 1.函数对象的参数要与构造方法的参数保持一致(体现在参数个数与参数类型上)
 * 2.函数对象的返回结果要与构造方法所在类的类型保持一致
 *
 * CreateTime: 2019/6/19  14:28
 * @author 郑炯
 */

fun myMethod1(args: (x: Int) -> HelloKotlin89) {
    val obj = args(1)
    println(obj.x)
}

fun main(args: Array<String>) {
    /**
     * 获取HelloKotlin89的构造方法引用,
     * 这种方式只有类仅仅只拥有一个构造方法的时候才可以使用,
     * 如果多个是能使用93.HelloKotlin的办法.
     */
    val a1: KFunction1<Int, HelloKotlin89> = ::HelloKotlin89
    val a2: (Int) -> HelloKotlin89 = ::HelloKotlin89



    myMethod1(a1)
}

class HelloKotlin89(val x: Int) {

}
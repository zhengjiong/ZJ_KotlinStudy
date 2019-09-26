package com.zj.example.kotlin.basicsknowledge

/**
 * Created by zhengjiong
 * date: 2017/9/11 21:33
 */


fun main(args: Array<String>) {
    println(anonyFun1)//Function0<kotlin.Unit>
    println(anonyFun2)//Function0<kotlin.Unit>
    println(anonyFun3)//Function0<kotlin.Unit>
}

/**
 * 匿名函数(完整写法)
 */
var anonyFun1 = fun(): Unit {

}

/**
 * 匿名函数(没有返回值的情况可以省略掉返回值)
 */
var anonyFun2 = fun() {

}

/**
 * 匿名函数(lambda表达式写法)
 * () -> Unit
 */
var anonyFun3 = {

}

/**
 * 匿名函数(lambda表达式写法)
 * (x:Int) -> Int
 */
var anonyFun4 = { x: Int ->
    x + 5
}
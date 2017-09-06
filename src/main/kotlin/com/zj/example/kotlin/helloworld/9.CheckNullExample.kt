package com.zj.example.kotlin.helloworld

/**
 *
 * CreateTime: 17/9/6  14:52
 * @author 郑炯
 */


fun main(args: Array<String>?){
    var arraysA: Array<Any>? = null
    var arraysB: Array<Any>? = arrayOf(1, 2, 3)

    //输出null
    println(arraysA?.size)
    //当arraysA为空会输出null, 不为空直接输出arraysA
    println(arraysA?: "null")


    checkNull(null)
    checkNull2(null)
}

fun checkNull(args: String?) {
    println("--start--")
    args?.let {
        println("这一行代码将会再args不为null的时候才执行")
    }

    println("--end--")
}


fun checkNull2(args: String?) {
    if (args == null) {
        println("$args == null")
    } else {
        println("$args != null")
    }

}

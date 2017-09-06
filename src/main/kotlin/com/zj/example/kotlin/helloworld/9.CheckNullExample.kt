package com.zj.example.kotlin.helloworld

/**
 *
 * CreateTime: 17/9/6  14:52
 * @author 郑炯
 */


fun main(args: Array<String>?){
    var arraysA: Array<Any>? = null

    //输出null
    println(arraysA?.size)


    checkNull(null)
    checkNull2(null)
}

fun checkNull(args: String?) {
    println("--start--")
    args?.let {
        println("这一行代码将会再args不会null得时候才执行")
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

package com.zj.example.kotlin.shengshiyuan.helloworld.lambda

/**
 * Created by zhengjiong
 * date: 2018/8/28 22:22
 */


fun main(vararg: String) {
    val html = fun(init: Html.() -> Unit): Html {
        val html = Html()       // 创建接收者对象
        html.init()             // 将该接收者对象传给该 lambda
        return html
    }

    val variable = html {
        body()   // 调用该接收者对象的一个方法
    }
}

class Html {
    fun body() {

    }
}


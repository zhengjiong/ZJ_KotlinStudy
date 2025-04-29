package com.zj.example.kotlin.shengshiyuan.helloworld.lambda

/**
 * Created by zhengjiong
 * date: 2018/8/28 22:22
 */


fun main(vararg args: String) {
    /**
     * 和7.Lambda不一样的是, 这里是函数的参数是一个Html.()->Unit
     */
    val html = fun(init: Html.() -> Unit): Html {
        val html = Html()       // 创建接收者对象
        html.init()             // 将该接收者对象传给该 lambda
        init.invoke(html)
        return html
    }
    val html2 = Html()
    //报错, 这里找不到init方法, 只能在上面的函数体中使用init方法
    //html2.init()
    val variable = html {
        body()   // 调用该接收者对象的一个方法
    }
}

class Html {
    fun body() {

    }
}


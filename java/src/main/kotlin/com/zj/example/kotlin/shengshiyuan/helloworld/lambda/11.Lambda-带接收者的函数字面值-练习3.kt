package com.zj.example.kotlin.shengshiyuan.helloworld.lambda

/**
 *
 * CreateTime: 2018/9/4  09:15
 * @author 郑炯
 */

fun main(vararg args: String) {

    test1()
    test2()
}

private fun test1() {
    val html2 = fun(init: () -> Unit): Html2 {
        init()
        return Html2()
    }
    html2 {
        //报错,这里不能执行body方法, 因为不在html2的作用域中
        //body()
    }
}

private fun test2() {
    val html3 = fun(init: Html2.() -> Unit): Html2 {
        //报错,这里直接执行init方法会报错, 因为init方法是扩展出来的, 必须使用Html2对象执行该方法
        //init()
        val html2 = Html2()
        init(html2)
        html2.init()
        return html2
    }
    html3 {
        body()
    }
}

class Html2 {
    fun body() {

    }
}
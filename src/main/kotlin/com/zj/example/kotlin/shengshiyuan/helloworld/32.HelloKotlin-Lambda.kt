package com.zj.example.kotlin.shengshiyuan.helloworld

import java.awt.event.ActionEvent
import java.awt.event.ActionListener

/**
 *
 * CreateTime: 18/3/7  10:04
 * @author 郑炯
 */


class HelloKotlinLambda {


}

fun main(args: Array<String>) {
    /**
     * 对象表达式的写法
     */
    val listener1 = object : ActionListener {
        override fun actionPerformed(e: ActionEvent?) {
            println("actionPerformed")
        }
    }

    /**
     * lambda表达式的写法
     */
    val listener2 = ActionListener {
        println("actionPerformed")
    }

    println(listener1.javaClass)
    println(listener1.javaClass.superclass)

    //这种写法和上面的javaClass是一样的
    println(listener1::class.java)
    println(listener1::class.java.superclass)
}
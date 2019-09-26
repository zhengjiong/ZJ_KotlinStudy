package com.zj.example.kotlin.volatilestudy

/**
 *
 * CreateTime: 18/5/14  16:46
 * @author 郑炯
 */

fun main(vararg args: String) {
    val test1 = Test1()
    for (i in 0 until 10) {
        object : Thread() {
            override fun run() {
                for (j in 0 until 1000) {
                    test1.increase()
                }
                println("${Thread.currentThread().name} ->finish")
            }
        }.start()
    }

    while (Thread.activeCount() > 2) {//保证前面的线程都执行完
        println("Thread.activeCount()${Thread.activeCount()}")
        Thread.yield()
    }
    println(test1.inc)

}

class Test1 {
    @Volatile
    var inc: Int = 0

    @Synchronized
    fun increase() {
        inc++
    }
}
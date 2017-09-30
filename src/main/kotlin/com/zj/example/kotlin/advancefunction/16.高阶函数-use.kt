package com.zj.example.kotlin.advancefunction

import java.io.BufferedReader
import java.io.FileReader

/**
 * use用于Closeable对象, 可以在使用完后自动关闭
 *
 * Created by zhengjiong
 * date: 2017/9/30 11:30
 */

fun main(vararg args: String) {
    //UseExample().test1()
    UseExample().test2()
}

class UseExample {
    /**
     * use用于Closeable对象, 可以在使用完后自动关闭,遇到异常也可以自动关闭
     */
    fun test1() {
        BufferedReader(FileReader("LICENSE")).use { bufferedReader: BufferedReader ->

            while (true) {

                /**
                 * message不为空打印出来, 为空跳出循环
                 */
                /*val message = bufferedReader.readLine()
                println(message?.toString())
                message?.let {
                    println(message)
                } ?: break*/

                /**
                 * 上面那样写太复杂,可以这样写
                 */
                var line = bufferedReader.readLine() ?: break
                println(line)
            }
        }
    }

    fun test2() {
        BufferedReader(FileReader("LICENSE")).use {
            //只有一个参数的时候参数名为it可以不用写
            while (true) {
                /**
                 * 这里必须加it, 因为还有一个宝鸡函数也叫readLine
                 */
                var line = it.readLine() ?: break
                println(line)
            }
        }
    }
}
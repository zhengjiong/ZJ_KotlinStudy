package com.zj.example.kotlin.javamixture

import java.util.concurrent.Executors

/**
 * SAM转换: Single Abstract Method
 * SAM转换的条件:
 * 1.Java的接口, 单一接口方法
 * 2.Kotlin中的接口暂时不支持(只能使用类型别名的方式)
 *
 * 注意转换后实例的变黄
 *
 * Created by zhengjiong
 * date: 2017/10/2 9:16
 */

fun main(args: Array<String>) {
    SAMConversion().test1()
    SAMConversion().test2()
    SAMConversion().test3()
    SAMConversion().test4()

}

class SAMConversion{
    fun test1() {
        val samInJava = SAMInJava()

        /*samInJava.addTask(object : Runnable {
            override fun run() {
                println("run")
            }
        })*/

        /**
         * 如果参数是接口, 接口又只有一个方法, 可以使用lambda表达式(sam转换的方式)
         */
        samInJava.addTask {
            println("run")
        }
    }

    fun test2(){
        println("-----------------test2----------------------")
        val samInJava = SAMInJava()

        /**
         * 这里只是一个匿名函数, 打印一句println, 并不是Runnable的实现类
         */
        val pdfPrinter = {
            println("println")
        }

        /**
         * 输出:
         * add Task ,com.zj.example.kotlin.javamixture.SAMConversionKt$sam$Runnable$eb09479c@1716361 ,size = 1
         * add Task ,com.zj.example.kotlin.javamixture.SAMConversionKt$sam$Runnable$eb09479c@1f3c5b5 ,size = 2
         * 注意:
         * 看输出可以发现, 每次添加的runnable实例都不一样, 因为pdfPrinter本身并不是一个实现了runnable接口的函数,
         * 他只是一个Function, 在编译的时候用他来生成了一个runnable接口的实例, 每使用一次生成一次,所以实例并不一样,
         * 所以下面removeTask删除不掉.
         */
        samInJava.addTask(pdfPrinter)
        samInJava.addTask(pdfPrinter)

        samInJava.removeTask(pdfPrinter)
        samInJava.removeTask(pdfPrinter)
    }

    fun test3(){
        val samInKotlin = SAMInKotlin()

        /**
         *  这个时候写.addTask没有发现可以使用lambda表达式的方法, 原因就是
         *  sam转换目前只支持java, 不支持kotlin, 如果要使用看test4
         */
        //samInKotlin.addTask()
    }

    fun test4(){
        val samInKotlin = SAMInKotlin()
        samInKotlin.addTask {  }
    }
}

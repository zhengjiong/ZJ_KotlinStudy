package com.zj.example.kotlin.javamixture.io

import java.io.BufferedReader
import java.io.File
import java.io.FileReader

/**
 * Created by zhengjiong
 * date: 2017/10/4 11:55
 */

fun main(args: Array<String>) {
    KotlinIO().test1()
    KotlinIO().test2()
    KotlinIO().test3()
}

class KotlinIO {
    /**
     * java直译的方式
     */
    fun test1() {
        var reader = BufferedReader(FileReader("build.gradle"))
        var line: String

        /**
         * 不能像java那样把line = reader.readline写到while()括号中,
         * 因为line = reader.readLine(),是一个赋值语句, 不能把line的值作为返回值
         */
        while (true) {
            /**
             * Exception in thread "main" java.lang.IllegalStateException: reader.readLine() must not be null
             * at com.zj.example.kotlin.javamixture.io.KotlinIO.test1(KotlinIO.kt:30)
             * 这里需要加空判断
             */
            line = reader.readLine() ?: break
            println(line)
        }
        reader.close()
    }

    /**
     * kotlin的方式,
     * use可以帮我们自动关闭bufferdreader
     */
    fun test2() {
        BufferedReader(FileReader("build.gradle")).use {
            while (true) {
                var line = it.readLine() ?: break
                println(line)
            }
        }
    }

    /**
     * kotlin方式(读取小文件)
     */
    fun test3() {
        /**
         * readLines返回一个List<String>结合
         */
        File("build.gradle").readLines().forEach(::println)
    }


}
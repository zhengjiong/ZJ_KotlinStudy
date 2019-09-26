package com.zj.example.kotlin.advancefunction

import java.io.BufferedReader
import java.io.FileReader

/**
 * with也可以实现apply的效果
 *
 * Created by zhengjiong
 * date: 2017/9/30 9:56
 */

fun main(vararg args: String) {
    var e = WithExample()
    e.test1()
    e.test2()
}

class WithExample{
    /**
     * with也可以达到apply的效果
     */
    fun test1(){
        with(findPerson()){
            println(this.name)
            println(name)
        }
    }


    fun test2(){
        var file = BufferedReader(FileReader("settings.gradle"))

        /**
         * with中的表达式是在file的作用域中可以不用写this
         */
        with(file){
            while (true) {
                //在BufferedReader的作用域中可以直接写readLine()
                var line = readLine()?:break
                println(line)
            }
            /**
             * 这里相当于是调用的BufferedReader的close方法, 在
             */
            //this.close()
            close()
        }
    }

    fun findPerson():Person{
        return Person("张三", 27)
    }

    data class Person(val name: String, val age: Int)
}
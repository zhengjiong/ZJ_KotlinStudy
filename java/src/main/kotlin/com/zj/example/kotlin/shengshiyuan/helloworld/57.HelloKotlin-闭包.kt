package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Kotlin闭包概念与特性.jpeg
 * 
 * kotlin闭包
 *
 * 所谓闭包，即是函数中包含函数，这里的函数我们可以包含(Lambda表达式，匿名函数，局部函数，对象表达式)。
 *
 * CreateTime: 18/5/29  16:15
 * @author 郑炯
 */

fun main(vararg args: String) {
    HelloKotlin57().apply {
        //test1()
        //test2()
        test3()
    }


}


class HelloKotlin57 {
    /**
     * 函数中包含函数
     * 闭包第1种表现形式:
     * 1.引用外部变量，并改变外部变量的值
     */
    fun test0() {
        var a = 1
        fun innerFun() {
            a++
        }
        innerFun()
        println(a)
    }

    /**
     * 闭包第1种表现形式:
     * 1.引用外部变量，并改变外部变量的值
     */
    fun test1() {
        var sum = ""

        val str1 = arrayOf("hello", "world", "kotlin")

        str1.filter { it.length < 3 }.forEach {
            println(it)

            //修改外层作用域变量的值
            sum += it
        }
    }


    /**
     * 闭包第2种表现形式:
     * 2.携带状态
     * 例：让函数返回一个函数，并携带状态值
     */
    fun test2() {
        fun test(b: Int): () -> Int {
            var a = 3
            return fun(): Int {
                a++
                return a + b
            }
        }

        val t = test(3)

        /**
         * 这样只会输出3个7
         * 7
         * 7
         * 7
         */
        /*println(test(3).invoke())
        println(test(3).invoke())
        println(test(3).invoke())*/

        //输出:7
        println(t())
        //输出:8
        println(t())
        //输出:9
        println(t())

        //输出:Function0<java.lang.Integer>
        println(t)
    }

    /**
     * test2()的lambda表达式写法
     */
    fun test3() {
        fun test(b: Int): () -> Int {
            var a = 3
            val g: () -> Int = {
                a++
                a + b
            }
            return g
        }

        val t = test(3)
        /**
         * 输出:
         * 7
         * 8
         * 9
         */
        println(t())
        println(t())
        println(t())
    }

}
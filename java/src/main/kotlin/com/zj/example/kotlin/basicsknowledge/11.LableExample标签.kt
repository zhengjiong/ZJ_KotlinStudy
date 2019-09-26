package com.zj.example.kotlin.basicsknowledge

/**
 *
 * CreateTime: 17/9/12  15:36
 * @author 郑炯
 */

fun main(args: Array<String>) {
    var example = LableExample标签()
    //example.test1()
    //example.test2()
    //example.test2_5()
    example.test3()
    //example.test4()
    //example.test5()
}


class LableExample标签 {

    /**
     * 输出:
     * str -> a
     */
    fun test1() {
        var arrayStr: Array<String> = arrayOf("a", "b", "c")

        for (str in arrayStr) {
            if (str == "b") {
                return;
            }
            println("str -> " + str)
        }

        println("end")
    }

    /**
     * 跳转到标签后面的表达式break@zj
     * 可以直接跳出外层的for循环
     * 输出:
     * end
     */
    fun test2() {
        var arrayStr = arrayOf("a", "b", "c")
        var intArray = 0..3
        zj@ for (str in arrayStr) {
            for (x in intArray) {
                if (0 == 0) {
                    //break 是跳转标签后面的表达式
                    break@zj
                }
            }

            println("str -> " + str)
        }

        println("end")
    }

    /**
     * 输出:
     * 0
     */
    fun test2_5() {
        (0..2).forEach {
            if (it == 1) {
                return
            }
            println(it)
        }
        println("end")
    }

    /**
     * 不能达到break的效果, 相当于是continue
     * 输出:
     * 0
     * 2
     * end
     */
    fun test3() {


        //用一个匿名函数替代 lambda 表达式。 匿名函数内部的 return 语句将从该匿名函数自身返回
        (0..2).forEach(fun(x: Int) {
            if (x == 1) return
            println(x)
        })
        println("-------------")

        (0..2).forEach zj2@ {
            if (it == 1) {
                return@zj2
            }
            println(it)
        }
        println("end")
    }

    /**
     * 解决forEach不能break的问题
     * 输出:
     * 0
     * end
     */
    fun test4() {
        run zj@ {
            (0..2).forEach {
                if (it == 1) {
                    return@zj
                }
                println(it)
            }
        }
        println("end")
    }

    /**
     * 解决forEach不能break的问题
     * 输出:
     * a
     * end
     */
    fun test5() {
        var arrayStr = arrayOf("a", "b", "c")
        run zj@ {
            arrayStr.forEach {
                if ("b" == it) return@zj
                println(it)
            }
        }

        println("end")
    }
}
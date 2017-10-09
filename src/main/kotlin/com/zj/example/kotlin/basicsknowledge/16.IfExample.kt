package com.zj.example.kotlin.basicsknowledge

/**
 *
 * CreateTime: 17/9/13  13:47
 * @author 郑炯
 */

fun main(args: Array<String>) {
    var o = IfExample()

    o.test2()
    o.test3()
}

class IfExample {

    /**
     * 传统用法
     */
    fun test1() {
        var max = 100
        var a = 1
        var b = 2
        if (a < b) {
            max = b
        }

        if (a > b) {
            max = a
        } else {
            max = b
        }
    }

    /**
     * 把if作为表达式
     */
    fun test2() {
        var a = 1
        var b = 2

        //if表达式，分支最后一行是返回的值
        var max = if (a > b) a else b

        println(max)//2

        /**
         * 不能这样写, 这样写变成匿名函数了, 匿名函数的返回值当a>b的时候只字符串,否则则是int
         */
        var max2 = {
            //if (a > b) a else b
            if (a > b) {
                "a"
            } else {
                b
            }
        }

        /**
         * 输出:
         * Function0<java.lang.Integer>
         * 因为是匿名函数,所以会输出函数的类型
         *
         */
        println(max2)
        println(max2())//输出:2
    }

    /**
     * if表达式，分支最后一行是返回的值
     *
     * 如果使用If作为表达式而不是声明(例如，返回其值或将其赋值给一个变量)，表达式必须带有 else 分支。
     *
     * 输出:
     * a < b
     * test3 max=2
     */
    fun test3() {
        var a = 1
        var b = 2

        var max = if (a > b) {
            println("a > b")
            a
        } else {
            println("a < b")
            b
        }

        println("test3 max=" + max)
    }
}
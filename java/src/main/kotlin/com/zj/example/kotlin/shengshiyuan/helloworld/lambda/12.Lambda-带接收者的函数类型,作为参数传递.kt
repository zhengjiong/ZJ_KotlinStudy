package com.zj.example.kotlin.shengshiyuan.helloworld.lambda

/**
 *
 * CreateTime: 2018/9/7  09:02
 * @author 郑炯
 */


fun main(args: Array<String>) {
    LambdaExample12().apply {
        test1()
        test2()
    }
}

class LambdaExample12 {
    /**
     * 从下面可以看出:
     * String.(Int)->Boolean,其实等价于(String,Int)->Boolean,
     */
    fun test1() {
        val myEquals: String.(Int) -> Boolean = { this.toIntOrNull() == it }

        println("123".myEquals(123))

        println(myEquals.invoke("123", 123))
    }


    /**
     * 带有接受者类型的函数的非字面值可以作为参数进行传递,前提是所需要接收函数的地方应该有一个接收者类型的参数,反之亦然.
     */
    fun test2() {
        //用匿名函数实现
        val myEquals = fun String.(x: Int): Boolean {
            return this.toIntOrNull() == x
        }
        //lambda表达式实现
        val myEquals2: String.(Int) -> Boolean = { this.toIntOrNull() == it }

        println("-----------------------------------分隔线-----------------------------------------")

        //内部函数实现(闭包)
        fun myTest(op: (String, Int) -> Boolean, x: String, y: Int, z: Boolean): Boolean {
            return op(x, y) == z
        }
        //lambda表达式实现
        val myTest2: (op1: (String, Int) -> Boolean, x: String, y: Int, z: Boolean) -> Boolean = { op, x, y, z ->
            op(x, y) == z
        }
        //匿名函数实现
        val myTest3 = fun(op: (String, Int) -> Boolean, x: String, y: Int, z: Boolean): Boolean {
            return op(x, y) == z
        }

        println("-----------------------------------分隔线-----------------------------------------")

        println(myTest(myEquals, "1", 1, true))
        println(myTest(myEquals2, "1", 1, true))

        println(myTest2(myEquals, "1", 1, true))
        println(myTest2(myEquals2, "1", 1, true))

        println(myTest3(myEquals, "1", 1, true))
        println(myTest3(myEquals2, "1", 1, true))
    }
}
package com.zj.example.kotlin.basicsknowledge

/**
 *
 * CreateTime: 17/9/12  09:10
 * @author 郑炯
 */

fun main(args: Array<String>) {
    var example = FunctionExample函数()
    //example.sum1(1, 2)
    //example.sum2(1, 2)
    //example.testReturn()
    example.testReturn2()
}

class FunctionExample函数 {

    fun sum1(arg1: Int, arg2: Int): Int {
        return arg1 + arg2
    }

    fun sum2(arg1: Int, arg2: Int) = arg1 + arg2

    fun sayHi1(name: String) {
        println("Hi $name")
    }

    /**
     * 函数的返回值相当于后面表达式的值, 后面表达式的值是Unit, 所以函数的返回值
     * 也是Unit, 也就是没有返回值
     */
    fun sayHi2(name: String) = println("Hi $name")

    /**
     * 匿名函数
     */
    var sayHi3 = fun(name: String) {
        println("Hi $name")
    }

    /**
     * 匿名函数,如果没有参数和返回值可以省略掉fun()
     */
    var sayHi4 = {
        println("Hi zhengjiong")
    }

    /**
     * sayHi4用lambda表达式来写
     */
    var sayHi41 = {->
        println("Hi zhengjiong")
    }

    /**
     * 匿名函数(lambda表达式写法), 最后一个参数如果是lambda表达式
     * 可以去掉()
     */
    var sayHi5 = { name: String ->
        println("Hi $name")
    }

    var sayHi6 = println("Hi zhengjiong")



    /**
     * 输出结果:
     * it is a
     */
    fun testReturn() {
        var arrayOfStr = arrayOf("a", "b", "c")


        arrayOfStr.forEach {
            /**
             * 这里会返回整个testReturn方法, 导致
             * 后面的end不会执行
             */
            if (it == "b") {
                return
            }
            println("it is $it")
        }

        println("end")
    }

    /**
     * 不使用lambda表达式
     * 输出结果:
     * it is a
     * it is c
     * end
     */
    fun testReturn2() {
        var arrayofStr = arrayOf("a", "b", "c")

        arrayofStr.forEach(fun(element: String) {
            if (element == "b") {
                return//这里return相当于只return里面这个fun函数, 循环还可以继续执行下去相当于是break
            }
            println("it is $element")
        })
        println("end")
    }
}
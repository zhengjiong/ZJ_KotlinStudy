package com.zj.example.kotlin.basicsknowledge

/**
 *
 * CreateTime: 17/9/14  08:58
 * @author 郑炯
 */

fun main(vararg: String) {
    var e = FunctionExample()

    /**
     * 以具名参数(命名参数)的形式来调用函数
     */
    e.test1(x = 1, y = 2)

    var a = "a"
    e.test2(a, 1, 2, 3)


    /**
     * 变长参数如果不是最后一个参数, 编译器会识别不出来后面的参数, 所以需要使用具名参数的形式来调用,
     * 不然编译器会报错
     */
    e.test3(1, 2, 3, str = a)


    e.test4(1.0, 1, 2, 3, str = a)

    var intArray = intArrayOf(1, 2, 3)

    /**
     * 如果想要直接传递数组, 要在数组前加*.
     * 使用*(Spread Operator)来传递数组, 目前只支持数组, 不支持集合
     */
    e.test4(1.0, *intArray, str =  a)


    /**
     * d设置了一个默认值, 调用这个方法的时候如果不传d的话, 后面的参数需要使用具名参数来传递, 不然编译器不能识别出来后面的参数
     */
    e.test5(args = *intArray, str = a)
}


class FunctionExample {
    fun test1(x: Int, y: Int) {

    }

    /**
     * 变长参数
     */
    fun test2(str: String, vararg args: Int) {

    }

    fun test3(vararg args: Int, str: String) {

    }

    fun test4(d: Double, vararg args: Int, str: String) {

    }

    /**
     * d设置了一个默认值, 调用这个方法的时候如果不传d的话, 后面的参数需要使用具名参数来传递
     */
    fun test5(d: Double = 5.0, vararg args: Int, str: String) {


    }
}
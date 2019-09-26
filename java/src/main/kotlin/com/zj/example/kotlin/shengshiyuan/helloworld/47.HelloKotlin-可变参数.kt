package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * 一个方法中, 只允许一个参数为vararg, 通常作为最后一个参数,如果vararg不是最后
 * 一个参数那么其后的参数就需要通过具名参数形式进行传递;如果其后的参数是函数类型,
 * 那么还可以通过在圆括号外传递lambda表达式来实现.
 *
 * CreateTime: 18/5/28  15:42
 * @author 郑炯
 */

fun main(args: Array<String>) {
    val e = HelloKotlin47()

    e.test1("a", "b", "c")


    val array1 = arrayOf("a", "b", "c")

    /**
     * 如果要传入数组, 必须要使用分散运算符(spread operator) *
     */
    e.test1(*array1)


    e.convert2List("a", "b", *array1)
}

class HelloKotlin47 {

    /**
     * 可变参数
     */
    fun test1(vararg args: String) {
        println(args.javaClass)
        args.forEach(::println)
    }

    fun <T> convert2List(vararg elements: T): List<T> {
        val list = ArrayList<T>()

        elements.forEach { list.add(it) }

        return list
    }
}
package com.zj.example.kotlin.basicsknowledge

/**
 *
 * CreateTime: 17/9/13  16:29
 * @author 郑炯
 */


fun main(args: Array<String>) {
    var o = ForWhileExample()

    var arrayOfInt = intArrayOf(1, 2, 3)

    //o.test1(arrayOfInt)
    o.test2(arrayOfInt)
    o.test3(arrayOfInt)

}

class ForWhileExample {

    fun test1(args: IntArray) {
        for (x in args) {
            println(x)
        }
    }

    /**
     * 输出结果:
     *
     * 0 | 1
     * 1 | 2
     * 2 | 3
     */
    fun test2(args: IntArray) {
        var iterable = args.withIndex()//返回一个Iterable对象, Iterable对象查看源码得知实现了iterator()方法
        for ((index, value) in iterable) {
            println("$index | $value")
        }
    }

    /**
     * 输出结果:
     *
     * 0 | 1
     * 1 | 2
     * 2 | 3
     */
    fun test3(args: IntArray) {
        args.forEachIndexed { index, i ->
            println("$index | $i")
        }
    }
}
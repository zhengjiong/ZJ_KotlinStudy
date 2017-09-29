package com.zj.example.kotlin.advancefunction

/**
 *
 * CreateTime: 17/9/28  13:40
 * @author 郑炯
 */


fun main(args: Array<String>) {
    var e = ReduceExample()
    e.test1()
    e.test2(4)//求1*2*3*4的值
    e.test3()
    e.test4()
}

class ReduceExample {
    /**
     * 使用reduce求和
     */
    fun test1() {
        var list1 = listOf(1, 2, 3, 4)

        /**
         * 给list1中的数据求和, 不用forEach,
         * acc也可以换成其他名字
         */
        var result = list1.reduce { acc, i -> acc + i }
        println(result)
    }


    /**
     * 使用reduce求n的阶乘
     */
    fun test2(n: Int) {
        var result = (1..n).reduce { acc, i -> acc * i }
        println(result)
    }

    /**
     * 求一个intRange的阶乘, 也就是求1的阶乘, 2的阶乘直到9的阶乘返回一个集合,并打印出来
     */
    fun test3() {
        var intRange = 1..9
        intRange.map(this::jiechen).forEach(::println)
    }

    /**
     * 给1..9每一个元素求阶乘,并求和
     */
    fun test4(){
        var intRange = 1..9
        var result = intRange.map(this::jiechen).reduce { acc, l -> acc + l }
        println("给1..9每一个元素求阶乘,并求和 result=" + result)
    }

    fun jiechen(n: Int): Long {
        return (1..n).reduce { acc, i -> i * acc }.toLong()
    }
}
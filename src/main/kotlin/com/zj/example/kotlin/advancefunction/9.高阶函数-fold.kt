package com.zj.example.kotlin.advancefunction

/**
 * fold:
 * fold和reduce很像, 就是多了一个赋初值的参数, 然后返回值可以和原类型不一样
 * CreateTime: 17/9/29  09:08
 * @author 郑炯
 */

fun main(args: Array<String>) {
    var e = FoldExample()
    e.test1()
    e.test2()
}

class FoldExample {

    /**
     * 使用fold求和并给一个初始值
     */
    fun test1() {
        val intRange = 1..9

        val result = intRange.fold(100, { acc, i -> acc + i })

        println("1..9的和 + 100 =" + result)
    }

    /**
     * 使用fold拼接字符串
     * 输出:
     * 1,2,3,4,5,6,7,8,9,
     */
    fun test2() {
        val intRange = 1..9

        val result = intRange.fold(StringBuilder()) { sb, i ->
            sb.append(i).append(",")
        }

        println(result)
    }
}
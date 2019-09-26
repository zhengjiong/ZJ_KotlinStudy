package com.zj.example.kotlin.advancefunction

/**
 *
 * CreateTime: 17/9/29  14:54
 * @author 郑炯
 */

fun main(args: Array<String>) {
    var e = FilterExample()
    e.test1()
    e.test2()
}

class FilterExample {

    /**
     * 使用filter过滤掉偶数的数字,
     * 输出:
     * 1,3,5,7,9
     */
    fun test1() {
        var intList = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9)

        intList.filter {
            it % 2 != 0
        }.joinToString(",").forEach(::print)
        println("------------------------")
    }

    /**
     * 使用filterIndexed过滤掉用index>=3的字母
     */
    fun test2(){
        var intList = listOf("a", "b", "c", "d", "e", "f")

        intList.filterIndexed { index, s -> index < 3  }.forEach(::print)
    }
}
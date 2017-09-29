package com.zj.example.kotlin.advancefunction

/**
 * takeWhile和filter不一样, filter是过滤,takeWhile是遇到条件不满足的时候直接break跳出循环, 后面的也不会再执行
 *
 * CreateTime: 17/9/29  15:26
 * @author 郑炯
 */

fun main(vararg args: String) {
    var e = TakeWhileExample()
    e.test1()
}


class TakeWhileExample {

    /**
     * takeWhile和filter不一样, filter是过滤,takeWhile是遇到条件不满足的时候直接break跳出循环, 后面的也不会再执行,
     * 当it>=3的时候会直接跳出循环
     * 输出:
     * 1
     * 2
     */
    fun test1() {
        var intRange = 1..9

        intRange.takeWhile { it -> it < 3 }.forEach(::println)
    }


}
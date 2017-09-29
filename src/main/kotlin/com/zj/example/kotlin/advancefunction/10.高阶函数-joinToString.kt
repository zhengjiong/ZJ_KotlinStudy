package com.zj.example.kotlin.advancefunction

/**
 *
 * 使用joinToString拼接字符串
 *
 * CreateTime: 17/9/29  11:29
 * @author 郑炯
 */

fun main(args: Array<String>) {
    var e = JoinToStringExample()
    e.test1()
    e.test2()
}

class JoinToStringExample {

    fun test1(){
        var intRange = 1..9

        var result = intRange.joinToString(",")

        println(result)
    }


    /**
     * 使用joinToString拼接字符串(多个参数)
     * 输出:
     * <$1 ,$2 ,$3 ,$4 ,$5 ,$6 ,$7 ,$8 ,$9>
     */
    fun test2() {
        val intRange = 1..9
        val result = intRange.joinToString(" ,", "<", ">") { it -> "$$it" }

        println(result)
    }
}
package com.zj.example.kotlin.advancefunction

/**
 *
 * CreateTime: 17/9/27  14:05
 * @author 郑炯
 */

fun main(vararg args: String) {
    var filter = 高阶函数Filter()
    filter.test1()
}

class 高阶函数Filter {

    fun test1() {
        var args = arrayListOf("a", "b", "", "c", "")

        /**
         * 输出:
         *
         * a
         * b
         *
         * c
         *
         * 包级函数直接用::引用
         */
        args.forEach(::println)

        /**
         * 返回一个过滤掉空字符串的集合
         *
         * 成员函数用类名::引用
         */
        var notEmptyArgs = args.filter(String::isNotEmpty)

        /**
         * 输出:
         * abc
         */
        args.filter(String::isNotEmpty).forEach(::println)
    }
}
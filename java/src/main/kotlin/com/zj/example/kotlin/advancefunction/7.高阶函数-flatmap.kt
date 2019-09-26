package com.zj.example.kotlin.advancefunction

/**
 * 把集合中的集合提取出来合并为一个集合
 * CreateTime: 17/9/28  11:31
 * @author 郑炯
 */

fun main(args: Array<String>) {
    var e = FlatmapExample()
    e.test1()
    e.test2()
}

class FlatmapExample {
    fun test1() {
        //List<IntRange>, IntRange也是一个数组
        var args = listOf(
                1..5,
                10..15,
                -5..0
        )
        /**
         * flatList的类型为List<Int>
         * flatMap:
         * 把集合中的集合取出来放到一个新的集合中
         */
        var flatList = args.flatMap {
            it
        }

        flatList.forEach(::println)
    }

    fun test2() {
        /**
         * args的类型为List<IntRange>, IntRange也是一个数组
         */
        var args = listOf(
                1..5,
                10..15,
                -5..-1
        )

        /**
         * args.flatMap {
         *  it.map { "No.$it" }
         * }
         * 的返回值为一个字符串集合List<String>
         */
        args.flatMap {
            it.map {
                /**
                 * 外层的it为flatmap传入的参数类型是集合,
                 * 里面这个it为集合map传入的it, 为int类型
                 */
                "No.$it"
            }
        }.forEach(::println)


        /**
         * 为了区分it可以这样写
         */
        args.flatMap { intRange ->
            intRange.map { it ->
                "No.$it"
            }
        }.forEach(::println)
    }
}
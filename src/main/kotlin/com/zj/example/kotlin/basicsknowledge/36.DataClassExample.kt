package com.zj.example.kotlin.basicsknowledge

/**
 *
 * CreateTime: 17/9/21  08:37
 * @author 郑炯
 */

fun main(args: Array<String>) {
    var e = DataClassExample2()
    var (a, b) = e


    println("$a | $b")//输出component1 | 1

    println("${e.a} | ${e.b}")//输出a | 0
}

class DataClassExample2 {
    var a: String = "a"
    var b: Int = 0

    operator fun component1(): String {
        return "component1"
    }

    operator fun component2(): Int {
        return 1
    }

}
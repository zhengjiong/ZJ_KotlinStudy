package com.zj.example.kotlin.ext

/**
 *
 * 普通if-else的用法不支持返回值
 *
 * CreateTime:2022/5/23 23:11
 * @author zhengjiong
 */

fun main() {
    (1 == 2).yes {
        println("yes")
    }.otherwise {
        println("otherWise")
    }
}

/*普通if else的用法不支持返回值*/

private fun Boolean.yes(block: () -> Unit): Boolean {
    if (this) {
        block()
    }
    return this
}


private fun Boolean.otherwise(block: () -> Unit): Boolean {
    if (!this) {
        block()
    }
    return this
}
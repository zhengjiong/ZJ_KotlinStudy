package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * 函数式编程2
 *
 * CreateTime: 18/5/29  09:00
 * @author 郑炯
 */

fun main(args: Array<String>) {
    val str1 = "ab12cd34ef56"

    //输出值包含字符串的新字符串
    val str2 = str1.filter1 { it.isLetter() }
    val str3 = str1.filter2 { it.isLetter() }

    println("str2=$str2")
    println("str3=$str3")
}

fun String.filter1(predicate: (Char) -> Boolean): String {
    val sb = StringBuilder()
    this.toCharArray().forEach {
        if (predicate(it)) {
            sb.append(it)
        }
    }
    return sb.toString()
}

fun String.filter2(predicate: (Char) -> Boolean): String {
    val sb = StringBuilder()
    for (index in 0 until length) {
        val element = this[index]
        if (predicate(element)) {
            sb.append(element)
        }
    }
    return sb.toString()
}

fun String.filter3(predicate: (Char) -> Boolean): String {
    val sb = StringBuilder()
    (0 until length)
            .asSequence()
            .map { this[it] }
            .filter { predicate(it) }
            .forEach { sb.append(it) }
    return sb.toString()
}

class HelloKotlin54 {

}
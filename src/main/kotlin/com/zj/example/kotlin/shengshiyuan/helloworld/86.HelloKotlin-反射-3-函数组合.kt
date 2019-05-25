package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * 函数组合
 *
 * CreateTime: 2019/5/24  16:27
 * @author 郑炯
 */

fun main(args: Array<String>) {
    val demo = HelloKotlin86()
    demo.test1()
}

fun <A, B, C> compose1(f: (B) -> C, g: (A) -> B): (A) -> C {
    /**
     * 匿名函数的写法
     */
    return fun(a: A): C {
        return f(g(a))
    }
}

fun <A, B, C> compose2(f: (B) -> C, g: (A) -> B): (A) -> C {
    /**
     * lambda表达式写法
     */
    return { a -> f(g(a)) }
}

fun isEven(x: Int) = x % 2 == 0

fun length(s: String) = s.length

class HelloKotlin86 {

    /**
     * 输出list1中,字符串数长度为偶数的字符
     * 输出:
     * [ab, abcd]
     */
    fun test1() {

        val list1 = listOf("a", "ab", "abc", "abcd", "abcde")


        val compose = compose1(::isEven, ::length)

        val filters1 = list1.filter { compose(it) }

        println(filters1)
    }

    /**
     * 输出list1中,字符串数长度为偶数的字符
     * 输出:
     * [ab, abcd]
     */
    fun test2() {
        val list1 = listOf("a", "ab", "abc", "abcd", "abcde")

        val filters2 = list1.filter { compose1(::isEven, ::length).invoke(it) }
        //val filters3 = list1.filter { compose1(::isEven, ::length)(it) }

        println(filters2)
    }
}
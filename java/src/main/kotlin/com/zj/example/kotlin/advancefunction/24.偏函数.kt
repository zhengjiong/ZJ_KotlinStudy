package com.zj.example.kotlin.advancefunction

import java.io.OutputStream
import java.nio.charset.Charset

/**
 * 偏函数
 * 1.偏函数的概念:传入部分参数得到的新的函数
 * 2.体会和currying的不同
 *
 * CreateTime: 17/9/26  10:15
 * @author 郑炯
 */

fun main(vararg args: String) {
    log("zj", System.out, "HelloWorld")
    ::log.currying()("zj")(System.out)("HelloWorld")

    /**
     * log2就是偏函数: 原函数返回的函数就叫做偏函数
     */
    var log2 = ::log.currying()("zj")(System.out)
    log2("HelloWorld")


    //普通函数方式
    println(makeString("郑炯".toByteArray(), charset("UTF-8")))

    //1.偏函数方式调用(匿名函数),一般情况下使用匿名方式
    println(makeStringToGBK("郑炯".toByteArray()))

    //2.偏函数方式调用(函数)
    println(makeStringToGBK2("郑炯2".toByteArray()))
}

fun log(tag: String, target: OutputStream, content: String) {
    target.write("[$tag] -> $content".toByteArray())
}

val makeString = fun(byteArray: ByteArray, charset: Charset): String {
    return String(byteArray, charset)
}

/**
 * 1.偏函数(匿名函数方法)
 * makeStringToGBK就是makeString这个函数的偏函数
 */
val makeStringToGBK = makeString.partial2(charset("GBK"))
val makeStringToGBK2 = makeString.partial4(charset("GBK"))

/**
 * 2.偏函数(定义函数的方法)
 */
fun makeStringToGBK2(b:ByteArray): String {
    return makeString.partial2(charset("GBK")).invoke(b)
}

/**
 * 偏函数和科理化的区别是, 偏函数是把其中某个参数通过方法传入,而科理化则是函数的链式调用
 *
 */
fun <P1, P2, R> Function2<P1, P2, R>.partial2(p2: P2) = fun(p1: P1) = this(p1, p2)
fun <P1, P2, R> Function2<P1, P2, R>.partial3(p2: P2) : (P1)->R
        = fun(p1: P1) : R
        = this(p1, p2)

fun <P1, P2, R> Function2<P1, P2, R>.partial4(p2: P2): (P1)-> R {
    return fun(p1:P1):R{
        return this(p1,p2)
    }
}

/*
    public interface Function2<in P1, in P2, out R> : Function<R> {
        public operator fun invoke(p1: P1, p2: P2): R
    }
*/

/**
 * 将一个3个参数的函数转换为3个1个参数的函数:叫currying函数(科理化函数)
 */
fun <P1, P2, P3, R> Function3<P1, P2, P3, R>.currying()
        = fun(p1: P1)
        = fun(p2: P2)
        = fun(p3: P3)
        = this(p1, p2, p3)


package com.zj.example.kotlin.advancefunction

/**
 *
 * CreateTime: 17/9/25  15:46
 * @author 郑炯
 */


fun main(vararg args: String) {
    /**
     * ::xyzAddNormal代表xyzAddNormal这个函数的引用
     */
    println(::xyzAddNormal.curried()(1)(2)(3))
}

fun xyzAddNormal(x: Int, y: Int, z: Int): String = "x=$x | y=$y | z=$z"


/**
 *
 * 给Function3扩展一个方法, 也就给上面的xyzAddNormal扩展了一个方法.
 * 下面的this代表xyzAddNormal函数本身,也就是调用上面定义的这个方法:fun xyzAddNormal(x: Int, y: Int, z: Int): String = "x=$x | y=$y | z=$z"
 *
 * curried方法的返回值为fun(p1: P1)这个函数而不是这个函数的返回值,fun(p1:P1)函数的返回值为后面一个函数本身,
 * 最后一个函数fun(p3: P3)的返回值为this(p1, p2, p3), 也就是上面定义的函数xyzAddNormal, 也就是::xyzAddNormal.curried()(1)(2)(3)最后
 * 会调用xyzAddNormal函数本身
 */
fun <P1, P2, P3, R> Function3<P1, P2, P3, R>.curried()
        = fun(p1: P1)
        = fun(p2: P2)
        = fun(p3: P3)
        = this(p1, p2, p3)
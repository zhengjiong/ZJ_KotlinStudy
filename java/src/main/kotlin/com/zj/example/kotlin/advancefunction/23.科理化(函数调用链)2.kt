package com.zj.example.kotlin.advancefunction

/**
 * currying(科理化) - 函数调用链
 *
 * 重要:
 * 使用自定义的currying方法来实现传递一个方法引用自动返回该方法的currying方法,
 * 这样就不用每个方法都写一个currying的方法
 *
 * CreateTime: 17/9/25  15:46
 * @author 郑炯
 */


fun main(vararg args: String) {
    /**
     * 1.普通函数实现currying的方式
     * ::xyzAddNormal代表xyzAddNormal这个函数的引用
     * 普通函数如果想要调用扩展的方法需要加::代表使用该函数的引用,引用才能.出方法
     */
    println(::xyzAddNormal.curried()(1)(2)(3))
    println(::xyzAddNormal.curried2()(1)(2)(3))
    println(::xyzAddNormal.curried3()(1)(2)(3))

    val addFun: Function3<Int, Int, Int, String> = ::xyzAddNormal
    val addFun2: (Int, Int, Int) -> String = ::xyzAddNormal
    println(addFun == addFun2) //true

    /**
     * 2.匿名函数实现currying的方式
     * 不需要加::, 可以直接点出方法, 因为匿名函数是var本来就是一个引用
     */
    println(vXyzAdd.curried()(1)(2)(3))
}

/**
 * 普通函数
 */
fun xyzAddNormal(x: Int, y: Int, z: Int): String = "x=$x | y=$y | z=$z"

/**
 * 匿名函数
 */
var vXyzAdd = { x: Int, y: Int, z: Int ->
    "x=$x | y=$y | z=$z"
}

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

fun <P1, P2, P3, R> Function3<P1, P2, P3, R>.curried2():(p1: P1)->(P2)->(P3)->R
        = fun(p1: P1):(P2)->(P3)->R
        = fun(p2: P2):(P3)->R
        = fun(p3: P3):R
        = this(p1, p2, p3)

fun <P1, P2, P3, R> Function3<P1, P2, P3, R>.curried3():(p1: P1)->((P2)->((P3)->R))
        = fun(p1: P1):(P2)->((P3)->R)
        = fun(p2: P2):(P3)->R
        = fun(p3: P3):R
        = this(p1, p2, p3)

fun <P1, P2, P3, R> Function3<P1, P2, P3, R>.curried4():(p1: P1)->(P2)->(P3)->R{
    return fun(p1: P1):(P2)->(P3)->R{
        return fun(p2: P2):(P3)->R{
            return fun(p3: P3):R{
                return this(p1, p2, p3)//这里执行的是Function3的invoke方法
            }
        }
    }
}
/*
    public interface Function3<in P1, in P2, in P3, out R> : Function<R> {
        public operator fun invoke(p1: P1, p2: P2, p3: P3): R
    }
*/

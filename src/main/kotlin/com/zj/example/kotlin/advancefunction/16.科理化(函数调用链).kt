package com.zj.example.kotlin.advancefunction

import java.io.OutputStream

/**
 * currying(科理化) - 函数调用链
 * 函数科理化就是把函数由多个参数的一个函数变为一系列单参数的函数的变换
 *
 * CreateTime: 17/9/25  09:38
 * @author 郑炯
 */

/*fun xyzAdd(x: Int, y: Int, z: Int): Boolean {
    return true
}*/

fun main(args: Array<String>) {
    println(xyzAdd(1)(2)(3))
    println(xyzAdd2(1)(2)(3))

}

/**
 * 1.函数调用链完整写法
 * xyzAddcan返回值是(Int) -> (Int) -> String,
 * 传入的参数是Int类型, 返回值是函数(Int) -> (Int) -> String
 */
fun xyzAdd(x: Int): (Int) -> (Int) -> String {
    return fun(a: Int): (Int) -> String {
        return fun(b: Int): String {
            return "x=$x | a=$a | b=$b"
        }
    }
}

/**
 * 2.xyzAdd进一步简写,fun xyzAdd2(x: Int)的返回值相当于是等号后面的函数
 * 输出:
 * x=1 | a=2 | b=3
 */
fun xyzAdd2(x: Int) = fun(y: Int): (Int) -> String {
    return fun(a: Int): String {
        return "x=$x | y=$y | a=$a"
    }
}

/**
 * 3.xyzAdd进一步简写
 * xyzAdd3的返回值等于后面的第一个函数, 后面的第一个函数的返回值又等于在后面第1个函数
 */
fun xyzAdd3(x: Int) = fun(y: Int) = fun(z: Int): String {
    return "x=$x | y=$y | z=$z "
}

/**
 * 4.xyzAdd进一步简写
 */
fun xyzAdd4(x: Int) = fun(y: Int) = fun(z: Int): String = "x=$x | y=$y | z=$z"

/**
 * 5.最终写法
 */
fun xyzAdd5(x: Int) = fun(y: Int) = fun(z: Int) = "x=$x | y=$y | z=$z"

/**
 * 6.lambda表达式简写(目前试验只能简写到这种程度)
 */
fun xyzAdd6(x: Int): (Int) -> (Int) -> String {
    return fun(y: Int) = fun(z: Int): String {
        return "x=$x | y=$y | z=$z"
    }
}

fun xyzAdd7(x: Int): (Int) -> (Int) -> String {
    return fun(a: Int): (Int) -> String {
        return fun(b: Int): String {
            return "x=$x | a=$a | b=$b"
        }
    }
}

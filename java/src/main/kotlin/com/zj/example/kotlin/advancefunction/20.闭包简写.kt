package com.zj.example.kotlin.advancefunction

/**
 * 闭包:
 * 1.函数的运行环境
 * 2.持有函数的运行状态
 * 3.函数内部可以定义函数
 * 4.函数内部也可以定义类
 *
 * Created by zhengjiong
 * date: 2017/9/24 14:14
 */

fun main(vararg args: String) {
    var result = BiBaoSimple().add(1)
    println(result(2))//3


    println(BiBaoSimple().add(1)(2))//3

    BiBaoSimple().add5(4)(1)
}

class BiBaoSimple {
    /**
     * 1.闭包函数完整写法
     */
    fun add(x: Int): (Int) -> Int {
        return fun(y: Int): Int {
            return x + y
        }
    }

    /**
     * 2.完整写法进一步简写,add2的返回值相当于是后面的函数
     */
    fun add2(x: Int) = fun(y: Int): Int {
        return x + y
    }

    /**
     * 3.最终简写(函数方式)
     * add3的返回值相当于是后面第一个函数(fun(y:Int)),
     * 然后fun(y:Int)的返回值就是后面的x+y,所以就是int(如果只有一行
     * 代码就可以这样写如果还有其他代码就只能用4的形式必须用{}括起来)
     */
    fun add3(x: Int) = fun(y: Int) = x + y

    /**
     * 4.最终简写(函数方式,有多行代码的情况下)
     */
    fun add4(x: Int) = fun(y: Int): Int {
        println("x=$x  |  y=$y")
        return x + y//这里不是lambda表达式,所以必须加return
    }

    /**
     * 5.最终简写(lambda方式)
     * add4的返回值相当于是后面的表达式
     */
    fun add5(x: Int) = { y: Int -> x + y }


    /**
     * 1.匿名闭包函数完整写法
     */
    var anonyAdd1:(Int) -> (Int) -> Int = fun(x: Int): (Int) -> Int {
        var innerAnonyAdd1 = fun(y: Int): Int {
            return x + y
        }
        return innerAnonyAdd1
    }

    /**
     * 2.匿名闭包函数进一步简写
     */
    var anonyAdd2:(Int) -> (Int) -> Int = fun(x: Int): (Int) -> Int {
        return fun(y: Int): Int {
            return x + y
        }
    }

    /**
     * 3.匿名闭包函数进一步简写
     */
    var anonyAdd3 = fun(x: Int): (Int) -> Int = fun(y: Int): Int = x + y

    /**
     * 4.匿名闭包函数最终简写(函数方式)
     */
    var anonyAdd4:(Int) -> (Int) -> Int = fun(x: Int) = fun(y: Int) = x + y

    /**
     * 5.匿名闭包函数进一步简写(lambda方式)
     */
    var anonyAdd5:(Int) -> (Int) -> Int = { x: Int -> fun(y: Int): Int = x + y }

    /**
     * 6.匿名闭包函数方式最终简写(lambda方式)
     */
    var anonyAdd6:(Int) -> (Int) -> Int = { x: Int -> { y: Int -> x + y } }
}

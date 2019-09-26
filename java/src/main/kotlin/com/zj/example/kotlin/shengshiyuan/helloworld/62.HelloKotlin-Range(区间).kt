package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 2018/9/30  11:39
 * @author 郑炯
 */

fun main(vararg args: String) {
    var a = 4

    //1..4是闭区间
    //等价于if (i >= 1 && i <= 5)
    if (a in 1..5) {
        println(a)
    }

    println("--------------")

    //完整写法for (i: Int in 1..4) {
    for (i in 1..4) {
        println(i)
    }

    println("--------------")


    // 什么都不会输出
    // 等价于for (int i=4;i<=1;i++)
    for (i in 4..1) {
        println(i)
    }

    println("--------------")

    /**
     * downTo是一个中缀表达式
     *
     * 输出:
     * 4
     * 3
     * 2
     * 1
     */
    //等价于 for(int i=4;i>=1;i--)
    for (i in 4 downTo 1) {
        println(i)
    }

    println("--------------")

    /**
     * 步进为2
     * step是一个中缀表达式
     * 输出:
     * 1
     * 3
     * 5
     */
    //等价于 for(int i=1;i<=5;i+=2)
    for (i in 1..5 step 2) {
        println(i)
    }

    println("--------------")

    /**
     * 步进为2
     * step是一个中缀表达式
     * 输出:
     * 5
     * 3
     * 1
     */
    //等价于 for(int i=5;i>=1;i-=2)
    for (i in 5 downTo 1 step 2) {
        println(i)
    }

    println("--------------")

    /**
     * until和..不一样, until是开区间[1,5),
     * 但是until没有找到能downTo的方法
     * 输出:
     * 1
     * 3
     */
    //等价于 for(int i=1;i<5;i+=2)
    for (i in 1 until 5 step 2) {
        println(i)
    }

    println("--------------")


}
package com.zj.example.kotlin.basicsknowledge

/**
 *
 * 运算符重载
 * CreateTime: 17/9/13  10:34
 * @author 郑炯
 */

fun main(args: Array<String>) {
    /**
     * 查找运算符对应的函数名请查看官方文档:
     * https://kotlinlang.org/docs/reference/operator-overloading.html#increments-and-decrements
     * operator.png
     */

    var o1 = OperatorExample(1.0F)
    var o2 = OperatorExample(1.0F)

    println(o1 + 1.0F)//2.0
    println(o1 + o2)//3.0

    //++对应的函数名是inc
    println(++o1.value)//2.0
    println(o2++.value)//2.0

    /**
     * ()运算符对应invoke方法
     */
    o1()//2.0

    //使用中缀标记法
    println(o1 on o2)//false
}

private class OperatorExample(var value: Float) {

    /**
     * operator表示是运算符, plus表示是加号(+)运算符
     */
    operator fun plus(x: Float): Float {
        return value + x
    }

    /**
     * 传入的参数是OperatorExample对象
     */
    operator fun plus(args: OperatorExample): Float {
        return value + args.value
    }

    /**
     * inc对应的运算符是++
     */
    operator fun inc(): OperatorExample {
        value++
        return this
    }

    operator fun invoke(){
        println(value)
    }

    /**
     * infix: 中缀标记法
     * 可以用来定义一个运算符
     */
    infix fun on(args: OperatorExample): Boolean{
        return false
    }
}
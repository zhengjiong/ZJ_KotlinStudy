package com.zj.example.kotlin.basicsknowledge

/**
 * Kotlin密封类特性解析.jpeg
 *
 * https://github.com/huanglizhuo/kotlin-in-chinese/blob/master/ClassesAndObjects/Classes-and-Inheritance.md

密封类

密封类用于代表严格的类结构，值只能是有限集合中的某种类型，不可以是任何其它类型。这就相当于一个枚举类的扩展：枚举值集合的类型是严格限制的，但每个枚举常量只有一个实例，而密封类的子类可以有包含不同状态的多个实例。

声明密封类需要在 class 前加一个 sealed 修饰符。密封类可以有子类但必须全部嵌套在密封类声明内部、

注意密封类子类的扩展可以在任何地方，不必在密封类声明内部进行。

使用密封类的最主要的的好处体现在你使用 when 表达式。可以确保声明可以覆盖到所有的情形，不需要再使用 else 情形。

类似枚举的扩展：与枚举不同，每个子类可以有多个实例，且可以携带不同的状态。

 * CreateTime: 17/9/22  15:38
 * @author 郑炯
 */

fun main(vararg args: String) {

    println(execute(2, Operation.Add(1)))

    println(execute(1, Operation.InCreament))
}

sealed class Operation {
    class Add(val value1: Int) : Operation()
    class Sub(val value2: Int) : Operation()

    object InCreament : Operation()
    object Decreament : Operation()
}

fun execute(x: Int, op: Operation) = when (op) {
    is Operation.Add -> {
        x + op.value1
    }
    is Operation.Sub -> {
        x - op.value2
    }
    is Operation.InCreament -> x + 1
    is Operation.Decreament -> x - 1
}
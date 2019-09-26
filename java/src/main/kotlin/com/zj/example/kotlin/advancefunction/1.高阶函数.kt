package com.zj.example.kotlin.advancefunction

/**
 *
 * CreateTime: 17/9/27  13:34
 * @author 郑炯
 */


fun main(vararg a: String) {
    var args = arrayOf("a", "b", "c")

    args.forEach { println() }
    args.forEach(::println)

    println("------------------------")


    /**
     * 拿到test函数的引用, 两种方式都可以,不过调用的方式不一样
     */
    var testFunction1 = AdvanceFunctionTest1()::test
    var testFunction2 = AdvanceFunctionTest1::test

    println(testFunction1)
    println(testFunction2)


    testFunction1.invoke()


    /**
     * 重要:这里解释了为什么传递了一个自身的实例
     */
    testFunction2.invoke(AdvanceFunctionTest1())//需要传入对象的引用
    testFunction2(AdvanceFunctionTest1())//需要传入对象的引用


    println("------------------------")

}


class AdvanceFunctionTest1 {
    fun test() {
        println("test")
    }
}
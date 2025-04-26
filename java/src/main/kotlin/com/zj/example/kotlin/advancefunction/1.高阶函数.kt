package com.zj.example.kotlin.advancefunction

import kotlin.reflect.KFunction
import kotlin.reflect.KFunction0
import kotlin.reflect.KFunction1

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


    val advanceFunctionTest1 = AdvanceFunctionTest1()

    /**
     * 拿到test函数的引用, 两种方式都可以,不过调用的方式不一样,
     * 这里是new出对象来获取函数引用,和下面的类名来获取的不一样,获取到的
     * 函数引用对象不一样,一个是KFuntion0一个是KFunction1,一个有接收者(receiver),一个没有接收者
     */
    val testFunction1: KFunction0<Unit> = advanceFunctionTest1::test
    val testFunction11: () -> Unit = advanceFunctionTest1::test

    val testFunction111: AdvanceFunctionTest1.() -> Unit = AdvanceFunctionTest1::test
    val testFunction1111: (AdvanceFunctionTest1) -> Unit = AdvanceFunctionTest1::test

    testFunction111(AdvanceFunctionTest1())
    testFunction1111(AdvanceFunctionTest1())

    AdvanceFunctionTest1().testFunction111()
    //AdvanceFunctionTest1().testFunction1111()//编译错误

    //下面两个方法执行的hashcode相同,这里是和类名拿属性引用不同的地方,这里
    //执行的相当于是同一个对象的test方法
    testFunction1.invoke()
    testFunction11.invoke()

    //错误, 编译不过.
    //val testFunction2: () -> Unit = AdvanceFunctionTest1::test

    val testFunction22: KFunction1<AdvanceFunctionTest1, Unit> = AdvanceFunctionTest1::test
    val testFunction222: (AdvanceFunctionTest1) -> Unit = AdvanceFunctionTest1::test

    testFunction22.invoke(AdvanceFunctionTest1())//需要传入对象的引用

    val testFunction3 = ::test3
    /**
     * 错误, 编译不过!
     * 这里testFunction2编译不过, 但是testFunction33能编译通过是因为test3为包级函数,
     * 他是没有调用者的也就是不需要new出AdvanceFunctionTest1对象来调用,
     * 直接就能调用,AdvanceFunctionTest1::test改为(AdvanceFunctionTest1) -> Unit,才能编译通过
     */
    //val testFunction2: () -> Unit = AdvanceFunctionTest1::test
    //可直接调用
    test3()
    val testFunction33: () -> Unit = ::test3

    testFunction33.invoke()

    /**
     * 重要:这里解释了为什么传递了一个自身的实例
     */
    testFunction22.invoke(AdvanceFunctionTest1())//需要传入对象的引用
    testFunction22(AdvanceFunctionTest1())//需要传入对象的引用


    println("------------------------")

}


class AdvanceFunctionTest1 {
    fun test() {
        println("test hashcode="+this.hashCode())
    }
}

fun test3() {
    println("test2")
}
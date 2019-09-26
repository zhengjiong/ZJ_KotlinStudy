package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * 默认参数(default arguments)
 * lambda表达式
 *
 * 在默认情况下,lambda表达式中最后一个表达式的值,会隐式作为该lambda表达式的返回值,
 * 但是我们可以通过全限定的return语法来显示从lambda表达式来返回值.
 *
 * CreateTime: 18/5/14  08:59
 * @author 郑炯
 */

fun main(vararg args: String) {
    val fun1 = HelloKotlin_Function1()
    /**
     * 下方依次输出:
    1
    3
    2
    5
    4
     */
    fun1.test()
    fun1.test(2)
    fun1.test(b = 2)
    fun1.test(3, 2)
    fun1.test(a = 3)

    println("-----------------")
    val a = HelloKotlin_Function1.A()
    val b = HelloKotlin_Function1.B();

    println(a.method(1))//输出5
    println(b.method(2))//输出6

    println("-----------------")
    //这里必须用具名参数的形式,
    fun1.test2(b = 2);

    //a可以不指定具名参数名
    fun1.test3(1, c = 3)
    //a可以不指定具名参数名
    fun1.test32(1, d = 4)


    println("-----------------")
    //把一个方法当成参数传递, 前面要加::, 前面要指定改方法位于的类, 因为test是包级函数所以可以不指定类
    fun1.test4(1, 2, ::test)

    //把fun1中的test方法当成参数传递
    fun1.test4(1, 2, fun1::test)

    fun1.test4(1, 2, { a, b ->
        println(a - b)
    })

    fun1.test4(2, compute = { a, b ->
        println(a - b)
    })

    /**
     * 这里为什么可以不用加compute具名参数名?
     * 因为如果lambda表达式是最后一个参数的时候,可以把lambda表达式放到括号的外面, 这个
     * 时候可以无视这条规定.
     */
    fun1.test4(2) { a, b ->
        println(a - b)
    }

    //不使用lambda表达式, 使用匿名函数的方式
    fun1.test4(1, compute = fun(a, b) {
        println(a - b)
    })
}

fun test(a: Int = 0, b: Int = 1) = println(a + b)
open class HelloKotlin_Function1 {
    //默认参数(default arguments)
    fun test(a: Int = 0, b: Int = 1) = println(a + b)

    /**
     * 如果一个默认参数位于其他无默认值参数的前面, 那么在省略a参数的时候, 无默认值的参数只能通过具名参数的形式调用
     */
    fun test2(a: Int = 1, b: Int) = println(a - b)

    /**
     * 这里虽然前面有一个没有默认参数的a, 但是d位于默认参数的后面, 所有c必须用具名参数的形式调用.
     */
    fun test3(a: Int, b: Int = 1, c: Int) = println(a + b + c)

    fun test32(a: Int, b: Int = 2, c: Int = 3, d: Int) = println(a + b + c + d)

    /**
     * 对于重写的方法来说, 子类所拥有的重写方法会使用与父类相同的默认参数值.
     * 在重写一个拥有默认参数值的方法时, 方法签名中必须要将默认参数值省略掉.
     */
    open class A {
        open fun method(a: Int, b: Int = 4) = a + b
    }

    class B : A() {
        //这里b, 不能有默认参数值不然会报错, 虽然b不写默认参数值, 但是b的默认参数也是4
        override fun method(a: Int, b: Int) = a + b
    }


    fun test4(a: Int = 1, b: Int = 2, compute: (x: Int, y: Int) -> Unit) {
        compute(a, b)
    }
}

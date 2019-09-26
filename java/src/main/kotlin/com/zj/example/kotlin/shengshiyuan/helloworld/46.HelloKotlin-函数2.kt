package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 18/5/28  15:59
 * @author 郑炯
 */

class HelloKotlin46 {
    //kotlin中的Unit相当于java中的void
    fun myPrint(name: String): Unit {
        println(name)
    }

    //单表达式函数,函数的返回类型如果可以通过类型推断推断出来,那么返回类型就可以省略掉.
    fun add(a: Int, b: Int) = a + b


    /*
        显示返回类型

        拥有方法体(带{}号)的函数必须要显示的指定返回类型,除非返回Unit才可以省略掉.

        kotlin并不会推断拥有块体的函数的返回类型,因为这种函数可能拥有非常复杂的控制流程.
        返回类型对于阅读代码的人来说就不是那么明显了(有时,对于编译器来说亦如此)
     */

    fun add2(a: Int, b: Int): Int {
        return a + b
    }
}
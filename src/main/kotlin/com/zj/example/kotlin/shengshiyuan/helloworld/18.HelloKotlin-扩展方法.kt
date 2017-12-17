package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2017/12/17 20:18
 */

fun main(args: Array<String>) {
    val test1 = HelloKotlin_18.Test1()
    val o = HelloKotlin_18()

    test1.add(1, 2)
    test1.multiply(1, 2)

    println("----------------------")

    /**
     * 下面这个例子证明了结论2和3
     */
    o.myPrint(HelloKotlin_18.A())//打印出a
    o.myPrint(HelloKotlin_18.B())//打印出a
}


/**
 * 结论:
 * 1.根据javap反编译查看得知,扩展本身并不会真正修改目标类, 也就是说它并不会在目标类中插入新的属性或是方法
 * 2.扩展函数的解析是静态分发的,而不是动态的,即不支持多态,调用只取决于对象的声明类型.
 * 3.调用是由对象声明类型所决定的,而不是由对象的实际类型决定.
 */

//给Test1扩展一个乘法方法
fun HelloKotlin_18.Test1.multiply(a: Int, b: Int) = a * b

fun HelloKotlin_18.A.print(){
    println("a")
}
fun HelloKotlin_18.B.print(){
    println("b")
}
class HelloKotlin_18 {
    class Test1 {
        fun add(a: Int, b: Int) = a + b

        fun subtract(a: Int, b: Int) = a - b
    }

    open class A

    class B : A()

    fun myPrint(obj: A) {
        obj.print()
    }
}
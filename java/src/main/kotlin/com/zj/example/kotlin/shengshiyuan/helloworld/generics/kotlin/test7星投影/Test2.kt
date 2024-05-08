package com.zj.example.kotlin.shengshiyuan.helloworld.generics.kotlin.test7星投影

/**
 * Created by zhengjiong
 * date: 2018/2/28 22:21
 */

/**
 * 1.泛型函数
 */
//泛型函数不能使用协变和逆变, 会报错.
//fun <out T> getValue(t: T): T {   //error
fun <T> getValue(t: T): T {
    return t
}

class Test1: Comparable<Test1>{
    override fun compareTo(other: Test1): Int {
        return 0
    }
}

class Test2: Comparable<Int>{
    override fun compareTo(other: Int): Int {
        return 0
    }
}

fun main(vararg args: String) {
    val item = getValue<Int>(1)
    println(item)

    val item2 = getValue("hello")
    println(item2)

    /**
     * UpperBoundsClass1<in T : Comparable<T>>, 代表T的类型是Comparable<T>,而且Comparable<>中的T也要是T自身,
     * 也就是T需要实现这个接口, 并在Comparable的泛型参数中使用自身.,下面class3报错就是因为Comparable<>中的泛型参数
     * 没有使用自身.
     *
     * String实现了Comparable接口, String是Comparable<String>的子类型
     * Test1实现了Comparable接口, Test1是Comparable<Test1>的子类型,
     * class3报错是因为Test2的泛型是Comparable<Int>, 而要求使用UpperBoundsClass1<in T : Comparable<T>>
     */
    val class1 = UpperBoundsClass1<String>()    //success
    val class2 = UpperBoundsClass1<Test1>()     //success
    //val class3 = UpperBoundsClass1<Test2>()     //error

    class1.setValue("a")                        //success
    class2.setValue(Test1())                    //success

    UpperBoundsClass2<String>() //success
    UpperBoundsClass2<Int>() //success
}

/**
 * 2.泛型约束
 * UpperBoundsClass1<in T : Comparable<T>>, 代表T的类型是Comparable<T>,而且代表T的类型是Comparable<>中的T也要是T自身,
 * 也就是T需要实现这个接口, 并在Comparable的泛型参数中使用自身.
 *
 * 冒号之后指定的类型是上界：只有 Comparable<T> 的子类型可以替代 T。
 */
class UpperBoundsClass1<in T : Comparable<T>>() {
    //这里必须加private, 因为是逆变, 逆变不允许有get方法
    private lateinit var t: T

    //这里会报错, 证明是逆变
    /*fun getValue(): Collection<T>? {
        return null
    }*/


    fun setValue(t: T) {
        this.t = t
    }
}

/**
 * 3.了解where语法
 * where关键字, 代表同时满足两种条件
 */
class UpperBoundsClass2<T> where T : Comparable<T>, T : Any {

}
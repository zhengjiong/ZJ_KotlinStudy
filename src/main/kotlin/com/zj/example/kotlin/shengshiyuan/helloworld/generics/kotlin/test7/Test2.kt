package com.zj.example.kotlin.shengshiyuan.helloworld.generics.kotlin.test7

/**
 * Created by zhengjiong
 * date: 2018/2/28 22:21
 */

/**
 * 泛型函数
 */
//泛型函数不能使用协变和逆变, 会报错.
//fun <out T> getValue(t: T): T {   //error
fun <T> getValue(t: T): T {
    return t
}

fun main(vararg args: String) {
    val item = getValue<Int>(1)
    println(item)

    val item2 = getValue("hello")
    println(item2)

    //报错, 暂时不知道为什么
    //UpperBoundsClass1<List<String>>()  //error


    UpperBoundsClass2<String>() //success
    UpperBoundsClass2<Int>() //success
}

/**
 * 相当于java的 T extends List, 看java的test6/Test1.java,
 * java中这样写不是协变.? extends List才是协变,
 * 但是kotlin前面加out就是协变
 */
class UpperBoundsClass1<out T : Collection<T>>() {
    fun getValue(): Collection<T>? {
        return null
    }

    //这里会报错, 证明是协变
    /*fun setValue(t: T) {
        this.t = t
    }*/
}

/**
 * 了解where语法
 * where关键字, 代表同时满足两种条件
 */
class UpperBoundsClass2<T> where T : Comparable<T>, T : Any {

}
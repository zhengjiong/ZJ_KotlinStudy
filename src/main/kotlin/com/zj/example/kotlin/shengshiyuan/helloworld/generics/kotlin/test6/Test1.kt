package com.zj.example.kotlin.shengshiyuan.helloworld.generics.kotlin.test6

/**
 * Created by zhengjiong
 * date: 2018/2/25 21:48
 */


/**
 * Kotlin的使用处协变:
 * use-site variance(type projection), 又叫类型投影
 */

fun copy1(from: Array<Any>, to: Array<Any>) {
    //如果这里不为true, 后面讲不会继续执行,而且会报错
    assert(from.size == to.size)

    for (i in from.indices) {
        to[i] = from[i]
    }
}

//<out Any>, 这种使用方法叫做使用处协变, 又叫类型投影,(use-site variance(type projection))
//使用了out后, 只能调用from的返回(get)泛型的方法, 不能调用from当中的写入(set)泛型的方法
fun copy2(from: Array<out Any>, to: Array<Any>) {
    //如果这里不为true, 后面讲不会继续执行,而且会报错
    assert(from.size == to.size)

    for (i in from.indices) {
        to[i] = from[i]
        //from[i] = 3 //error,不能使用set方法写入值
    }
}

/**
 * 在方法中定义一个T类型
 */
fun <T> copy3(from: Array<out T>, to: Array<T>) {
    for (i in from.indices) {
        to[i] = from[i]
        //from[i] = 3 //error,不能使用set方法写入值
    }
}

private fun outTest() {
    val from: Array<Int> = arrayOf(1, 2, 3)
    val to: Array<Any> = Array<Any>(3, { "to-" + it })

    for (item in to) {
        println(item)
    }

    /**
     * kotlin中的数组和java不一样,并不默认支持协变
     */
    //copy1(from, to)    //error

    copy2(from, to)    //success
    copy3(from, to)    //success
}

fun main(vararg args: String) {
    outTest()
    inTest()
}

private fun inTest() {
    val array1: Array<String> = Array<String>(4, { _ -> "hello" })
    setValue1(array1, 1, "world")   //success

    val array2: Array<Any> = Array<Any>(4, { "hello" + it })
    //setValue1(array2, 1, "world")   //error
    setValue2(array2, 1, "world")   //success
    setValue3(array2, 1, "world")   //success
}

fun setValue1(to: Array<String>, index: Int, value: String) {
    to[index] = value
}

fun setValue2(to: Array<in String>, index: Int, value: String) {
    to[index] = value
}

fun <T> setValue3(to: Array<in T>, index: Int, value: T) {
    to[index] = value
}


package com.zj.example.kotlin.shengshiyuan.helloworld

import com.zj.example.kotlin.shengshiyuan.helloworld.java.array.MyArray

/**
 * Created by zhengjiong
 * date: 2018/10/6 11:01
 */


/*
    数组 (Array)

    Kotlin中的数组是不变的 (相对于协变和逆变来说), 这一点与Java存在明显的不同.

    这意味着, 我们无法将一个Array<String>赋给Array<Any>,这样就可以防止可能出现的运行期异常。

    Kotlin提供了原生类型数组来避免自动装箱与拆箱带来的成本:IntArray, DoubleArray, CharArray


 */
fun main(vararg args: String) {
    HelloKotlin70().apply {
        test1()
    }
}

class HelloKotlin70 {

    fun test1() {
        //intArr1是IntArray类型,对应Java中的int[]类型
        val intArr1 = intArrayOf(1, 2)

        //intArr2是Array<Int>类型,对应Java中的Integer[]类型(包装类型)
        //自动装箱会带来成本, 没有intArr1效率高!
        val intArr2 = arrayOf(1, 2, 3)


        val arr1 = MyArray()
        /**
         * java中的方法参数类型为:int[] args
         * 在kotlin这边调用该方法, 识别出来的方法参数的类型为args:IntArray!
         */
        arr1.fun1(intArr1)

        /**
         * java中的方法参数类型为:Integer[] args
         * 在kotlin这边调用该方法, 识别出来的方法参数的类型为args:Array<out Int!>!
         */
        arr1.fun2(intArr2)

    }

    fun test2() {
        /**
         * 当编译为JVM字节码时, 编译器会优化对于数组的访问, 使之不会参数额外的成本
         */
        val arr1 = arrayOf(1, 2, 3)
        arr1[0] = arr1[0] * 2   //并不会调用set或是get方法

        //不会生成迭代器对象, 会通过索引来获取
        for (x in arr1) {
            println(x)
        }
    }
}

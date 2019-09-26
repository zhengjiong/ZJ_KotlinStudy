package com.zj.example.kotlin.basicsknowledge

/**
 *
 * CreateTime: 17/9/22  09:45
 * @author 郑炯
 */

fun main(vararg args: String) {
    println(EnumExample2.A.toString())//A | 0

    println(EnumExample2.B.ordinal)//1

    /**
     * A | 0
     * B | 1
     * C | 2
     */
    println(EnumExample2.values().map { println(it)  })
    println(EnumExample2.values().map(::println))

    println(EnumExample2.valueOf("A").toString())
}


enum class Enum1 {
    A, B, C
}

/**
 * 枚举相当于是这种伴生类
 */
class EnumClass1 {
    companion object {
        val A = EnumClass1()
        val B = EnumClass1()
        val C = EnumClass1()
    }
}

/**
 * 带构造参数的枚举
 */
enum class EnumExample2(val id: Int) {
    A(0), B(1), C(2);//如果下面有方法 这里必须加分号

    fun getTag(): String {
        return "$id"
    }

    override fun toString(): String {
        return "$name | $ordinal"
    }
}
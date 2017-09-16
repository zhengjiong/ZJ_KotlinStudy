package com.zj.example.kotlin.basicsknowledge

/**
 * 伴生对象
 * Created by zhengjiong
 * date: 2017/9/16 17:13
 */


fun main(vararg args: String) {
    //minOf是包级函数
    val a = minOf(1, 2)

    var l = Latitude.ofDouble(1.0)
    var l2 = Latitude.ofLatitude(l)

    println(l)//1.0
    println(l2)//1.0

    println(Latitude.TAG)//Latitude
}

/**
 * 构造函数设置成private后, 外部就不能在通过Latitude()的方式实例化对象
 * companion object 就是伴生对象, 可以对象中的方法都相当于是java中的
 * 静态(static)方法和静态(static)对象, 如果想在java中调用伴生对象中的方法需要加注
 * 解@JvmStatic(用于方法), @JvmField(用于对象)
 */
class Latitude private constructor(val value: Double) {

    /**
     * 每个类都可以有一个伴生对象
     * 伴生对象的成员全局只有一份,类似java的静态成员
     */
    companion object {
        @JvmStatic
        fun ofDouble(d: Double): Latitude = Latitude(d)
        fun ofLatitude(latitude: Latitude) = Latitude(latitude.value)

        @JvmField
        val TAG: String = "Latitude"
    }

    override fun toString(): String {
        return value.toString()
    }
}
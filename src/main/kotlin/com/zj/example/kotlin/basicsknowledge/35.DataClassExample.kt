package com.zj.example.kotlin.basicsknowledge

/**
 * 数据类: 是一个final类型的class, 而且每个属性也是final, 而且没有无参的构造函数
 * 如果要解决这个问题可以使用:allOpen和noArg插件,用了之后类就不是final类型了,
 * 也会有一个无参的构造方法
 *
 * Created by zhengjiong
 * date: 2017/9/17 22:14
 */

data class Country(val id: Int, val name: String)

fun main(args: Array<String>) {
    dateClassTest1()
    dateClassTest2()
}

fun dateClassTest1(){
    var c = Country(1, "中国")

    //输出:Country(id=1, name=中国)
    println(c)

    /**
     * 输出:
     * 1
     * component1代表第一个参数
     * component2代表第二个参数
     */
    println(c.component1())
    println(c.component2())
}

fun dateClassTest2(){
    var args = arrayOf("a", "b", "c")

    /**
     * 查看源码得知args.withIndex返回的参数类型是一个data class (IndexedValue)
     * data class 可以使用(component1, component2)这样的形式来获取值
     * component1就是第一个参数, component2就是第二个参数
     */
    for ((component1, component2) in args.withIndex()) {
        println("$component1 | $component2")
    }
}

/**
 * 根据dateClassTest2得知, data class可以使用(x, y)这样的形式来获取值
 */
fun dateClassTest3(){
    var c = Country(1, "中国")

    var(x, y)= c

    /**
     * 输出:
     * 1 - 中国
     */
    println("$x - $y")
}
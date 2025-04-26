package com.zj.example.kotlin.shengshiyuan.helloworld

import java.util.*

/**
 *
 * CreateTime: 18/3/21  09:06
 * @author 郑炯
 */


/*

    KotlinMap委托属性代码解析.jpeg

    map委托

    将属性存储到map中

    一种常见的应用场景是将属性值存储到map当中.
    这通常出现在JSON解析或是一些动态行为.
    在这种情况中,你可以将map实例作为委托,作为类中属性的委托.

    map中key的名字要与类中属性的名字保持一致
 */

/**
 * 这段 Kotlin 代码定义了一个 Student 类，它使用委托属性（Delegated Properties）
 * 从传入的 Map 中动态获取属性值。这是一种简洁的数据映射方式，常见于 JSON 解析或动态数据处理的场景。
 */
class Student(map: Map<String, Any?>) {
    val address: String by map

    val age: Int by map

    val birthday: Date by map

    val name: String by map
}

class Student2(map: MutableMap<String, Any?>) {
    var address: String by map
}

fun main(args: Array<String>) {
    test1()
    test2()
}

private fun test1() {
    val stu = Student(
            mapOf(
                    "address" to "锦江区",
                    "age" to 30,
                    "birthday" to Date()
            ))

    //map中没有name就会报这个错
    //java.util.NoSuchElementException: Key name is missing in the map.
    //stu.name
}

private fun test2() {

    /**
     * 这里需要把map显示的定义为MutableMap<String, Any?>,
     * 不然kotlin会根据后面的内容推断出map的类型为MutableMap<String, String>
     */
    val map: MutableMap<String, Any?> = mutableMapOf(
            "address" to "锦江区"
    )

    val stu = Student2(map)

    stu.address = "龙舟路"

    /**
     * 这里修改address的值之后, 会把map中的值也修改
     */
    println(stu.address)    //输出: 龙舟路
    println(map["address"]) //输出: 龙舟路

}
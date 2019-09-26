package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.properties.Delegates

/**
 *
 * CreateTime: 18/3/19  12:06
 * @author 郑炯
 */
//非空属性委托
//notNull适用于那些无法在初始化阶段就确定属性值的场合


class HelloKotlin39 {
    var address: String by Delegates.notNull<String>()

    lateinit var name: String
}

fun main(args: Array<String>) {
    val obj = HelloKotlin39()

    test1(obj)

    test2(obj)
}

private fun test1(obj: HelloKotlin39) {
    /**
     * 这里不赋值直接使用的话会抛异常:
     * Exception in thread "main" java.lang.IllegalStateException: Property address should be initialized before get.
     */
    println(obj.address)
}

private fun test2(obj: HelloKotlin39) {
    /**
     * 使用lateinit关键字的属性不赋初值,直接使用也会抛出异常:
     * Exception in thread "main" kotlin.UninitializedPropertyAccessException: lateinit property name has not been initialized
     */
    println(obj.name)
}

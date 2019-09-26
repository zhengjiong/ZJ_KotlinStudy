package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2018/10/6 17:40
 */


class HelloKotlin74 {
    /**
     * 属性(properties)
     *
     * 一个Kotlin属性会被编译为3部分Java元素
     * 1.一个getter方法
     * 2.一个setter方法
     * 3.一个私有的字段(field), 其名字与Kotlin的属性名一样
     *
     * 可以反编译后查看.
     *
     * 如果Kotlin属性名以is开头,那么命名约定会发生一些变化:
     * 1.getter方法名与属性名一样
     * 2.setter方法名则是将is替换为set
     *
     * 这种规则适用于任何类型,而不单单是Boolean类型.
     */

    var name:String = "张三"
    var isStudent:String = "yes"

    fun test1() {

    }
}
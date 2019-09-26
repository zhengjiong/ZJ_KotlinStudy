package com.zj.example.kotlin.shengshiyuan.helloworld.generics.kotlin.test10星投影


/**
 *
 * 星投影
 * CreateTime: 2019/9/20  17:35
 * @author 郑炯
 */

/**
 * var list3: List<*> 等价于 var list2: List<out Any>
 */
fun main() {
    var list1: ArrayList<Any> = arrayListOf("1", "2", "3")
    var list2: ArrayList<out Any> = arrayListOf("1", "2", "3")
    var list3: ArrayList<*> = arrayListOf("1", "2", "3")


    list1.first()
    list2.first()
    list3.first()

    list1.set(1, "1")
    //list2.set(1, "1")
    //list3.set(1, "1")

}
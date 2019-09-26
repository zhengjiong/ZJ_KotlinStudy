package com.zj.example.kotlin.helloworld

/**
 *
 * CreateTime: 2018/11/22  14:51
 * @author 郑炯
 */
fun main(args: Array<String>) {
    val list1 = mutableListOf<String>("0","1","2")
    val list2 = mutableListOf<String>("7","8","9")


    list1.forEach {
        val i = list2.iterator()
        while (i.hasNext()) {
            val v = i.next()
            if (v == "8") {
                break
            }
            println(v)
        }
        println(it)
    }
}
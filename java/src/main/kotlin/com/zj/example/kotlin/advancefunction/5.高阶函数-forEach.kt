package com.zj.example.kotlin.advancefunction

/**
 *
 * CreateTime: 17/9/28  10:26
 * @author 郑炯
 */


fun main(args: Array<String>) {
    var e = ForEachExample()

    e.test1()
}

class ForEachExample{

    fun test1(){
        var list1 = listOf(1, 2, 3)
        var list2: ArrayList<Int> = ArrayList()

        list1.forEach{
            var value = it * 2 + 1
            list2.add(value)
        }


        list2.forEach(::println)
    }
}
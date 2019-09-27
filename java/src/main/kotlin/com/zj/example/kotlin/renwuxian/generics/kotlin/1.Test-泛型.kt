package com.zj.example.kotlin.renwuxian.generics.kotlin


/**
 * Created by zhengjiong
 * date: 2019年09月26日15:29:10
 */

fun main() {
    val test = Test1()
    test.test1()
}

class Test1 {
    fun test1() {
        val list: MutableList<TextView> = mutableListOf()
        printText(list)

        val list2: MutableList<Button> = mutableListOf()
        printText(list2)


        val list3: MutableList<View> = mutableListOf()
        addTextView(list)
        //addTextView(list2) //error, 因为button是textview的子类不是父类
        addTextView(list3)
    }

    /**
     * 协变
     */
    fun printText(list: MutableList<out TextView>) {
        list.forEach {
            println(it.getText())
        }
    }

    /**
     * 逆变
     */
    fun addTextView(list: MutableList<in TextView>) {
        list.add(TextView())
    }
}

open class View {

}

open class TextView : View() {

    fun getText(): String {
        return "textView"
    }
}

class Button : TextView() {

}


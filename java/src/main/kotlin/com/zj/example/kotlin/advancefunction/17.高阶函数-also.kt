package com.zj.example.kotlin.advancefunction

/**
 * also和let差不多, 但是also的参数表达式没有返回值
 * Created by zhengjiong
 * date: 2017/9/30 15:57
 */


fun main(vararg args: String) {

}

class AlsoExample {
    fun test1() {
        findPerson()?.also { it: Person ->
            println(it.name)
            println(it.age)
        }
    }

    fun findPerson(): Person {
        return Person("张三", 20)
    }

    data class Person(val name: String, val age: Int)
}
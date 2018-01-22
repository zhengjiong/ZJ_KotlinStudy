package com.zj.example.kotlin.shengshiyuan.helloworld.generics.kotlin.test1

/**
 *
 * CreateTime: 18/1/22  11:40
 * @author 郑炯
 */
open class Food

open class Fruit : Food()

class Apple : Fruit()

class Plate<T>(var item: T?) {
    fun set(t: T?) {
        item = t
    }

    fun get(): T? {
        return item
    }
}


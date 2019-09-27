package com.zj.example.kotlin.renwuxian.generics.kotlin

/**
 *
 * CreateTime:2019-09-27  16:57
 * @author zhengjiong
 * @version 1.0
 */

fun main() {
    val test1 = Test2<Int>()
    //val test2 等价于 test3, 因为这里T为Number所以是out Number,而不是out Any
    val test2: Test2<*> = Test2<Int>()
    val test3: Test2<out Number> = Test2()

    test1.setNumber(1)
    test1.counter()

    //协变不能作为参数所以报错
    //test2.setNumber(1)
    test2.counter()

    //协变不能作为参数所以报错
    //test3.setNumber(1)
    test3.counter()
}

class Test2<T : Number> {
    fun counter(): T {
        return 1 as T
    }

    fun setNumber(t: T) {

    }
}
package com.zj.example.kotlin.shengshiyuan.helloworld.generics.kotlin.test8

/**
 * Created by zhengjiong
 * date: 2018/3/1 21:56
 */


/**
 * 泛型擦除
 */

class MyStorage<out T>(private var t: T) {

    fun getValue(): T {
        return t
    }

    /**
     * @UnsafeVariance 告诉编译器自己承担后果,
     * 让协变也可以作为参数传递
     */
    fun setValue(t: @UnsafeVariance T) {
        this.t = t
    }
}

fun main(args: Array<String>) {
    val storage1 = MyStorage<Int>(1)
    val storage2: MyStorage<Any> = storage1  //success

    val value = storage2.getValue()    //success, value是Any类型的
    println(value)  //输出:1


    /**
     * 泛型擦除, 相当于把T的类型改为了字符串
     */
    storage2.setValue("z")  //success
    println(storage2.getValue()) //输出:z

}
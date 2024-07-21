package com.zj.example.kotlin.shengshiyuan.helloworld.generics.kotlin

/**
 * CreateTime:2024/5/8 13:37
 * @author zhengjiong
 */

fun main(array: Array<String>){
    val demo = Test11_Reified()
    demo.printlnIfTypeMatch<Int>("aaa")
    demo.printlnIfTypeMatch<String>("aaa")
}


class Test11_Reified {


    /**
     * 不能在一个方法里检查T的实例是否是String,java无法解除这个限制,
     * kotlin中可以在内联方法中使用reified修饰这个泛型即可解除限制
     * reified只能用在inline函数上
     */
    inline fun <reified T> printlnIfTypeMatch(item:String){
        if (item is T) {
            println(item)
        }
    }


    /**
     * 在本例中，printType函数接受重化类型参数T，并使用Kotlin的反射API在运行时打印类型T的名称。
     */
    inline fun <reified T> printType() {
        println(T::class.simpleName)
    }
}

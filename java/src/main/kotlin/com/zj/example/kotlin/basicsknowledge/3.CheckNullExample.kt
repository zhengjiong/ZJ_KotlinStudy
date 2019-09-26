package com.zj.example.kotlin.basicsknowledge

/**
 * Created by zhengjiong
 * date: 2017/9/9 11:19
 */
private class CheckNullExample{
    fun main(args : Array<String>){
        test1()
        test2();
        test3();
        test4();
    }

    fun test1(){
        var name = getName()

        /**
         * ?.代表当name不为null的时候返回name的长度,
         * 当name为null的时候返回null字符串
         */
        var size = name?.length

        println(name?.length)
        println(size == null)//true

    }

    fun test2(){
        /**
         * ?:代表当name为null的时候 执行?:之后的代码
         */
        var name = getName() ?: return
        println(name.length)
    }

    fun test3() {
        var name = getName()
        /**
         * !!代表告诉编译器这个地方我已经确定不会是null,
         * 放心大胆的去执行吧!
         */
        println(name!!.length)
    }

    fun test4(){
        var name = getName()
        /**
         * 如果name是null就不会进入if中,所以if中的代码可以不用检查null
         */
        if (name is String) {
            println(name.length)
        }
    }

    fun getName(): String? {
        return null
    }

}
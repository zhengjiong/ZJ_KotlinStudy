package com.zj.example.kotlin.shengshiyuan.helloworld.generics.java.test9

import java.util.*

/**
 *
 * CreateTime: 2018/8/1  16:05
 * @author 郑炯
 */


fun main(args:Array<String>){
    Test2().test()
}

class Test2{

    fun test(){
        /**
         * kotlin可以根据传入的参数推断出a的类型是Mutable<String>, java就不行, java需要根据传入泛型类型或者指定变量的类型
         */
        val a = Arrays.asList("1", "2");

        /**
         * 定义泛型的类型为Any, 将返回Mutable<Any>, 和java不一样的是java写法为:Arrays.<Object>asList("1","2"), kotlin泛型写在方法后, java在方法前
         */
        val b = Arrays.asList<Any>("1", "2");

        //test2(a)        //error
        test3(a)
        test2(Arrays.asList("1", "2"))
        test2(b)
    }

    fun test2(list:MutableList<Any>){

    }
    fun test3(list:MutableList<*>){

    }
}
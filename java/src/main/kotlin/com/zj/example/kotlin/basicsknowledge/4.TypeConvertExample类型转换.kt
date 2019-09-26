package com.zj.example.kotlin.basicsknowledge

import com.zj.example.kotlin.bean.Animal
import com.zj.example.kotlin.bean.Cat

/**
 * Created by zhengjiong
 * date: 2017/9/9 16:19
 */

fun main(args: Array<String>) {
    var example = TypeConvertExample()
    //example.test1()
    //example.test2()
    example.test3()
}

class TypeConvertExample {


    fun test1() {
        var cat: Animal = Cat()
        if (cat is Cat) {
            //这里不需要强转, kotlin智能判断
            cat.miao()
        }
    }

    fun test2() {
        var animal: Animal = Animal()
        //as(非智能的类型转换), 把animal转换成cat, 但是如果转换失败了会抛出ClassCastException异常
        var cat = animal as Cat

        println(cat.miao())
    }

    fun test3(){
        var animal = Animal()
        
        //as?(智能类型转换), 如果转换失败不会抛出异常, 而是返回null
        var cat = animal as? Cat

        println(cat)//输出null

        println(cat?.miao())//如果cat不为null执行方法miao(), 如果为null直接返回null
    }
}


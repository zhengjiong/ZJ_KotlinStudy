package com.zj.example.kotlin.shengshiyuan.helloworld.generics.kotlin.test1

import com.zj.example.kotlin.shengshiyuan.helloworld.generics.kotlin.test2.Plate1
import com.zj.example.kotlin.shengshiyuan.helloworld.generics.kotlin.test2.Plate2

/**
 *
 * CreateTime: 18/1/22  13:51
 * @author 郑炯
 */

fun main(vararg args: String) {
    val t = Test1()
    t.test1()
    t.test2()
    t.test3()
    t.test4()
    t.test5()
}

class Test1 {
    fun test1() {
        var p1: Plate<Fruit> = Plate<Fruit>(Fruit())    //success
        var p2: Plate<Fruit> = Plate<Fruit>(Apple())    //success
        var p3: Plate<Food> = Plate<Food>(Fruit())      //success
    }

    fun test2() {
        //和java一样Plate<Food>并不是Plate<Fruit>的父类
        //var p1:Plate<Food> = Plate<Fruit>(Fruit())  //error

        //Plate<Fruit>也不是Plate<Apple>的父类
        //var p2:Plate<Fruit> = Plate<Apple>(Fruit())  //error
    }

    //协变,上边界通配符
    fun test3() {
        /**
         * <out Fruit>相当于java中的<? extends Fruit>,就是协变, 上边界通配符,
         * 只可以get操作, 不可以set操作,除非set(null)
         */
        var p1: Plate<out Fruit> = Plate<Fruit>(Fruit())    //success
        println(p1.get())   //不为null
        p1.set(null)        //只可以set(null)
        println(p1.get())   //为null


        var p2: Plate<out Fruit> = Plate<Apple>(Apple())    //success

        //已经定义了上边界为Fruit, 所以构造方法只能传递Fruit和它的子类
        //var p3: Plate<out Fruit> = Plate<Food>(Food())      //error
    }

    //逆变,下边界通配符
    fun test4() {
        /**
         * <in Fruit>相当于java中的<? super Fruit>,就是逆变, 下边界通配符
         * 只可以set操作, 不可以get操作, 除非用Any来接收
         */
        var p1: Plate<in Fruit> = Plate<Fruit>(Fruit())     //success
        var p11: Plate<in Fruit> = Plate<Food>(Food())      //success

        /**
         * p2中可以添加Apple, 但是p2又是定义了只能添加Fruit和其父类, 这是为什么呢?
         * 答案看p3, 在构造方法的时候, Apple被隐式转换成了Fruit
         */
        var p2: Plate<in Fruit> = Plate<Fruit>(Apple())//success, 隐式转换成了Fruit
        var p3: Plate<in Fruit> = Plate<Fruit>(Apple() as Fruit)//success, p2相当于是这样强制转换

        p2.set(Apple())
        p3.set(Apple())
    }

    fun test5() {
        val p1: Plate1<Fruit> = Plate1(Fruit())
        p1.get()


        val p2: Plate2<Fruit> = Plate2(Fruit())
        p2.set(Apple())
        p2.set(Fruit())

    }

    //泛型方法
    fun <T> test6(t:T){

    }
}
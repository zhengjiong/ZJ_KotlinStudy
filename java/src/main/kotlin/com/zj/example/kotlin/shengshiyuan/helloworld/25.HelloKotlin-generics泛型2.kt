package com.zj.example.kotlin.shengshiyuan.helloworld

import com.zj.example.kotlin.advancefunction.test1

/**
 * Created by zhengjiong
 * date: 2017/12/24 18:56
 */

//协变(covariant)与逆变(controvariant)
//协变:
// java用法: * extends Object, 表示可以是继承Object的任何子类
// kotlin用法: out, 表示只可以读取该变量, 不可以修改该变量, 也包含java的解释

//逆变:
// java用法: * super Int,  表示是Int的任何父类
// kotlin用法: in, 表示只可以修改该变量, 不可以读取变量, 也包含java的解释

/**
 * 我们如果只从中读取数据, 而不往里面写入内容, 那么这样的对象叫做生产者;如果只向里面写入数据,而不从中读取数据, 那么这样的对象叫做消费者。
 * 生产者使用? extends E;  消费者使用? super E;
 */

fun main(args: Array<String>) {
    var myClass = HelloKotlin25.MyClass1<String>("abc")
    HelloKotlin25().test(myClass)
}

class HelloKotlin25 {
    class MyClass1<T>(t: T) {
        private var t: T = t

        fun get() = this.t
    }

    /**
     * out代表该变量只能被读取不可以被修改, 所以才需要被定义为private
     * out相当于java的 * extends T
     */
    class MyClass2<out T>(t: T) {
        private var t: T = t

        fun get() = this.t
    }

    /**
     * in代表该变量只能被修改不可以被读取, 所以才需要被定义为private
     * in相当于java的 * super T
     */
    class MyClass3<out T, in M>(t: T, m: M) {
        private var t: T = t
        private var m: M = m

        fun getT() = this.t

        /**
         * 因为M前面加了in关键字, 所以只能被修改, 不能被读取, 所以getM方法会报错:
         * type parameter M is declared as "in" but occurs in "out" position int type M
         */
        //fun getM() = this.m

        /**
         * 因为T前面加了out关键字, 所以只能被读取, 不能被修改, 所以setT方法会报错:
         * type parameter T is declared as "out" but occurs in "in" position int type T
         */
        /*fun setT(t: T) {
            this.t = t
        }*/

        fun setM(m: M) {
            this.m = m
        }
    }

    fun test(myClass: MyClass1<String>) {
        //MyClass<String>如果写成MyClass<Any>就会报错
        var obj: MyClass1<String> = myClass
        println(obj.get())
    }

    fun test(myClass: MyClass2<String>) {
        //MyClass2的T加了out关键字
        var obj: MyClass2<Any> = myClass
        println(obj.get())
    }

    fun test2(myClass: MyClass1<String>){
        //也可以在这里添加out, 也不会报错
        var any: MyClass1<out Any> = myClass
    }

    /**
     * 这样是会报错的, 因为下面的var obj: MyClass2<String>, 是String类型, 而参数是Any类型
     * out相当于是java中的* extends , 所以下面的变量类型是* extends String,而
     * 传入的参数是Any类型,Any不是String的子类所有要报错, 把out换成in就正确了,或者是Java换泛型参数(Any和String互换).
     */
    /*fun test2_2(myClass: MyClass2<Any>) {
        //MyClass2的T加了out关键字
        var obj: MyClass2<String> = myClass
        println(obj.get())
    }*/

    fun test(myClass3: MyClass3<String, Number>){
        var obj :MyClass3<Any, Int> = myClass3
        println(obj.getT())
    }

    /**
     * 这样是会报错的, 因为下面的var obj: MyClass3<Any, Number>, 第二个参数是Number类型, 而参数是Int类型
     * in相当于是java中的* super , 所以下面的变量类型是<* extends Any, * super Number>,而
     * 传入的参数是<String, Int>类型, 第一个泛型参数类型满足条件, 但是第二个泛型参数类型是Number,
     * Int并不是Number的父类,而是Number的子类, 所有报错, 把MyClass3中的in改为out就正确了, 或者是交换泛型参数(number和Int互换)
     */
    /*fun test3(myClass3: MyClass3<String, Int>){
        var obj :MyClass3<Any, Number> = myClass3
        println(obj.getT())
    }*/
}
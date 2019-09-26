package com.zj.example.kotlin.shengshiyuan.helloworld.generics.kotlin.test3

/**
 * Consumer(消费者): in, Producer(生产者): out
 *
 * Created by zhengjiong
 * date: 2018/2/19 15:26
 */

//不变
class ParameterizedClass<A>(private val value: A) {
    fun getValue(): A {
        return value
    }
}

//协变,相当于java中的? extends
class ParameterizedProducer<out T>(val value: T) {

    fun getV(): T {
        return value
    }
}

/**
 * 这里的value必须加private, 因为T前面加了in关键字, 所有T只能被写入不可读取
 */
class ParameterizedConsumer<in T>(private val value: T) {
    fun convertString(): String {
        return value.toString()//这里不能直接返回value, 因为value不可被读取, 可以使用toString方法间接返回
    }
}

fun main(args: Array<String>) {
    val a = ParameterizedClass<String>("a")
    println(a.getValue() is String)//true

    println("----------------")


    val b = ParameterizedClass<String>("b")
    //val c: ParameterizedClass<Any> = ParameterizedClass<String>("c")//error, 需要协变才行, 看val e: ParameterizedProducer<Any> = d

    println("-----------------")

    val d = ParameterizedProducer<String>("b")
    /**
     * val e: ParameterizedProducer<Any> = d相当于java中的:
     * 相当于java中的:ParameterizedProducer<? extends Object> e = new ParameterizedProducer<String>("e")
     *
     */
    val e: ParameterizedProducer<Any> = d

    println(e is ParameterizedProducer)             //true
    //println(e is ParameterizedProducer<String>)   //error
    println(e is ParameterizedProducer<Any>)        //true


    println("-----------------")

    var f :ParameterizedConsumer<Number> = ParameterizedConsumer(1)
    var g: ParameterizedConsumer<Int> = ParameterizedConsumer(1)

    //f = g   //error
    /**
     * 设置了in关键字后, 相当于是java中的super(逆变),可以把父类型赋值给子类型,但是java中子类型不能赋值给父类型, kotlin可以
     * 相当于java中的:
     * ArrayList<? super Fruit> list1 = new ArrayList<>();
     * ArrayList<? super Apple> list2 = new ArrayList<>();
     * list2 = list1;   //success
     * list1 = list2;   //error
     */
    g = f   //success


    println("-----------------")

    /**
     * 相当于java中的:
     * ? extends
     */
    var h :ParameterizedProducer<Number> = ParameterizedProducer(1)
    var i: ParameterizedProducer<Int> = ParameterizedProducer(1)

    //i = h   //error,协变不能把父类(Number)赋值给子类(Int)
    h = i   //success


    var h2: ArrayList<Number> = ArrayList()
    var i2: ArrayList<Int> = ArrayList()
    //h2 = i2   //error, 这里不是协变也不是逆变所以不行
    //i2 = h2   //error, 这里不是协变也不是逆变所以不行
}
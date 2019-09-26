package com.zj.example.kotlin.shengshiyuan.helloworld.generics.kotlin.test2


/**
 *
 * CreateTime: 18/1/22  11:40
 * @author 郑炯
 */
open class Food

open class Fruit : Food()

class Apple : Fruit()

class Plate1<out T>(private var item: T?) {

    /**
     * 因为T前面加了out,也就是泛型协变, (上边界通配符),
     * 相当于java当中的<? extends T>, 所以不能做set操作,只能有get操作.
     */
    /*fun set(t: T?){
        this.item = t
    }*/

    fun get(): T? {
        return item
    }
}


class Plate2<in T>(private var item: T?) {
    fun set(t: T?) {
        this.item = t
    }

    /**
     * 因为T前面加了in, 也就是泛型逆变, (下边界通配符),
     * 相当于java当中的<? super T>, 所以不能做get操作,只能有set操作.
     */
    /*fun get(): T? {
        return item
    }*/
}

class Plate3<out T> {
    private var item: T? = null
    /**
     * 因为T前面加了out,也就是泛型协变, (上边界通配符),
     * 相当于java当中的<? extends T>, 所以不能做set操作,只能有get操作.
     */
    /*fun set(t: T?){
        this.item = t
    }*/

    fun get(): T? {
        return item
    }
}

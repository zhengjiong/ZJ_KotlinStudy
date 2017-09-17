package com.zj.example.kotlin.basicsknowledge

/**
 * Created by zhengjiong
 * date: 2017/9/17 17:36
 */


fun main(vararg args: String) {

    var abc = "abc"

    println(abc.a)

    abc.b = 5
    println(abc.b)
}

/**
 *
 * 和接口属性一样, 扩展属性这样写会提示报错:
 * Extension property must have accessors or be abstract
 * 所以
 */
//val String.a :Int
/**
 * val可以不能加set方法因为是final
 */
val String.a: Int
    get() = this.length

/**
 * 和接口属性一样,扩展属性var必须加get和set方法不然会报错:
 *  property must be initial
 */
var String.b: Int
    /**
     * Int = 0不能在这里赋值,编译器会报错: extension property cannot be initiald because it has no backing field,
     * 只能使用set方法, set方法也没有任何意义一个空的实现即可
     */
    get() = this.length
    set(value) {
        //因为和接口属性一样都没有backing field, set中不能写field, 所以没有任何意义
    }

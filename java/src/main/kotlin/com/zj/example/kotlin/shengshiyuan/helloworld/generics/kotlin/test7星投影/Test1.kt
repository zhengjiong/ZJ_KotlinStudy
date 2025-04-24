package com.zj.example.kotlin.shengshiyuan.helloworld.generics.kotlin.test7星投影

/**
 * 星投影
 *
 * Created by zhengjiong
 * date: 2018/2/26 21:00
 */

/**
 * star projection(星投影)
 *
 * List<*> 等价于 var list2: List<out Any>
 *
 * 1.Star<out T>: 如果T的上界是TUpper, 那么Star<*>就相当于Star<out TUpper?>, 这表示当T的类型未知时,你
 * 可以从Star<*>当中安全的读取TUpper类型的值.
 *
 * 2.Star<in T>: Star<*>就相当于Star<in Nothing>, 这表示你无法向其中写入任何值
 *
 * 3.Star<T>: 如果T的上界为TUpper, 那么Star<*>就相当于读取时的Star<out TUpper?>以及
 * 写入时的Star<in Nothing>
 *
 */

class Star1<out T>(private val t: T) {
    fun getValue(): T {
        return t
    }
}

class Star2<in T> {
    fun setValue(t: T) {
    }
}

class Star3<T>(private var t: T) {
    fun getValue(): T {
        return t
    }

    fun setValue(t: T) {
        this.t = t
    }
}


fun main(vararg args: String) {
    val star1 = Star1<Number>(1)
    val star2: Star1<*> = star1     //Star1<*>相当于Star1<out Number>
    star2.getValue()    //success, 看上面的结论1

    val star3 = Star2<String>()
    val star4: Star2<*> = star3     //Star2<*>等价于Star2<in Nothing>
    //star4.setValue("abc")   //error, 看上面结论2

    val star5 = Star3<String>("star5")
    val star6: Star3<*> = star5 //等价于 Star3<out String>

    star6.getValue()    //success, 看上面结论3
    //star6.setValue("star6") //error, 看上面结论3

    val list:MutableList<*> = mutableListOf("a", "b", "c")
    println(list[0])    //success, 看上面结论3

    //list[0] = "d"   //error, 看上面结论3
}
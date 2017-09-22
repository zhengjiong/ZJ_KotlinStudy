package com.zj.example.kotlin.basicsknowledge

/**
 * Created by zhengjiong
 * date: 2017/9/21 21:26
 */


fun main(args: Array<String>) {
    var outter = Outter()

    //默认是静态内部类
    var inner = Outter.Inner()

    //Inner2是非静态内部类
    var inner2 = Outter().Inner2()
}

class Outter {
    val a: Int = 0
    val b: Int = 0

    /**
     * kotlin中的内部类默认就是静态的, 相当于java中的static内部类
     */
    class Inner {
        fun print() {
            //println(a) //这样是错误的,静态内部类没有持有外部类的引用!
        }
    }


    /**
     * 加了inner就非静态内部类,内部类是持有外部类的引用的
     */
    inner class Inner2 {
        val b: Int = 0
        fun print() {
            /**
             * 完整的写法是这样
             */
            println(this@Outter.a)

            /**
             * 如果没有名字冲突的情况下,可以直接用a,比如b就不能这样写
             * 因为外部类和内部类都有一个b
             */
            println(a)

            println(this@Inner2.b)
            println(this@Outter.b)
        }
    }
}
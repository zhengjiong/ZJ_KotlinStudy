package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 18/3/5  13:12
 * @author 郑炯
 */

/**
 * 内部类(Innter Class)
 *
 * 关于嵌套类和内部类之间的区别和联系:
 *
 * 1.嵌套类:对应于Java的静态内部类(即有static关键字修饰的内部类), 只要在一个类的内部定义了另外一个类,
 * 那么这个类就叫做嵌套类,相当于Java当中有static关键字修饰的内部类.
 *
 * 2.内部类:对应于Java中的非静态内部类(即没有static关键字修饰的内部类), 使用inner关键字在一个类的内部所定义的
 * 另外一个类就叫做内部类,相当于java中没有static关键字修饰的内部类.
 */
class OuterClass2 {

    private var str = "OuterClass2"

    inner class InnerClass2 {

        fun innerFun() {
            //内部类可以访问外部类中的成员变量,因为内部类持有外部类的引用
            println(this@OuterClass2.str)
        }
    }
}

fun main(vararg args: String) {
    val outer = OuterClass2()
    val inner = outer.InnerClass2()

    //success, 输出:OuterClass2
    inner.innerFun()
}
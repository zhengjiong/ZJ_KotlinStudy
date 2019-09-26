package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2017/12/3 22:01
 */

/**
 * 延迟初始化属性
 *
 * Kotlin要求非空类型的属性必须要在构造方法中进行初始化
 * 有时,这种要求不太方便,比如可以通过依赖注入或是单元测试情况下进行属性的赋值.
 *
 * 通过lateinit关键字标识属性为延迟初始化,需要满足如下3个条件:
 * 1.lateinit只能用在类体中声明的var属性上,不能用在primary constructor声明的属性上
 * 2.属性不能拥有自定义的setter与getter
 * 3.属性类型需要为非空, 且不能是原生数据类型(Int, Float,Long)
 */
fun main(args: Array<String>) {
    var theClass = HelloKotlin17_lateinit.TheClass()
    theClass.init()
    theClass.println()
}

class HelloKotlin17_lateinit {
    class TheClass {

        //使用lateinit后,编译和创建对象的时候kotlin不会检查是否已经赋了初值, 只有使用的时候才会检查
        lateinit var name: String

        fun init() {
            this.name = "zhangsan"
        }

        fun println() {
            println(this.name)
        }
    }
}
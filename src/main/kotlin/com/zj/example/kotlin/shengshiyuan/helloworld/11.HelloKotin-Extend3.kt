package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2017/11/12 20:25
 */

//属性重写

class HelloKotlin_Extend3 {

    open class Parent1 {
        //如果需要被重写必须加open
        open val name: String = "parent"
    }

    class Child : Parent1() {
        override val name: String = "child"
    }

    //在构造方法中重写属性
    open class Chil2(override val name: String) : Parent1() {

    }

    open class Parent2 {
        open fun method() {
            println("parent2 method")
        }

        open val name: String get() = "parent2"
    }

    class Child2 : Parent2() {
        override fun method() {
            super.method()
            println("child2 method")
        }

        override val name: String get() = super.name + "child2"
    }

    open class Parent3 {
        open fun method() {
            println("parent3 method")
        }

        open val name: String get() = "parent3"
    }

    class Child3 : Parent3() {
        override fun method() {
            super.method()
            println("child3 method")
        }

        /**
         * 1.val 可以 override val
         * 2.var 可以 override val
         * 3.val 无法 override var
         *
         * 本质上, val相当于get方法, var相当于get和set方法
         */
        override var name: String
            get() = "child3"
            set(value) {}

    }

    interface Interface3 {
        var x: Int
        var name: String
    }

    class Child3_1 : Interface3 {
        override var x: Int
            get() = 0
            set(value) {}

        override var name: String
            get() = ""
            set(value) {
            }
    }

    abstract class Parent4 {
        abstract val name: String
    }


    class Child4(override val name: String) : Parent4() {

    }

    class Child5 : Parent4() {
        override val name: String
            get() {
                return "child5"
            }

    }
}
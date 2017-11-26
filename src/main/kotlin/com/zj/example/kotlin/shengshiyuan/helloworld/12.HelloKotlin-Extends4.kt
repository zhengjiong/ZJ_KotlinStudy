package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * java8之前接口之后声明没有实现,但是从java8开始,
 * 接口里面是可以拥有具体的方法实现的(需要在方法前加default关键字, 也叫默认方法)
 *
 * Created by zhengjiong
 * date: 2017/11/26 17:37
 */

class HelloKotlin_Extends4 {

    /*-------------------------demo1, 接口也具有和java8类似的实现方法----------------------------*/
    fun main(array: Array<String>) {

    }

    interface A1 {
        fun method1() {
            println("A")
        }
    }

    open class B1 {
        fun method2() {
            println("B")
        }
    }

    class C1 : A1, B1() {

    }


    /*--------------------------demo2---------------------------*/
    interface A2 {
        fun method() {
            println("A")
        }
    }

    open class B2 {
        open fun method() {
            println("B")
        }
    }

    /**
     * A2和B2中的method方法名想同, C就分不清继承的是哪一个方法,
     * 所以必须用override重写该方法来明确的告诉编译器到底使用哪一个方法
     */
    class C : A2, B2() {
        override fun method() {
            println("C")
            super<A2>.method()//调用接口A2中的method
            super<B2>.method()//调用类B2中的method
        }
    }
}
package com.zj.example.kotlin.basicsknowledge

/**
 * Created by zhengjiong
 * date: 2017/9/16 13:22
 */

fun main(vararg args: String) {
    var impl = IterfaceExample2.Impl(1)
    println(impl.test())
}

class IterfaceExample2 {
    open class AbstractA {
        open fun test(): Int = 1
        //上面的简写相当于这样:
        /*open fun test1(): Int {
            return 1
        }*/
    }

    interface A {
        //接口有一个默认实现
        fun test(): Int = 2
    }

    interface B {
        fun test(): Int = 3
    }

    /**
     * 处理接口方法冲突的example
     */
    class Impl(var x: Int) : AbstractA(), A, B {
        override fun test(): Int {
            when {
                x == 0 -> {
                    //当x=0的时候,调用A接口中定义的test方法
                    return super<A>.test()
                }
                x == 1 -> {
                    return super<B>.test()
                }
                else -> {
                    return super<AbstractA>.test()
                }
            }
        }

    }
}

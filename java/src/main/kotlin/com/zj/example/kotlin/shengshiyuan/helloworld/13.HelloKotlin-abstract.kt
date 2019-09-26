package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2017/11/26 19:48
 */

class HelloKotlin19 {
    open class BaseClass {
        open fun method() {

        }
    }

    /**
     * 子类是一个抽象类, 子类这个抽象类里面的方法可以用一个抽象方法来override父类
     * 当中的一个具体方法
     */
    abstract class ChildClass : BaseClass() {
        override abstract fun method()
    }
}
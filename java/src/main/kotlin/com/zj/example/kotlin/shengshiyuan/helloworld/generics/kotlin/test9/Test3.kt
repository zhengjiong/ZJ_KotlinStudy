package com.zj.example.kotlin.shengshiyuan.helloworld.generics.kotlin.test9

/**
 * Created by zhengjiong
 * date: 2018/5/21 22:16
 */

open class Test3<out T : Number> {
    internal open val t: T? = null
}

class Test4<out T : Number> : Test3<T>(){
    internal override val t: T? = null
}
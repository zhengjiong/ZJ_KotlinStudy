package com.zj.example.kotlin.shengshiyuan.helloworld

import kotlin.properties.Delegates

/**
 *
 * CreateTime: 18/3/21  10:08
 * @author 郑炯
 */


//6.局部委托属性
//你可以将局部变量声明为委托属性。 例如，你可以使一个局部变量惰性初始化：

class HelloKotlin41 {

    class Foo {
        var notNullBar: String by Delegates.notNull()

        fun test(){

        }
    }

    fun example(computeFoo: () -> Foo) {

        //局部委托属性
        val memoizedFoo by lazy(computeFoo)

        val someCondition = true

        if (someCondition) {
            //memoizedFoo 变量只会在第一次访问时计算。 如果 someCondition 失败，那么该变量根本不会计算。
            memoizedFoo.test()
        }
    }
}
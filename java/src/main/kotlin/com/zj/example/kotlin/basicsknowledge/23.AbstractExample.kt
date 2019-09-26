package com.zj.example.kotlin.basicsknowledge

/**
 * Created by zhengjiong
 * date: 2017/9/15 11:37
 */

/**
 * 如果不是abstract, C类要继承B需要C是open的,
 * 如果是abstract就不需要加open
 */
private abstract class B{
    /**
     * plus必须要是open的, 才可以被重写
     */
    open fun plus(){

    }

    /**
     * abstract不需要加open就可以被重写
     */
    abstract fun sum()
}

/**
 * 因为B有一个默认构造函数, 所以B后面需要加括号()
 */
private class C: B() {

    override fun plus(){

    }

    override fun sum() {

    }
}

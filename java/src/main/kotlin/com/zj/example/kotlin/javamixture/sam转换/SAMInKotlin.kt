package com.zj.example.kotlin.javamixture.sam转换

/**
 * Created by zhengjiong
 * date: 2017/10/2 10:01
 */

/**
 * 类型别名, 定义一个Runnable, 类型为() -> Unit,
 * 这里必须用Runnable, 不能使用其他名字, 必须和接口名相同.
 * 只能给kotlin使用, java中并不能使用
 */
typealias Runnable = () -> Unit

class SAMInKotlin {
    fun addTask(runnable: Runnable) {

    }
}
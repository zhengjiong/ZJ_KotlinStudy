package com.zj.example.kotlin.shengshiyuan.helloworld.generics.kotlin.test7

/**
 * Created by zhengjiong
 * date: 2018/2/26 21:00
 */

/**
 * star projection(星投影)
 *
 * 1.Star<out T>: 如果T的上界是TUpper, 那么Star<*>就相当于Star<out>, 这表示当T的类型未知时,你
 * 可以从Star<*>当中安全的读取TUpper类型的值.
 *
 * 2.Star<in T>: Star<*>就相当于Star<in Nothing>, 这表示你无法向其中写入任何值
 *
 * 3.Star<T>: 如果T的上界为TUpper, 那么Star<*>就相当于读取时的Star<out TUpper>以及
 * 写入时的Star<in Nothing>
 *
 */
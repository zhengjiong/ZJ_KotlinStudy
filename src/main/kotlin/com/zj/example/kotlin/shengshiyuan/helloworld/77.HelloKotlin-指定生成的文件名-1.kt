//这样生成的class文件名就会变为:HelloKotlin76.class,但是会和76.HelloKotlin-指定生成的文件名-1.kt中定义的文件名想同,编译会出问题!
// 要解决这个问题就需要加:@file: JvmMultifileClass,两边文件都需要加上!这样就会合并两边的方法和变量到同一个文件中.

@file: JvmName("HelloKotlin76")
@file: JvmMultifileClass

package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2018/10/9 21:43
 */

fun test12() {

}

var property2 = "prperty"
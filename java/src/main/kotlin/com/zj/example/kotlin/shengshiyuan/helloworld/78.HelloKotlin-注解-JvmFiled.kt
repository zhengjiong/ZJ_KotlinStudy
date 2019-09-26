package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2018/10/9 22:07
 */

class HelloKotlin78 {
    var name = "zhangsan"

    /**
     * 使用@JvmField注解时,表示它是一个实例字段(instance field),Kotlin编译器在处理的时候,
     * 将不会给这个字段生成getter/setter方法
     */
    @JvmField
    var age: Int = 10
}
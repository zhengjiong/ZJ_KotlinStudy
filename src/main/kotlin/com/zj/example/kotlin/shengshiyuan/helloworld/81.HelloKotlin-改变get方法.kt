package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * JvmName改变get方法名
 * Created by zhengjiong
 * date: 2019/5/15 22:31
 */

class HelloKotlin81 {
    class Demo1 {
        val a: Int
            @JvmName(name = "getValue")
            get() = 20

        /**
         * 这里如果有一个方法和kotlin默认生成的方法重名, 就会报错, 可以使用@JvmName注解改变生成的get方法
         */
        fun getA(): Int {
            return 1
        }
    }

    class Demo2 {
        /**
         * 也可以把a定义为private的, 这样就不会生成get方法,也就不会方法重复
         */
        private val a: Int = 20


        /**
         * 这里如果
         */
        fun getA(): Int {
            return 1
        }
    }
}

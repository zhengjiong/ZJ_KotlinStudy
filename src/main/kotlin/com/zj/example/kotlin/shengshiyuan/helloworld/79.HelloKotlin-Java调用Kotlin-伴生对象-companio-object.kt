package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2018/10/9 22:17
 */

class HelloKotlin79 {
    companion object {

        /**
         * 会在HelloKotlin79类中生成一个private静态变量:
         * private static String name = "zhangsan";
         */
        var name = "zhangsan"

        /**
         * 翻译后发现@JvmField和使用 const val, 效果相同,前提是使用val变量.
         * 如果使用var, 就不是final的.
         *
         * 反编译结果:
         * public static final int age = 20;
         *
         * 反编译后发现使用@JvmField后, 会在HelloKotlin79中生成一个静态变量,
         * 该变量是存在于HelloKotlin79, 而不是存在于HelloKotlin79.Companion这个伴生对象中
         */
        @JvmField
        val age = 20

        /**
         * const 必须配合val使用,不能使用var.
         *
         * 翻译后发现@JvmField和使用 const val, 效果相同,前提是使用val变量.
         * 如果使用var, 就不是final的.
         *
         *
         * 反编译结果:
         * public static final int age = 20;
         *
         * 反编译后发现使用@JvmField后, 会在HelloKotlin79中生成一个静态变量,
         * 该变量是存在于HelloKotlin79, 而不是存在于HelloKotlin79.Companion这个伴生对象中
         */
        const val age2 = 20

        /**
         * 会在HelloKotlin79类中生成一个private final的静态变量:
         * private static final String name = "zhangsan";
         */
        val age3 = 30

        /**
         * 会在Componion中生成一个方法:
         * public final void test1()
         */
        fun test1() {

        }

        /**
         * 会在Componion中生成一个方法:
         * @JvmStatic
         * public final void test2()
         *
         * 并且还会在HelloKotlin79中生成一个方法:
         * @JvmStatic
         * public static final void test2() {
         *     Companion.test2();
         * }
         */
        @JvmStatic
        fun test2() {

        }
    }
}
package com.zj.example.kotlin.shengshiyuan.helloworld


class HelloKotlin113{
    fun test1(){
        val aa1: String.(String.() -> Unit) -> String = String::apply
        val aa2: (String, String.() -> Unit) -> String = String::apply
        val aa3: (String, (String) -> Unit) -> String = String::apply
        val bb1: String.(String.() -> String) -> String = String::let
        val bb2: (String, String.() -> String) -> String = String::let
        val bb3: (String, (String) -> String) -> String = String::let

        var args: Array<Int> = arrayOf(1, 2, 3)
        args.forEach(::println)


        val cc1 = Array<Int>::forEach
        val cc2: Array<Int>.((Int) -> Unit) -> Unit = Array<Int>::forEach
        val cc3: (Array<Int>, (Int) -> Unit) -> Unit = Array<Int>::forEach

        cc2(args, ::println)

        val cc4: ((Int) -> Unit) -> Unit = args::forEach
        val cc5: (Int.() -> Unit) -> Unit = args::forEach

        cc4(::println)
    }
    public inline fun <T> T.apply2(block: T.() -> Unit): T {
        block()
        return this
    }

    public inline fun <T> apply3(t:T, block: T.() -> Unit): T {
        block(t)
        return t
    }

    public inline fun <T, R> T.let1(block: (T) -> R): R {
        return block(this)
    }

    public inline fun <T> Array<out T>.forEach2(action: (T) -> Unit): Unit {
        for (element in this) action(element)
    }
}
package com.zj.example.kotlin.advancefunction

import kotlin.contracts.ExperimentalContracts
import kotlin.contracts.InvocationKind
import kotlin.contracts.contract

/**
 * contract 的用途：
 * 解决编译器无法推断的复杂场景（如隐藏逻辑、跨模块代码），或为未来优化提供保证。
 *
 * 总结：contract 的核心作用
 * 1.消除编译器的保守警告：
 * 当函数逻辑对编译器不透明时（如跨模块调用或复杂控制流），contract 明确告诉编译器：“这个 lambda 一定会被调用”，从而避免误报。
 * 2.优化智能推断：
 * 例如，标准库的 also/apply/run 通过 contract 让调用方的代码更简洁（避免 !! 或冗余检查）。
 * 3.边界情况保障：
 * 在极端场景（如内联函数 + 嵌套 lambda）中，contract 能帮助编译器生成更准确的字节码。
 *
 *
 * CreateTime:2025/4/26 13:19
 * @author zhengjiong
 */

fun main(args:Array<String>){

}

class Contract{
    // 标准库的 run 函数有 contract
    fun test6() {
        var s: String
        run { s = "OK" }  // 合法，因为 run 的 contract 保证 lambda 会被调用
        println(s)        // 可以安全读取 s
    }

    // 自定义无 contract 的函数
    @OptIn(ExperimentalContracts::class)
    fun myRun(block: () -> Unit) {
        /*contract {
            callsInPlace(block, InvocationKind.EXACTLY_ONCE)
        }*/
        // 编译器不知道这里是否会调用 block, 所以必须加上contract让编译器知道
        block()  // 实现和 run 一样，但无 contract
    }

    fun test7() {
        var s: String
        myRun {
            s = "OK"
        }
        /**
         * 无 contract编译器会报错，因为无法确定 s 是否被初始化。
         * 如果 myRun 声明了 callsInPlace(block, EXACTLY_ONCE)，编译器会信任 s 一定被初始化。
         */
        //println(s)          // 报错  Variable 's' must be initialized
    }

    fun test8() {
        var s: String
        run { s = "OK" }
        println(s)
    }


    //@OptIn(ExperimentalContracts::class)
    fun mysteryFunction(block: (String) -> Unit) {
        /*contract {
            callsInPlace(block, InvocationKind.EXACTLY_ONCE)
        }*/

        // 编译器不知道这里是否会调用 block
        //block("mysteryFunction")
    }

    fun test() {
        var s: String
        //如果 mysteryFunction 声明了 callsInPlace(block, EXACTLY_ONCE)，编译器会信任 s 一定被初始化。
        mysteryFunction { s = it }
        //println(s)     // 报错  Variable 's' must be initialized
    }
}
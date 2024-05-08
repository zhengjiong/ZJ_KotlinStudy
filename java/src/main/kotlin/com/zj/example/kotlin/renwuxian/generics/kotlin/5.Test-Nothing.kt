package com.zj.example.kotlin.renwuxian.generics.kotlin

/**
 * CreateTime:2024/5/7 14:24
 * @author zhengjiong
 */

class NothingDemoGenerics<T> {

}

class NothingDemo {
    fun test1() {
        val emptyList = mutableListOf<Nothing>()

        var emptyList1: MutableList<out NothingDemo> = emptyList
    }

    fun test2() {
        var nothing1: NothingDemoGenerics<Nothing> = NothingDemoGenerics()
        val test2Obj: NothingDemoGenerics<out String> = nothing1
    }

    fun test3() {
        val emptySet: Set<Nothing> = setOf()
        val emptyNothingDemo: Set<NothingDemo> = emptySet

        val emptyList: List<Nothing> = listOf()
        val emptyListNothingDemo: List<Nothing> = emptyList
    }

    /**
     * nothing是任何类型的子类型
     */
    fun test4() {
        val nothing: Nothing = throw RuntimeException("")
        val nothing2: String = throw RuntimeException("")
    }

    fun test5() {
        //public inline fun TODO(reason: String): Nothing = throw NotImplementedError("An operation is not implemented: $reason")
        val nothing: String = TODO("test5")

    }

    fun test6(first: String, second: String) {
        val name = if (first == "z" && second == "j") {
            "zj"
        } else {
            return //语法层面的返回值类型为Nothing, 赋值给name
        }
        println("zj")
    }
}
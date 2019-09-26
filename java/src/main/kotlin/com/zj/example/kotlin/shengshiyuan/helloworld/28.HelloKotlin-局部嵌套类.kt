package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 18/3/5  13:22
 * @author 郑炯
 */


fun main(vararg args: String) {

    /**
     * 局部嵌套类: 可以定义在方法内部.
     */
    class LocalNestedClass {
        val name = "localNestedClass"
    }

    val localNested = LocalNestedClass()
    println(localNested.name)
}

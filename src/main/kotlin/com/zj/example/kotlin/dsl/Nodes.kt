package com.zj.example.kotlin.dsl

/**
 * Created by zhengjiong
 * date: 2017/10/1 11:42
 */

/**
 * 这里必须用Tag.(), 给Tag加一个扩展函数, 然后这个函数的执行环境才在Tag的作用域当中,
 * 这样才能使用Tag中定义的这个扩展函数:operator fun String.invoke(value: String)
 *
 */
fun html(block: Tag.() -> Unit): Tag {
    /**
     * 1.完整写法
     */
    /*return Tag("html").apply {
        block.invoke(this)
    }*/


    /**
     * 2.用reference写法
     */
    //return Tag("html").apply(block::invoke)


    /**
     * 3.因为apply传入的参数类型和block一模一样所以可以直接用block
     */
    return Tag("html").apply(block)

}

class StringNode(val content: String) : Node {
    override fun render(): String = content
}

class Head : Tag("head")

class Body : Tag("body") {
    var id by MapDelegate(properties)

    //class是关键字不能直接使用两边要加上`
    var `class` by MapDelegate(properties)
}


fun Tag.head(block: Head.() -> Unit) {
    //tag中定义了plus方法
    this + Head().apply(block)
}

fun Tag.body(block: Body.() -> Unit) {
    this + Body().apply(block)
}
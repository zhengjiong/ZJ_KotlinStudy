package com.zj.example.kotlin.basicsknowledge

/**
 *
 * CreateTime: 17/9/13  09:03
 * @author 郑炯
 */

fun main(args: Array<String>) {
    var example = GetSetExample()

    /**
     * 输出:
     * get a = 0
     * 0
     * 执行example.a 将会默认执行a的get方法
     */
    println(example.a)

    /**
     * 输出:
     * set a = 1
     *
     * 这里也会more执行a的set方法
     */
    example.a = 1
}

class GetSetExample {
    var a = 0//默认是public的
        get() {
            println("get a = " + field)
            return field
        }

        set(value) {
            println("set a = " + value)
            field = value
        }

    var b = 0
        //如果set方法不想修改其内部实现, 只想修改访问权限可以这样写, get同理
        protected set


}
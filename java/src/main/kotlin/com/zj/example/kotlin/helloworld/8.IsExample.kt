package com.zj.example.kotlin.helloworld

/**
智能类型推测

判断一个对象是否为一个类的实例，可以使用is关键字
与 Java 中的instanceof关键字类似，但在 Kotlin 中如果已经确定了一个对象的类型，可以在接下来的代码块中直接作为这个确定类型使用。
 * CreateTime: 17/9/6  14:10
 * @author 郑炯
 */


fun main(args: Array<String>) {
    //输出3
    println(getStringLength("123"))

    //输出null
    println(getStringLength(123))
}

/**
 * 后面的: Int代表返回值为Int类型
 * 最后的?代表可以返回null, 不然return null会报错
 */
fun getStringLength(args: Any): Int? {
    if (args is String) {
        return args.length
    }

    //同时还可以使用!is, 来取反
    if (args !is String) {
    }

    return null
}

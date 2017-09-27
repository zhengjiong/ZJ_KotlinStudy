package com.zj.example.kotlin.advancefunction

/**
 *
 * CreateTime: 17/9/27  17:34
 * @author 郑炯
 */


fun main(vararg args: String) {
    var obj1 = AdvanceFunctionTest2()

    obj1.test1()
}

class AdvanceFunctionTest2 {
    fun test1() {
        var arr1 = arrayListOf("a", "", "b", "c", "")

        /**
         * filter传入的参数类型是: predicate: (T) -> Boolean,
         * 但是isNotEmpty方法的类型是()-> Boolean,和filter并不匹配,但是为什么也可以传呢?
         * 答案: isNotEmpty是一个扩展方法, 相当于默认传递了一个参数, 参数类型就是String类型, 所以可以传入.
         *
         */
        arr1.filter(String::isNotEmpty)

        arr1.filter(PdfPrinter3()::println1)

        arr1.filter(PdfPrinter3::println2)
    }
}

fun PdfPrinter3.println2(args:Any): Boolean {
    return true
}

class PdfPrinter3 {
    fun println1(args: Any): Boolean {
        return true
    }
}
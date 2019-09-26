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
        //arr1类型为Arraylist<String>
        var arr1 = arrayListOf("a", "", "b", "c", "")

        //arr2类型为Arraylist<Char>
        var arr2 = arrayListOf('a', 'b', 'C')

        //arr3类型为Arraylist<PdfPrinter3>
        var arr3 = arrayListOf(PdfPrinter3(), PdfPrinter3(), PdfPrinter3())

        /**
         * filter传入的参数类型是: predicate: (String) -> Boolean,
         * 但是isNotEmpty方法的类型是()-> Boolean,和filter并不匹配,但是为什么也可以传呢?
         * 答案: String::isNotEmpty这种调用方法(类名.方法), 相当于默认传递了一个参数, 参数类型就是类名的类型, 所以可以传入.
         * (具体为什么看:1.高阶函数)
         */
        arr1.filter(String::isNotEmpty)

        arr2.filter(Char::isUpperCase)

        /**
         * 用PdfPrinter3的实例来获取println1方法,println1方法的参数类型和filter一致
         */
        arr1.filter(PdfPrinter3()::println1)

        /**
         * 重要:
         * 1.PdfPrinter3::println2获取到的函数类型为: (PdfPrinter3) -> Boolean
         * 2.filter要求传递的函数类型为(T) -> Boolean, 可以推到出T为PdfPrinter3所以
         * filter传入的参数类型为:(PdfPrinter3) -> Boolean,所以和PdfPrinter3::println2相匹配!
         *
         */
        arr3.filter(PdfPrinter3::println2)
        arr3.filter(PdfPrinter3::println3)



        println(PdfPrinter3::println2 is Function1<*, *>);//true
        println(PdfPrinter3::println3 is Function1<*, *>);//true
    }
}

/**
 * 给PdfPrinter3扩展一个方法println2, 默认会传递一个PdfPrinter3对象作为参数,
 * 该函数的类型为: (PdfPrinter3) -> Boolean
 * println(PdfPrinter3::println2 is Function1<*, *>);//输出:true
 */
fun PdfPrinter3.println3(): Boolean {
    return true
}

class PdfPrinter3 {
    fun println1(args: Any): Boolean {
        return true
    }

    fun println2(): Boolean {
        return true
    }
}
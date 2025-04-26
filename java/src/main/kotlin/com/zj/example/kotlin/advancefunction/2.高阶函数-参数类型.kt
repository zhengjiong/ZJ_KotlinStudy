package com.zj.example.kotlin.advancefunction

/**
 * 有3种引用函数的方式:
 *
 * 1.包级函数直接使用::, 比如::println
 *
 * 2.扩展函数引用, 比如String::isNotEmpty
 *
 * 3.实例额函数引用, 比如PdfPrinter()::println
 *
 * Created by zhengjiong
 * date: 2017/9/23 8:43
 */

fun main(vararg args: String) {

    /**
     * prinln是包级函数不需要加前面的类名
     */
    args.forEach(::println)

    /**
     * 重要:
     * 1.isNotEmpty是String的扩展函数,不是包级函数所以需要加String类名,
     * 2.filter的参数类型是fun CharSequence.isNotEmpty(): Boolean,
     * 而isNotEmpty的参数类型是(): Boolean, 和filter的参数类型并不一样,
     * 那为什么也可以这样传递呢?原因就是CharSequence.isNotEmpty()这种扩展
     * 方法形式的调用相当于传递了他的实例本身(具体为什么看:1.高阶函数), 也就是CharSequence也作为第一个
     * 参数传递了进去,相当于是这样的: fun isNotEmpty(c:CharSequence): Boolean
     * 所以参数就匹配上了!
     */
    args.filter(String::isNotEmpty)
    args.filter(String::isNotEmpty2)
    //args.filter(String::isNotEmpty3)//报错, 具体看isNotEmpty3方法
    args.filter(String::isNullOrBlank)

    /**
     * 重要:
     * 要使用实例来调用, 这样是错误的,
     */
    //args.forEach (PdfPrinter::println)

    //args.forEach (PdfPrinter::println2)//报错原因不明(已找到原因看2.高阶函数-参数类型.kt), 应该还是要使用实例来调用才行 ,看PdfPrinter.println2


    /**
     * 这里需要用PdfPrinter的实例去调用println
     */
    //args.forEach (PdfPrinter::println)
    args.forEach(PdfPrinter()::println)

    //2025年4月25日18:18:38补充
    val p1: (Any?) -> Unit = PdfPrinter()::println
    val p2: (PdfPrinter, Any?) -> Unit = PdfPrinter::println
    val p3: PdfPrinter.(Any?) -> Unit = PdfPrinter::println
}

/**
 * 扩展函数,相当于传递了一个自身实例的参数,
 * 相当于这样:
 * fun isNotEmpty2(c:CharSequence): Boolean = c.length > 0
 */
fun String.isNotEmpty2(): Boolean = length > 0

/**
 * 这样相当于是两个参数, 一个字符串本身, 一个b:Int参数, 所以上面要报错
 */
fun String.isNotEmpty3(b:Int): Boolean = length > 0

/**
 * 这样写上面46行也要报错, 原因不明, 应该还是要使用实例来调用才行
 */
fun PdfPrinter.println2(): Unit = println("")

class PdfPrinter {
    fun println(any: Any?) {
        //这里要调用kotlin的println方法, 不然会调用同名的自身println
        kotlin.io.println(any)
    }
}

class PdfPrinter2 {
    val length = 0

    fun println(any: Any?) {
        //这里要调用kotlin的println方法, 不然会调用同名的自身println
        kotlin.io.println(any)
    }
}
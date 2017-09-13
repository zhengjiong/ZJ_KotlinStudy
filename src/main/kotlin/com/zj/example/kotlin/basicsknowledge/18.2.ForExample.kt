package com.zj.example.kotlin.basicsknowledge

/**
 * 自己实现iterator方法来遍历任意对象
 *
 * CreateTime: 17/9/13  16:44
 * @author 郑炯
 */


fun main(args: Array<String>) {
    var arrayOfInt = arrayOf(1, 2, 3)

    var o = ForExample3(arrayOfInt)

    /**
     * 只要o对象实现了iterator方法, 就可以使用in来编译该对象
     */
    for (i in o) {
        println(i)
    }
}

/**
 * 参考系统提供的Array得知如果想要遍历一个class, 需要该class实现下面这个方法
 * public operator fun iterator(): Iterator<T>
 * 然后Iterator需要实现next和hasNext方法
 */
class ForExample3(var args: Array<Int>) {
    operator fun iterator(): MyIterator3 {
        return MyIterator3(args)
    }
}

/**
 * 这里不自己实现Iterator, 继承Iterator来实现
 * 参照系统提供的ArrayIntIterator实现此Iterator
 */
class MyIterator3(var array: Array<Int>) : Iterator<Int> {
    private var index = 0
    override fun hasNext(): Boolean {
        return index < array.size
    }

    override fun next() = try {
        array[index++]
    } catch (e: ArrayIndexOutOfBoundsException) {
        index -= 1; throw NoSuchElementException(e.message)
    }
}
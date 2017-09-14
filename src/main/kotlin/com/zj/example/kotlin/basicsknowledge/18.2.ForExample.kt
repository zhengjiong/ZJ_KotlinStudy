package com.zj.example.kotlin.basicsknowledge

/**
 * 自己实现iterator方法来遍历任意对象
 *
 * 像之前提到的， for 可以对任何提供的迭代器的变量进行迭代，比如：

 * -- 有一个 iterator() 成员函数或扩展函数，其返回类型要
 * -- 有一个 next() 成员函数或扩展函数, 并且
 * -- 有一个返回 Boolean 的 hasNext() 成员函数或扩展函数。
 * 这三个函数都需要标记为运算符.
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
 * 然后Iterator需要实现next和hasNext方法, 如果是继承系统的Iterator就重写next和hasNext方法,
 * 如果不继承就自己实现next和hasNext方法
 *
 * 像之前提到的， for 可以对任何提供的迭代器的变量进行迭代，比如：
 * -- 有一个 iterator() 成员函数或扩展函数，其返回类型要
 * -- 有一个 next() 成员函数或扩展函数, 并且
 * -- 有一个返回 Boolean 的 hasNext() 成员函数或扩展函数。
 * 这三个函数都需要标记为运算符.
 */
class ForExample3(var args: Array<Int>) {
    operator fun iterator(): MyIterator3 {
        return MyIterator3(args)
    }
}

/**
 * 这里不自己实现Iterator, 继承Iterator来实现
 * 参照系统提供的ArrayIntIterator实现此Iterator
 *
 * 也可以不继承Iterator, 只需要把override改为operator就可以了
 * 像之前提到的， for 可以对任何提供的迭代器的变量进行迭代，比如：
 * -- 有一个 iterator() 成员函数或扩展函数，其返回类型要
 * -- 有一个 next() 成员函数或扩展函数, 并且
 * -- 有一个返回 Boolean 的 hasNext() 成员函数或扩展函数。
 * 这三个函数都需要标记为运算符.
 */
class MyIterator3(var array: Array<Int>) : Iterator<Int> {
    private var index = 0
    override fun hasNext(): Boolean {
        return index < array.size
    }

    override fun next() = try {
        array[index++]
    } catch (e: ArrayIndexOutOfBoundsException) {
        index -= 1
        throw NoSuchElementException(e.message)
    }
}
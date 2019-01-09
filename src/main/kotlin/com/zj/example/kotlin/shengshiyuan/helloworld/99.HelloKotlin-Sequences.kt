package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 2019/1/8  18:45
 * @author 郑炯
 */

fun main(args: Array<String>) {
    val demo = `HelloKotlin-Sequences`()
    //demo.test1()
    //demo.test2()
    demo.test3()
}

class `HelloKotlin-Sequences` {

    /**
     * 当你反编译下面代码的时候，你会发现Kotlin编译器会创建三个while循环.其实你可以使用命令式编程方式利用一个
     * 循环就能实现上面相同任务的需求。不幸的是，编译器无法将代码优化到这样的程度。
     *
     * 输出:
     * map
     * map
     * map
     * filter
     * filter
     * filter
     * count
     * count=1
     */
    fun test1() {
        val count = listOf(1, 2, 3)
                .map {
                    println("map")
                    it + 1
                }
                .filter {
                    println("filter")
                    it == 3
                }
                .count {
                    println("count")
                    it == 3
                }

        println("count=$count")
    }

    /**
     * 序列(Sequences) 的秘诀在于它们是共享同一个迭代器(iterator) ---序列允许 map操作 转换一个元素后，
     * 然后立马可以将这个元素传递给 filter操作 ，而不是像集合(lists) 一样等待所有的元素都循环完成了map操作后，
     * 用一个新的集合存储起来，然后又遍历循环从新的集合取出元素完成filter操作。通过减少循环次数，
     * 该序列为我们提供了26％（List为286μs，Sequence为212μs）性能提升
     *
     * 输出:
     * map
     * filter
     * map
     * filter
     * map
     * filter
     * count=0
     */
    fun test2() {
        val count = listOf(1, 2, 3)
                .asSequence()
                .map {
                    println("map")
                    it + 1
                }
                .filter {
                    println("filter")
                    it == 5
                }
                .count {
                    println("count")
                    it == 5
                }
        println("count=$count")
    }

    /**
     * 输出:
     * 什么都不输出
     */
    fun test3() {
        /**
         * 这样其实不是不会执行map和filter中的println, 查看源码可以发现Sequences的map()和filter()方法并不会执行循环操作,
         * 只有当foreach或者count的时候才会执行
         */

        val count = listOf(1, 2, 3)
                .asSequence()
                .map {
                    println("map")
                    it + 1
                }
                .filter {
                    println("filter")
                    it == 5
                }

    }

    /**
     * 使用Sequence后可以提高性能:
     * 当使用接收一个预判断的条件 first or last 方法时候，使用**序列(Sequences)**
     * 会产生一个小的性能提升，如果将它与其他操作符结合使用，它的性能将会得到更大的提升。
     */
    fun test4() {
        listOf(1, 2, 3)
                .asSequence()
                .map { it + 1 }
                .first { it % 100 == 0 }
    }
}
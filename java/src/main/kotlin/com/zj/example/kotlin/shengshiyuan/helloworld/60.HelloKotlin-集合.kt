package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2018/9/25 21:55
 */


//Kotlin严格区分可变集合和不可变集合
// 要清楚的一点是: 我们要能区分开可变集合的只读视图与实际上真正的不可变集合.


fun main(vararg args: String) {
    /**
     * 1.MutableList实现了MutableCollection接口,是一个可变的集合
     */
    val stringList: MutableList<String> = mutableListOf("a", "b", "c")

    /**
     * 2.readOnlyView是上面那个可变集合(stringList)的只读视图
     */
    val readOnlyView: List<String> = stringList

    /**
     * 输出:
     * [a, b, c]
     */
    println(stringList)

    stringList.add("d")

    /**
     * 输出:
     * [a, b, c, d]
     */
    println(readOnlyView)


    println("-----------------")

    /**
     * 3.真正的不可变集合
     */
    val set1: HashSet<String> = hashSetOf("a", "b", "c")
    val realReadOnlyView: List<String> = listOf("a", "b", "c")

    println(set1.size)
    println(realReadOnlyView.size)

    println("-----------------")

    //4.
    //只读类型是协变的(out对应java的extends), 因为它只用于从集合中获取数据, 而不会修改集合中的数据
    val list1: List<String> = listOf("a", "b")
    //下面相当于是List<? extends Object> list2 = new ArrayList<String>()
    val list2: List<Any> = list1

    println("-----------------")

    //5.快照,items2和items4就是一个快照
    //toList是一个扩展方法, 只是复制原集合中的元素, 所以返回的集合就可以确保不会发生变化
    val items = mutableListOf("a", "b", "c")
    //items的快照
    val items2 = items.toList()

    val items3 = arrayListOf("a", "b", "c")
    //items3的快照
    val items4 = items3.toList()

    items.add("d")
    items3.add("d")

    //[a, b, c, d]
    println(items)
    //[a, b, c]
    println(items2)

    //[a, b, c, d]
    println(items3)
    //[a, b, c]
    println(items4)
}

class HelloKotlin60 {

}
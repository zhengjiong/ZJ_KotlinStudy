package com.zj.example.kotlin.shengshiyuan.helloworld

import java.util.HashMap

/**
 *
 *
 Java对于eqauls方法和hashCode方法是这样规定的：

    1.如果两个对象相同(equlas为true)，那么它们的hashCode值一定要相同；

    2.如果两个对象的hashCode相同，它们并不一定相同（这里说的对象相同指的是用eqauls方法比较）。
    如不按要求去做了，会发现相同的对象可以出现在Set集合中，同时，增加新元素的效率会大大下降。

    3.equals()相等的两个对象，hashcode()一定相等；equals()不相等的两个对象，却并不能证明他们的hashcode()不相等。

    换句话说，equals()方法不相等的两个对象，hashcode()有可能相等（我的理解是由于哈希码在生成的时候产生冲突造成的）。
    反过来，hashcode()不等，一定能推出equals()也不等；hashcode()相等，equals()可能相等，也可能不等。

    但需要注意的是，hashCode相同的两个实例，equals方法不一定会返回true。因为hashCode是一种空间映射函数，
    空间大的数据映射至小空间则势必会产生哈希碰撞。

 * CreateTime: 18/5/28  10:36
 * @author 郑炯
 */

fun main(vararg args: String) {
    val p1 = HelloKotlin51.People1("p1")
    val p2 = HelloKotlin51.People1("p1")

    val hashMap1 = HashMap<HelloKotlin51.People1, String>()

    hashMap1.put(p1, "p1")
    hashMap1.put(p2, "p2")


    //输出2
    println(hashMap1.size)


    println("---------------------------------------")

    val p3 = HelloKotlin51.People2("p1")
    val p4 = HelloKotlin51.People2("p1")

    val hashMap2 = HashMap<HelloKotlin51.People2, String>()

    hashMap2.put(p3, "p3")

    /**
     * hashMap加入元素的时候会先执行对象的hashCode方法
     */
    hashMap2.put(p4, "p4")


    /**
     * 假如两个Java对象A和B，A和B相等（eqauls结果为true），但A和B的哈希码不同，
     * 则A和B存入HashMap时的哈希码计算得到的HashMap内部数组位置索引可能不同，
     * 那么A和B很有可能允许同时存入HashMap，显然相等/相同的元素是不允许同时存入HashMap，HashMap不允许存放重复元素。
     */
    //输出1
    println(hashMap2.size)


    println("----------------------------------------")

    val A: Char = 1.toChar()
    val B: Char = 2.toChar()
    val C: Char = 33.toChar()

    val aString = A.toString() + B.toString()
    val bString = C.toString()

    println("aString length: " + aString.length)//2
    println("bString length: " + bString.length)//1
    println("aString equals bString: " + (aString == bString))//false

    //aString和bString的hashCode值一样,两个完全不一样的String对象产生哈希碰撞。
    println("aString hashCode: " + aString.hashCode())//33
    println("bString hashCode: " + bString.hashCode())//33

}

class HelloKotlin51 {
    class People1(val name: String) {

        override fun equals(other: Any?): Boolean {
            println("equals")
            if (this === other) return true
            if (javaClass != other?.javaClass) return false

            other as People1

            if (name != other.name) return false

            return true
        }

        //这里使用默认实现的hashCode方法, 会得到一个内存地址计算出来的散列值,两个对象就会不一样
        override fun hashCode(): Int {
            return super.hashCode()
        }
    }

    class People2(val name: String) {

        override fun equals(other: Any?): Boolean {
            println("equals")
            if (this === other) return true
            if (javaClass != other?.javaClass) return false

            other as People2

            if (name != other.name) return false

            return true
        }

        /**
         * 重写hashCode方法
         */
        override fun hashCode(): Int {
            println("hashCode")
            return name.hashCode()
        }


    }
}
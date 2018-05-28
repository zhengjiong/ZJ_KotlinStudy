package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 18/5/25  09:09
 * @author 郑炯
 */

fun main(vararg args: String) {
    val example = HelloKotlin50()
    example.test1()
}

class HelloKotlin50 {

    class People(val name: String) {

        override fun equals(other: Any?): Boolean {
            return when (other) {
                !is People -> {
                    false
                }
                else -> {
                    this === other || this.name == other.name
                }
            }
        }

        //一般覆盖 equals() 的同时要覆盖 hashCode()，这里就直接套用 Java 写法了：
        override fun hashCode(): Int {
            var result = 17
            result = result * 31 + name.hashCode()
            return result
        }
    }

    fun test1() {
        val a = "a"
        val b = "b"

        /*
            1.kotlin中的equlas等同于java的equals方法
         */
        println(a.equals(b))

        /*

         2.kotlin中的==符号并不等同于java中的==或者equlas方法, 实际上是调用的Intrinsics.areEqual(a, b)方法

            public static boolean areEqual(Object first, Object second) {
                return first == null ? second == null : first.equals(second);
            }

            这就保证了空安全。所以说，我们用 == 操作符时不需要担心空安全，a == b 并不等同于 a.equals(b)，
            而是 a?.equals(b) ?: b == null。
         */
        println(a == b)

        /*
            3.kotlin中的=== 等同于java中的==, 只比较两个对象地址
         */
        println(a === b)

        val people1 = People("张三")
        val people2 = People("李四")


        println(people1.equals(people2))

        /*
            同上面2, Intrinsics.areEqual(people1, people2);
         */
        println(people1 == people2)

        //相当于java的people1 == people2
        println(people1 === people2)

    }
}
package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * 类型擦除:
 * java的泛型只存在于代码编译前, java的泛型没有被存储在字节码当中,编译成字节码后泛型将会被去掉,
 * 这个叫做类型擦除,  java的泛型在字节码的层面上 底层都用的是强制向下类型转换完成的.
 * 比如List<String>, 都是从object类型转换为String类型
 *
 * CreateTime: 2019/5/15  10:48
 * @author 郑炯
 */

fun main(vararg args: String) {
    val demo = HelloKotlin80()
    demo.test1()
}

/**
 * kotlin中的扩展方法, 编译成java后, 会生成一个和要扩展的类型相同类型的带参静态方法:
 *
 * public static final List filterList(List receiver) {
 *      return CollectionsKt.listOf(new String[]{"a,", "b"});
 * }
 */
fun List<String>.filterList(): List<String> {
    return listOf("a,", "b")
}

/**
 * 因为java类型擦除的原因, 所以这里不加注解的话会报错:
 * Platform declaration clash: The following declarations hve the same JVM signature(filterList(Ljava/util/List;)Ljava/util/List;)
 * 代表有两个相同的方法具有相同的参数和返回值!
 *
 * 在java中调用应该使用filterList2方法, kotlin中还是使用filterList
 */
@JvmName(name = "filterList2")
fun List<Int>.filterList(): List<Int> {
    return listOf(1, 2)
}

class HelloKotlin80 {
    fun test1() {


    }

}
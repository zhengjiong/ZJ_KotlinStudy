package com.zj.example.kotlin.shengshiyuan.helloworld.generics.kotlin.test4

/**
 * Created by zhengjiong
 * date: 2018/2/25 20:20
 */

/**
 * Kotlin: 声明处协变;  Java: 使用处协变;
 * 逆变同上;
 * Kotlin中的out关键字叫做variance annotation,因为它是在类型参数声明处所指定的,因此我们
 * 称之为声明处协变(declaration-site variance)。
 *
 * 对于Java来说则是使用处协变(use-site variance), 其中类型通配符使得类型协变成为可能。
 *
 */
/**
下面这种java代码定义的泛型并不叫协变, 只是声明一个T类型的变量是CharSequence的子类, 协变是A<? extends Object>,
class A<T extends CharSequence>{}

下面这种才叫java的使用处协变:
List<? extends ...>

然后java下面这种定义方式是错误的, 因为逆变根本没有这种定义方式:
class A<T extends CharSequence>{} //会直接编译错误
 */


/**
 * 如果泛型类只是将泛型类型作为其方法的输出类型,那么我们就可以使用out(协变).
 *
 * produce(生产者) = output = out
 */
interface Producer<out T> {
    /**
     * 如果一个类里面定义的泛型是协变的话, 那它只能用于方法的返回类型.
     */
    fun produce(): T
}

/**
 * 如果泛型类只是将泛型类型作为其方法的输入类型,那么我们就可以使用in(逆变).
 *
 * consumer(消费者) = input = in
 */
interface Consumer<in T> {
    fun consumer(item: T)
}

/**
 * 如果泛型类同时将泛型类型作为其方法的输入类型与输出类型,那么我们就不能使用out与in来修饰泛型.
 * 这种就叫做不变
 */
interface ProducerConsumer<T> {
    fun produce(): T
    fun consume(t: T)
}
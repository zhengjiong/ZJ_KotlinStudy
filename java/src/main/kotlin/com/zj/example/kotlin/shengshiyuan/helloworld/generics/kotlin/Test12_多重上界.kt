/**
 * 泛型多重上界
 */

interface A {
    val a: String
}

open class B(val b: String)

interface C

open class D(val d: String)


open class Test12<T> where T : A, T : B {

}
open class Test12_2<T> where T : A, T : B, T : C {

}
//编译出错, T不可能同时继承两个类
/*
open class Test12_3<T> where T : B, T : D {

}
*/

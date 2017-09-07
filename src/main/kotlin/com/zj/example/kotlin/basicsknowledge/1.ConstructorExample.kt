package com.zj.example.kotlin.basicsknowledge

/**
 *
 * CreateTime: 17/9/7  13:38
 * @author 郑炯
 */

/**
 * 1.标准构造函数写法
 */
class Person constructor(val name: String){
    fun sayHello(){
        println("hello $name")
    }
}

/**
 * 2.构造函数简写
 */
class Animal(val name: String){
    fun sayHello(){
        println("hello $name")
    }
}

/**
 * 3.在构造函数中声明的参数，它们默认属于类的公有字段，可以直接使用，
 * 如果你不希望别的类访问到这个变量，可以用private修饰。
 */
class Cat(private val name: String){
    fun miao(){
        println("$name 喵")
    }
}

/**
 * 在主构造函数中不能有任何代码实现，如果有额外的代码需要在构造方法中执行，
 * 你需要放到init代码块中执行。同时，在本示例中由于需要更改 name 参数的值，
 * 我们将 val 改为 var,表明 name 参数是一个可改变的参数。
 */
class Dog(){

}
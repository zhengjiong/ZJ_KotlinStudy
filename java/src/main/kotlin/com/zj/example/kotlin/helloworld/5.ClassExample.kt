package com.zj.example.kotlin.helloworld

/**
 *
 * CreateTime: 17/9/6  10:40
 * @author 郑炯
 */

/**
 * 可以不加constructor,
 * 加了open才可以被继承
 *
 */
open class Animal constructor(var name: String, var color: String, var age: Int) {
    fun printName(){
        println("name is $name")
    }
}

/**
 * Cat继承Animal,
 * 参数可以不用写var
 */
class Cat(name: String, color: String, age: Int) : Animal(name, color, age) {

}

/**
 * val: 一次赋值（只读）局部变量
 * var: 可变变量
 */

fun main(args: Array<String>) {
    val dog: Animal = Animal("🐶", "白色", 1)
    dog.printName()

    val cat: Cat = Cat("🐈", "黑色", 2)
    cat.printName()

    /**
     * Kotlin 创建对象的时候并不需要new关键字，而是像调用普通方法一样直接调用构造方法就可以了。
     */
    Cat("猫", "白色", 1).printName()
}
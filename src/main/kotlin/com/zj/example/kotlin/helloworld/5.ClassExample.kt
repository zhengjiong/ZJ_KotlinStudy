package com.zj.example.kotlin.helloworld

/**
 * 可以不加constructor,
 * 加了open才可以被继承
 *
 */
open class Animal constructor(var name: String, var color: String, var age: Int) {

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
    println(dog.name)

    val cat: Cat = Cat("🐈", "黑色", 2)
    println(cat.name)
}
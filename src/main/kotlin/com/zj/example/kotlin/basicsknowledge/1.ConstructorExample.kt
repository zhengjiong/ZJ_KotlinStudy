package com.zj.example.kotlin.basicsknowledge

/**
 * 构造函数example
 * CreateTime: 17/9/7  13:38
 * @author 郑炯
 */

fun main(args: Array<String>){
    val a = Customer("a");
    println(a())
}

/**
 * 1.标准构造函数写法
 */
class Person constructor(val name: String) {
    fun sayHello() {
        println("hello $name")
    }
}

/**
 * 2.构造函数简写
 */
class Animal(val name: String) {
    fun sayHello() {
        println("hello $name")
    }
}

/**
 * 3.在构造函数中声明的参数，它们默认属于类的公有字段，可以直接使用，
 * 如果你不希望别的类访问到这个变量，可以用private修饰。
 */
class Cat(private val name: String) {
    fun miao() {
        println("$name 喵")
    }
}

/**
 * 在主构造函数中不能有任何代码实现，如果有额外的代码需要在构造方法中执行，
 * 你需要放到init代码块中执行。同时，在本示例中由于需要更改 name 参数的值，
 * 我们将 val 改为 var,表明 name 参数是一个可改变的参数。
 */
class Dog(var name: String) {
    init {
        name = "金金"
    }
}

/**
 * 注意主构造函数的参数可以用在初始化块内，也可以用在类的属性初始化声明处：
 */
class Customer(name: String){
    val upperCaseName = name.toUpperCase()
}

/**
 * 类也可以有二级构造函数，需要加前缀 constructor:
 */
class SecondConstructorClass1 {
    constructor(parent: String) {
        println(parent)
    }
}

/**
 * 如果类有主构造函数，每个二级构造函数都要，或直接或间接通过另一个二级构造函数代理主构造函数。
 * 在同一个类中代理另一个构造函数使用 this 关键字：
 */
class SecondConstructorClass2(val name: String) {
    constructor(name: String, age: Int) : this(name) {

    }
}

/**
 * 如果一个非抽象类没有声明构造函数(主构造函数或二级构造函数)，它会产生一个没有参数的构造函数。该构造函数的可见
 * 性是 public 。如果你不想你的类有公共的构造函数，你就得声明一个拥有非默认可见性的空主构造函数：
 */
class ConstructorClass{
}
class PrivateConstructorClass private constructor(){
}

/**
 * 注意：在 JVM 虚拟机中，如果主构造函数的所有参数都有默认值，编译器会生成一个附加的无参的构造函数，
 * 这个构造函数会直接使用默认值。这使得 Kotlin 可以更简单的使用像 Jackson 或者 JPA
 * 这样使用无参构造函数来创建类实例的库。
 */
class DefaultValueConstructorClass(name:String = "ZhengJiong"){
}
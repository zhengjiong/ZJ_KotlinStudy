package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 * Created by zhengjiong
 * date: 2017/11/12 11:12
 */

fun main(args: Array<String>) {
    //Person1("zhengjiong", 30)
    //Person2("zhengjiong", 30)
    //Person3("zhengjiong", 30)
    //Person4("zhengjiong", 30)
    //Person5("zhengjiong", 30)
    Person6("zhengjiong")
}

private class Person1 constructor(username: String) {
    private var username: String
    private var age: Int

    init {
        println("init $username")
        this.username = username
        this.age = 0
    }

    /**
     * 会调用主构造方法,然后init,然后再调用次构造方法
     */
    constructor(username: String, age: Int) : this(username) {
        println("child constructor $username , $age")
        this.age = age
    }
}

private class Person2 {
    private var username: String
    private var age: Int

    init {
        println("init")
        this.username = ""
        this.age = 0
    }

    /**
     * 会先调用init,然后再调用次构造方法,
     *
     * 这里如果打断点会发现其实是先进入了次构造方法的第一行, 但是还没打印就进入了
     * init,init执行完成后又会重新进入次构造方法!
     */
    constructor(username: String, age: Int) {
        println("$username , $age")
        this.age = age
        this.username = username
    }
}

private class Person3 {
    private var username: String
    private var age: Int


    constructor(username: String, age: Int) {
        println("$username , $age")
        this.age = age
        this.username = username
    }
}


//Person4后面加了括号, 次构造方法就必须加:this()
private class Person4() {
    private var username: String
    private var age: Int

    init {
        this.username = ""
        this.age = 0
    }

    /**
     * 会先调用init,然后再调用次构造方法
     */
    constructor(username: String, age: Int) : this() {
        println("$username , $age")
        this.age = age
        this.username = username
    }
}


private class Person5(var username: String, var age: Int) {

    constructor(username: String) : this(username, 0) {
        println("$username , $age")
        this.username = username
    }
}

private class Person6(var username: String, var age: Int) {

    init {
        println("init")
    }
    /**
     * 会先调用主构造方法, 然后init,然后再调用次构造方法
     */
    constructor(username: String) : this(username, 0) {
        println("$username , $age")
        this.username = username
    }
}

/**
 * 重要:
 * 在JVM上, 如果类的primary构造方法的所有参数都拥有默认值,那么kotlin
 * 编译器就会为这个类生成一个不带参数的构造方法,这个不带参数的构造方法
 * 会使用这些参数的默认值,这样做的目的在于可以跟spring等框架更好的继承!
 */
private class Person7(val username:String = "zhengjiong")
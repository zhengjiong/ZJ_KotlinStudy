package com.zj.example.kotlin.basicsknowledge

/**
 * Created by zhengjiong
 * date: 2017/9/16 13:10
 */


fun main(vararg args: String) {
    var writter = InterfaceAgentExample.PPTWritter()
    var driver = InterfaceAgentExample.CartDriver()

    var manager = InterfaceAgentExample.SeniorManager(writter, driver)
    manager.drive()
    manager.write()
}

class InterfaceAgentExample {

    interface Writter {
        fun write()
    }

    interface Driver {
        fun drive()
    }

    class PPTWritter : Writter{
        override fun write() {
            println("PPTWritter writer")
        }
    }

    class CartDriver : Driver{
        override fun drive() {
            println("CartDriver writer")
        }

    }

    /**
     * 使用接口代理, 就可以不重写两个接口的方法
     */
    class SeniorManager(writter: Writter, driver: Driver) : Writter by writter, Driver by driver {

    }
}
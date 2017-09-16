package com.zj.example.kotlin.basicsknowledge

/**
 * Created by zhengjiong
 * date: 2017/9/16 16:44
 */

fun main(args: Array<String>) {
    var player = MusicPlayer
    player.play()
    player.stop()
    player.state

}

/**
 * object其实和class一样,本质上就是单例模式最基本的实现,也可以继承父类和实现接口(这里没写),只是有一点区别:
 * 1.object只有一个实例
 * 2.不能自己定义构造方法
 * 3.
 */
object MusicPlayer {
    var state: Int = 0

    fun play() {

    }

    fun stop(){

    }
}
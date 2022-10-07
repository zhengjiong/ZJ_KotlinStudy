package com.zj.example.kotlin.ext

/**
 *
 * 支持返回值
 *
 * CreateTime:2022/5/23 23:11
 * @author zhengjiong
 */

fun main() {
    val result = (1 == 2).yes {
        "yes"
    }.otherwise {
        "other"
    }
    println(result)
}

/*这里用out的话, 下面ELSE不用加强转*/
sealed class BooleanExt2<out T>

class Yes<T>(val value: T) : BooleanExt2<T>()
object Else : BooleanExt2<Nothing>()

private fun <T> Boolean.yes(block: () -> T): BooleanExt2<T> =
    if (this) {
        Yes(block())
    } else {
        //上面使用out的话, 这里不用强转, 因为Else变成了BooleanExt2的子类
        //Else as BooleanExt2<T>
        Else
    }


private fun <T> BooleanExt2<T>.otherwise(block: () -> T): T {
    when (this) {
        is Else -> {
            return block()
        }
        is Yes -> {
            return this.value
        }
    }
}
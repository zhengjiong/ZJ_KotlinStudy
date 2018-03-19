package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 18/3/7  18:08
 * @author 郑炯
 */


enum class Season {
    //枚举中每一个对象, 在定义枚举类的时候就直接就定义好了
    SPRING, SUMMER, AUTUMN, WINTER
}

enum class Season2(val temperature: Int) {
    SPRING(10), SUMMER(30), AUTUMN(20), WINTER(5)
}

enum class Season3 {
    SPRING {
        override fun getSeasonName() = "春天"
    },
    SUMMER {
        override fun getSeasonName() = "夏天"
    },
    AUTUMN {
        override fun getSeasonName() = "秋天"
    },
    WINTER {
        override fun getSeasonName() = "冬天"
    }
    ;//如果下面还有其他方法, 这里必须加分号隔开

    abstract fun getSeasonName(): String
}

fun main(args: Array<String>) {
    //返回该枚举的所有对象的一个数组
    val seasons = Season.values()
    /**
     * 输出:
     * SPRING
     * SUMMER
     * AUTUMN
     * WINTER
     */
    seasons.forEach { println(it) }

    println("------------")

    val season2 = Season2.SUMMER
    //输出:30
    println(season2.temperature)

    println("------------")

    val season = Season3.valueOf("SPRING")
    //输出:SPRING
    println(season.name)

    //输出:春天
    println(season.getSeasonName())
}
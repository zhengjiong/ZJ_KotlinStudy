package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 2019/8/29  14:57
 * @author 郑炯
 */


/*
Kotlin 中有四种可见性修饰符：

1.public：公开，可见性最大，哪里都可以引用。kotlin不写默认就是public

2.private：私有，可见性最小.
        Java 中的 private 表示类中可见，作为内部类时对外部类「可见」,在 Java 中，外部类可以访问内部类的 private 变量。
        Kotlin 中的 private 表示类中或所在文件内可见，作为内部类时对外部类「不可见」,在 Kotlin 中，外部类不可以访问内部类的 private 变量。

3.protected：保护
        Java 中 protected 表示包内可见 + 子类可见。
        Kotlin 中 protected 表示 private + 子类可见。
        Kotlin 相比 Java protected 的可见范围收窄了，原因是 Kotlin 中不再有「包内可见」的概念了，相比 Java 的可见性着眼于 package，Kotlin 更关心的是 module。

4.internal：内部，仅对 module 内可见。kotlin独有.internal 表示修饰的类、函数仅对 module 内可见，这里的 module 具体指的是一组共同编译的 kotlin 文件，
        常见的形式有：
            Android Studio 里的 module
            Maven project

5.java如果不写 就是default: 表示在同一个package中可见(必须是同包名), kotlin没有default
        为什么会弃用掉包内可见呢？我觉得有这几个原因：
            Kotlin 鼓励创建 top-level 函数和属性，一个源码文件可以包含多个类，使得 Kotlin 的源码结构更加扁平化，包结构不再像 Java 中那么重要。
            为了代码的解耦和可维护性，module 越来越多、越来越小，使得 internal 「module 内可见」已经可以满足对于代码封装的需求。


 */
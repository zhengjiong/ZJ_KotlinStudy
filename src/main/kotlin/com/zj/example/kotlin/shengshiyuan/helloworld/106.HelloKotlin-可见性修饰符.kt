package com.zj.example.kotlin.shengshiyuan.helloworld

/**
 *
 * CreateTime: 2019/8/29  14:57
 * @author 郑炯
 */


/*
Kotlin 中有四种可见性修饰符：

public：公开，可见性最大，哪里都可以引用。
private：私有，可见性最小，根据声明位置不同可分为类中可见和文件中可见。
protected：保护，相当于 private + 子类可见。
internal：内部，仅对 module 内可见。


相比 Java 少了一个 default 「包内可见」修饰符，多了一个 internal「module 内可见」修饰符。
这一节结合例子讲讲 Kotlin 这四种可见性修饰符，以及在 Kotlin 和 Java 中的不同。

    先来看看 public：
        Java 中没写可见性修饰符时，表示包内可见，只有在同一个 package 内可以引用：
        ☕️                         👇
        package org.kotlinmaster.library;
        // 没有可见性修饰符
        class User {
        }
        ☕️                      // 👇 和上面同一个 package
        package org.kotlinmaster.library;
        ​
        public class Example {
            void method() {
                new User(); // success
            }
        }
        ☕️
        package org.kotlinmaster;
                            // 👆 和上面不是一个 package
        import org.kotlinmaster.library.User;
                                  👆
        public class OtherPackageExample {
            void method() {
                new User(); // compile-error: 'org.kotlinmaster.library.User' is not public in 'org.kotlinmaster.library'. Cannot be accessed from outside package
            }
        }
        package 外如果要引用，需要在 class 前加上可见性修饰符 public 表示公开。

        Kotlin 中如果不写可见性修饰符，就表示公开，和 Java 中 public 修饰符具有相同效果。在 Kotlin 中 public 修饰符「可以加，但没必要」。




    internal:
        internal 表示修饰的类、函数仅对 module 内可见，这里的 module 具体指的是一组共同编译的 kotlin 文件，常见的形式有：

        Android Studio 里的 module
        Maven project
        我们常见的是 Android Studio 中的 module 这种情况，Maven project 仅作了解就好，不用细究。

        internal 在写一个 library module 时非常有用，当需要创建一个函数仅开放给 module 内部使用，不想对 library 的使用者可见，这时就应该用  internal 可见性修饰符。


 */
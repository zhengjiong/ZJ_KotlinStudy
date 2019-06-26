package com.zj.example.kotlin.singleton

/**
 *
 * CreateTime: 2019/6/24  15:10
 * @author 郑炯
 */


fun main(args: Array<String>) {

}

open class Demo9 private constructor() {
    object Instance : Demo9()
}

/*
    public class Demo9 {
       private Demo9() {
       }

       public Demo9(DefaultConstructorMarker $constructor_marker) {
          this();
       }


       public static final class Instance extends Demo9 {
          public static final Demo9.Instance INSTANCE;

          private Instance() {
             super((DefaultConstructorMarker)null);
             INSTANCE = (Demo9.Instance)this;
          }

          static {
             new Demo9.Instance();
          }
       }
    }



 */
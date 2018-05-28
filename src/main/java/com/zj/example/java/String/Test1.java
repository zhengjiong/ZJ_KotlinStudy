package com.zj.example.java.string;

/**
 * CreateTime: 18/5/28  13:38
 *
 * @author 郑炯
 */


public class Test1 {

    public static void main(String[] args) {
        String a = "a";//指向字符串池
        String b = "b";//指向字符串池

        /**
         * c1指向堆中值为"ab"的对象, +运算符会在堆中建立两个String对象,这两个对象的值分别是
         * "a"和"b", 也就是说从字符串池中复制这两个值, 然后在堆中创建两个对象, 然后再在堆中创建对象c1,
         * 然后将"ab"的堆地址赋值给c1,这一句共创建了3个对象
         */
        String c1 = a + b;

        /**
         * 直接将"ab"放入字符串池中,
         */
        String c2 = "a" + "b";

        String c3 = a + "b";

        //false
        System.out.println(c1 == "ab");

        //false
        System.out.println(c3 == "ab");

        //true
        System.out.println(c2 == "ab");

        //true
        System.out.println(c1.intern() == "ab");

        System.out.println("---------------------------------------");

        /**
         * 一共创建了两个对象
         * 采用new关键字新建一个字符串对象时，JVM首先在字符串池中查找有没有"aaa"这个字符串对象，
         * 如果有，则不在池中再去创建"aaa"这个对象了，直接在堆中创建一个"aaa"字符串对象，然后将
         * 堆中的这个"aaa"对象的地址返回赋给引用aaa，这样，aaa就指向了堆中创建的这个"aaa"字
         * 符串对象；如果没有，则首先在字符串池中创建一个"aaa"字符串对象，然后再在堆中创建一个"aa
         * a"字符串对象，然后将堆中这个"aaa"字符串对象的地址返回赋给aaa引用，这样，aaa指向了堆中创建的这个"aaa"字符串对象。
         */
        String aaa = new String("aaa");
        String aaa2 = "aaa";

        //false
        System.out.println(aaa == aaa2);

        /**
         * 当调用 intern方法时，如果池已经包含一个等于此String对象的字符串（用equals(oject)方法确定），
         * 则返回池中的字符串。否则，将此String对象添加到池中，并返回此String对象的引用。 对于任意两个
         * 字符串s和t，当且仅当s.equals(t)为true时，s.instan() == t.instan才为true。所有字面值字
         * 符串和字符串赋值常量表达式都使用 intern方法进行操作。
         */
        //true
        System.out.println(aaa.intern() == aaa2);

        System.out.println("---------------------------------------");

        String hello = "hello";
        String world = "world";
        String helloworld = "helloworld";


        /**
         * 字符串字面量(直接写的字符串)拼接操作是在Java编译器编译期间就执行了，也就是说编译器编译时，直接把"hello"、
         * "world"这2个字面量进行"+"操作得到一个"helloworld" 常量，并且直接将这个常量放入字符串池中，
         * 这样做实际上是一种优化，将2个字面量合成一个，避免了创建多余的字符串对象。
         * 而字符串引用的"+"运算是在Java运行期间执行的，即str + str2在程序执行期间才会进行计算，
         * 它会在堆内存中重新创建一个拼接后的字符串对象。总结来说就是：字面量"+"拼接是在编译期间进行的，
         * 拼接后的字符串存放在字符串池中；而字符串引用的"+"拼接运算实在运行时进行的，新创建的字符串存放在堆中。
         */

        //true
        System.out.println(helloworld == "helloworld");

        //false
        System.out.println(helloworld == (hello + world));
    }
}

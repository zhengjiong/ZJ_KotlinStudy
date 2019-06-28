package com.zj.example.kotlin.singleton

/**
 * 输出:
 * companion init
 * Demo11 init
 */
fun main(args: Array<String>) {
    Demo12.Companion
}

class Demo12 private constructor() {

    init {
        println("Demo12 init")
    }

    /**
     * companion object会被编译为Companion静态内部类, 并且
     * 在Demo12中也生成一个静态变量
     */
    companion object {
        init {
            println("companion init")
        }

        /**
         * 该变量会被编译到Demo11中成为私有静态变量,并且还有有一个Lazy对象, 并且在static代码块中,给该Lazy对象(demo12$delegate)初始化
         * Companion中会生成获取该静态变量的get方法,
         *
         */
        val demo12 by lazy {
            println("lazy")
            Demo12()
        }
    }
}
/*
    public final class Demo12 {
       @NotNull
       private static final Lazy demo12$delegate;
       public static final Demo12.Companion Companion = new Demo12.Companion((DefaultConstructorMarker)null);

       private Demo12() {
          String var1 = "Demo12 init";
          System.out.println(var1);
       }

       static {
          String var0 = "companion init";
          System.out.println(var0);
          demo12$delegate = LazyKt.lazy((Function0)null.INSTANCE);
       }

       public Demo12(DefaultConstructorMarker $constructor_marker) {
          this();
       }


       public static final class Companion {
          static final KProperty[] $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Demo12.Companion.class), "demo12", "getDemo12()Lcom/zj/example/kotlin/singleton/Demo12;"))};

          @NotNull
          public final Demo12 getDemo12() {
             Lazy var1 = Demo12.demo12$delegate;
             KProperty var3 = $$delegatedProperties[0];
             return (Demo12)var1.getValue();
          }

          private Companion() {
          }

          // $FF: synthetic method
          public Companion(DefaultConstructorMarker $constructor_marker) {
             this();
          }
       }
    }


 */
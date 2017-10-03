package com.zj.example.kotlin.javamixture.sam转换;

import java.util.ArrayList;

/**
 * Created by zhengjiong
 * date: 2017/10/2 9:14
 */
public class SAMInJava {
    private ArrayList<Runnable> runnables = new ArrayList<>();

    public void addTask(Runnable runnable) {
        runnables.add(runnable);
        System.out.println("add Task ," + runnable.toString() + " ,size = " + runnables.size());
    }

    public void removeTask(Runnable runnable) {
        runnables.remove(runnable);
        System.out.println("remove Task ," + runnable.toString() + " ,size = " + runnables.size());
    }
}
